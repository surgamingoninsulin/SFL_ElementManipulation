package me.gamingoninslin.sf_elementmanipulation.gui

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.EnergyNetComponent
import io.github.thebusybiscuit.slimefun4.core.networks.energy.EnergyNetComponentType
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils
import io.github.thebusybiscuit.slimefun4.utils.SlimefunUtils
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.interfaces.InventoryBlock
import me.mrCookieSlime.Slimefun.Objects.handlers.BlockTicker
import me.mrCookieSlime.Slimefun.api.BlockStorage
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenuPreset
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

/**
 * Upstream's JunctionTable/DrugsTable are built on InfinityLib's CraftingBlock +
 * MachineLayout + MachineRecipeType, none of which exist on Slimefun-Legacy (or in this
 * source tree at all - InfinityLib is a compiled dependency, not something we have source
 * for). This is a from-scratch reimplementation on top of the same low-level BlockMenuPreset/
 * BlockMenu/BlockTicker APIs MachineGuiBase already uses: any registered SlimefunItem whose
 * recipeType matches this table's [recipeType] is treated as a recipe - its `recipe` array is
 * matched position-for-position against the input slots every tick, and on a full match (with
 * enough charge and output-slot room) the item (or its recipeOutput, for MultiOutputItem) is
 * crafted and the charge is drained to zero, matching JunctionTable/DrugsTable.craft()'s
 * charge-consuming behavior upstream.
 */
data class CraftingLayout(
    val inputSlots: IntArray,
    val outputSlots: IntArray,
    val recipeSlot: Int,
    val statusSlot: Int,
    val inputBorder: IntArray,
    val outputBorder: IntArray,
    val background: IntArray
)

abstract class CraftingTableBase(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    type: RecipeType,
    recipe: Array<ItemStack?>,
    protected val craftingLayout: CraftingLayout,
    protected val energy: Int
) : SlimefunItem(itemGroup, item, type, recipe), InventoryBlock, EnergyNetComponent {

    init {
        createPreset(this, getInventoryTitle()) { setupMenu(it) }
    }

    open fun getInventoryTitle(): String = itemName

    protected open fun setupMenu(preset: BlockMenuPreset) {
        for (i in craftingLayout.background) {
            preset.addItem(i, ChestMenuUtils.getBackground(), ChestMenuUtils.getEmptyClickHandler())
        }
        for (i in craftingLayout.inputBorder) {
            preset.addItem(i, ChestMenuUtils.getInputSlotTexture(), ChestMenuUtils.getEmptyClickHandler())
        }
        for (i in craftingLayout.outputBorder) {
            preset.addItem(i, ChestMenuUtils.getOutputSlotTexture(), ChestMenuUtils.getEmptyClickHandler())
        }
        preset.addItem(craftingLayout.recipeSlot, CustomItemStack(Material.KNOWLEDGE_BOOK, "&aRecipes"))
        // Bound once on the shared preset rather than per placed instance: upstream captures the
        // specific BlockMenu instance here (via InfinityLib's onNewInstance hook, which this
        // reimplementation doesn't have access to) so the recipe browser can offer a "push
        // ingredients into this exact bench" shortcut and a matching back button. That per-bench
        // convenience is dropped here; the button just opens the standalone recipe browser.
        preset.addMenuClickHandler(craftingLayout.recipeSlot) { p, _, _, _ ->
            onRecipeSlotClick(p)
            false
        }
    }

    override fun getInputSlots(): IntArray = craftingLayout.inputSlots

    override fun getOutputSlots(): IntArray = craftingLayout.outputSlots

    override fun getEnergyComponentType(): EnergyNetComponentType = EnergyNetComponentType.CONSUMER

    override fun getCapacity(): Int = energy

    protected abstract fun onRecipeSlotClick(player: Player)

    override fun preRegister() {
        addItemHandler(object : BlockTicker() {
            override fun tick(b: Block, sf: SlimefunItem, data: Config) {
                this@CraftingTableBase.tick(b)
            }

            override fun isSynchronized(): Boolean = false
        })
    }

    protected open fun tick(b: Block) {
        val menu = BlockStorage.getInventory(b) ?: return
        val match = findMatch(menu) ?: return
        val charge = getCharge(b.location)
        if (charge < energy) return

        val output = match.recipeOutput.clone()
        if (!menu.fits(output, *craftingLayout.outputSlots)) return

        for (slot in craftingLayout.inputSlots) {
            menu.consumeItem(slot, 1)
        }
        menu.pushItem(output, *craftingLayout.outputSlots)
        setCharge(b.location, 0)
    }

    protected fun findMatch(menu: BlockMenu): SlimefunItem? {
        for (candidate in Slimefun.getRegistry().allSlimefunItems) {
            if (candidate.recipeType !== recipeType || candidate.isDisabled) continue

            val recipe = candidate.recipe
            if (recipe.size != craftingLayout.inputSlots.size) continue

            var matches = true
            for (i in craftingLayout.inputSlots.indices) {
                val expected = recipe[i]
                val actual = menu.getItemInSlot(craftingLayout.inputSlots[i])
                val slotMatches = if (expected == null) {
                    actual == null || actual.type == Material.AIR
                } else {
                    actual != null && SlimefunUtils.isItemSimilar(actual, expected, true)
                }
                if (!slotMatches) {
                    matches = false
                    break
                }
            }

            if (matches) return candidate
        }
        return null
    }
}
