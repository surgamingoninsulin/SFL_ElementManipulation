package me.gamingoninslin.sf_elementmanipulation.gui

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.ItemState
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.EnergyNetComponent
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineProcessHolder
import io.github.thebusybiscuit.slimefun4.core.handlers.BlockBreakHandler
import io.github.thebusybiscuit.slimefun4.core.machines.MachineProcessor
import io.github.thebusybiscuit.slimefun4.core.networks.energy.EnergyNetComponentType
import io.github.thebusybiscuit.slimefun4.implementation.handlers.SimpleBlockBreakHandler
import io.github.thebusybiscuit.slimefun4.implementation.operations.CraftingOperation
import io.github.thebusybiscuit.slimefun4.libraries.dough.inventory.InvUtils
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils
import io.github.thebusybiscuit.slimefun4.utils.SlimefunUtils
import io.github.thebusybiscuit.slimefun4.utils.itemstack.ItemStackWrapper
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ClickAction
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.MachineRecipe
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.interfaces.InventoryBlock
import me.mrCookieSlime.Slimefun.Objects.handlers.BlockTicker
import me.mrCookieSlime.Slimefun.api.BlockStorage
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenuPreset
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.ItemStack

/**
 * Upstream defines this exact machine (border layout + MachineProcessor/BlockMenuPreset
 * boilerplate + findNextRecipe/tick/register) three times almost byte-for-byte
 * (DeconstructorGUI, RockAnalyzerGui, UCGui) - only the slot layout differs. Collapsed
 * into one base here, parameterized by [MachineLayout]; Deconstructor/UltraCompressor/
 * RockAnalyzer plug in their own layout + recipes/identifier/progress bar on top.
 */
data class MachineLayout(
    val border: IntArray,
    val inputBorder: IntArray,
    val outputBorder: IntArray,
    val inputSlots: IntArray,
    val outputSlots: IntArray,
    val progressBarSlot: Int
)

abstract class MachineGuiBase(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>,
    private val layout: MachineLayout
) : SlimefunItem(itemGroup, item, recipeType, recipe),
    InventoryBlock,
    EnergyNetComponent,
    MachineProcessHolder<CraftingOperation> {

    protected val recipes: MutableList<MachineRecipe> = mutableListOf()
    private val processor = MachineProcessor<CraftingOperation>(this)

    private var energyConsumedPerTick = -1
    private var energyCapacity = -1
    private var processingSpeed = -1

    init {
        processor.progressBar = getProgressBar()
        createPreset(this, getInventoryTitle()) { constructMenu(it) }
        addItemHandler(onBlockBreak())
    }

    protected open fun onBlockBreak(): BlockBreakHandler = object : SimpleBlockBreakHandler() {
        override fun onBlockBreak(b: Block) {
            val inv = BlockStorage.getInventory(b)
            if (inv != null) {
                inv.dropItems(b.location, *getInputSlots())
                inv.dropItems(b.location, *getOutputSlots())
            }
            processor.endOperation(b)
        }
    }

    override fun getMachineProcessor(): MachineProcessor<CraftingOperation> = processor

    protected open fun constructMenu(preset: BlockMenuPreset) {
        for (i in layout.border) {
            preset.addItem(i, ChestMenuUtils.getBackground(), ChestMenuUtils.getEmptyClickHandler())
        }
        for (i in layout.inputBorder) {
            preset.addItem(i, ChestMenuUtils.getInputSlotTexture(), ChestMenuUtils.getEmptyClickHandler())
        }
        for (i in layout.outputBorder) {
            preset.addItem(i, ChestMenuUtils.getOutputSlotTexture(), ChestMenuUtils.getEmptyClickHandler())
        }

        preset.addItem(layout.progressBarSlot, CustomItemStack(Material.BLACK_STAINED_GLASS_PANE, " "), ChestMenuUtils.getEmptyClickHandler())

        for (i in getOutputSlots()) {
            preset.addMenuClickHandler(i, object : ChestMenu.AdvancedMenuClickHandler {
                override fun onClick(p: Player, slot: Int, cursor: ItemStack?, action: ClickAction): Boolean = false

                override fun onClick(e: InventoryClickEvent, p: Player, slot: Int, cursor: ItemStack?, action: ClickAction): Boolean =
                    cursor == null || cursor.type == Material.AIR
            })
        }
    }

    open fun getInventoryTitle(): String = itemName

    abstract fun getProgressBar(): ItemStack

    override fun getCapacity(): Int = energyCapacity

    open fun getEnergyConsumption(): Int = energyConsumedPerTick

    open fun getSpeed(): Int = processingSpeed

    fun setCapacity(capacity: Int): MachineGuiBase {
        require(capacity > 0) { "The capacity must be greater than zero!" }
        check(state == ItemState.UNREGISTERED) { "You cannot modify the capacity after the Item was registered." }
        energyCapacity = capacity
        return this
    }

    fun setProcessingSpeed(speed: Int): MachineGuiBase {
        require(speed > 0) { "The speed must be greater than zero!" }
        processingSpeed = speed
        return this
    }

    fun setEnergyConsumption(energyConsumption: Int): MachineGuiBase {
        require(energyConsumption > 0) { "The energy consumption must be greater than zero!" }
        require(energyCapacity > 0) { "You must specify the capacity before you can set the consumption amount." }
        require(energyConsumption <= energyCapacity) { "The energy consumption cannot be higher than the capacity ($energyCapacity)" }
        energyConsumedPerTick = energyConsumption
        return this
    }

    override fun register(addon: SlimefunAddon) {
        this.addon = addon

        if (getCapacity() <= 0) {
            warn("The capacity has not been configured correctly. The Item was disabled.")
        }
        if (getEnergyConsumption() <= 0) {
            warn("The energy consumption has not been configured correctly. The Item was disabled.")
        }
        if (getSpeed() <= 0) {
            warn("The processing speed has not been configured correctly. The Item was disabled.")
        }

        registerDefaultRecipes()

        if (getCapacity() > 0 && getEnergyConsumption() > 0 && getSpeed() > 0) {
            super.register(addon)
        }
    }

    abstract fun getMachineIdentifier(): String

    protected open fun registerDefaultRecipes() {
        // Override to register this machine's recipes.
    }

    open fun getDisplayRecipes(): List<ItemStack> {
        val displayRecipes = ArrayList<ItemStack>(recipes.size * 2)
        for (recipe in recipes) {
            if (recipe.input.size != 1) continue
            displayRecipes.add(recipe.input[0])
            displayRecipes.add(recipe.output[0])
        }
        return displayRecipes
    }

    override fun getInputSlots(): IntArray = layout.inputSlots

    override fun getOutputSlots(): IntArray = layout.outputSlots

    override fun getEnergyComponentType(): EnergyNetComponentType = EnergyNetComponentType.CONSUMER

    fun registerRecipe(recipe: MachineRecipe) {
        recipe.ticks = recipe.ticks / getSpeed()
        recipes.add(recipe)
    }

    fun registerRecipe(seconds: Int, input: Array<ItemStack>, output: Array<ItemStack>) {
        registerRecipe(MachineRecipe(seconds, input, output))
    }

    fun registerRecipe(seconds: Int, input: ItemStack, output: ItemStack) {
        registerRecipe(MachineRecipe(seconds, arrayOf(input), arrayOf(output)))
    }

    override fun preRegister() {
        addItemHandler(object : BlockTicker() {
            override fun tick(b: Block, sf: SlimefunItem, data: Config) {
                this@MachineGuiBase.tick(b)
            }

            override fun isSynchronized(): Boolean = false
        })
    }

    protected open fun tick(b: Block) {
        val inv = BlockStorage.getInventory(b)
        val currentOperation = processor.getOperation(b)

        if (currentOperation != null) {
            if (takeCharge(b.location)) {
                if (!currentOperation.isFinished) {
                    processor.updateProgressBar(inv, layout.progressBarSlot, currentOperation)
                    currentOperation.addProgress(1)
                } else {
                    inv.replaceExistingItem(layout.progressBarSlot, CustomItemStack(Material.BLACK_STAINED_GLASS_PANE, " "))
                    for (output in currentOperation.results) {
                        inv.pushItem(output.clone(), *getOutputSlots())
                    }
                    processor.endOperation(b)
                }
            }
        } else {
            val next = findNextRecipe(inv)
            if (next != null) {
                processor.startOperation(b, CraftingOperation(next))
            }
        }
    }

    protected fun takeCharge(l: Location): Boolean {
        if (isChargeable) {
            val charge = getCharge(l)
            if (charge < getEnergyConsumption()) {
                return false
            }
            setCharge(l, charge - getEnergyConsumption())
        }
        return true
    }

    protected fun findNextRecipe(inv: BlockMenu): MachineRecipe? {
        val inventory = HashMap<Int, ItemStack>()
        for (slot in getInputSlots()) {
            val item = inv.getItemInSlot(slot)
            if (item != null) {
                inventory[slot] = ItemStackWrapper.wrap(item)
            }
        }

        val found = HashMap<Int, Int>()

        for (recipe in recipes) {
            for (input in recipe.input) {
                for (slot in getInputSlots()) {
                    if (SlimefunUtils.isItemSimilar(inventory[slot], input, true)) {
                        found[slot] = input.amount
                        break
                    }
                }
            }

            if (found.size == recipe.input.size) {
                if (!InvUtils.fitAll(inv.toInventory(), recipe.output, *getOutputSlots())) {
                    return null
                }
                for ((slot, amount) in found) {
                    inv.consumeItem(slot, amount)
                }
                return recipe
            } else {
                found.clear()
            }
        }

        return null
    }
}
