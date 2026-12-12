package me.gamingoninslin.sf_elementmanipulation.machines

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.RecipeDisplayItem
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import me.gamingoninslin.sf_elementmanipulation.gui.MachineGuiBase
import me.gamingoninslin.sf_elementmanipulation.gui.MachineLayout
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

val DECONSTRUCTOR_LAYOUT = MachineLayout(
    border = intArrayOf(2, 11, 20, 29, 38),
    inputBorder = intArrayOf(1, 10, 19, 28, 37),
    outputBorder = intArrayOf(3, 4, 5, 6, 7, 8, 12, 17, 21, 26, 30, 35, 39, 40, 41, 42, 43, 44),
    inputSlots = intArrayOf(0, 9, 18, 27, 36),
    outputSlots = intArrayOf(13, 14, 15, 16, 22, 23, 24, 25, 31, 32, 33, 34),
    progressBarSlot = 21
)

class Deconstructor(
    category: ItemGroup,
    item: SlimefunItemStack,
    type: RecipeType,
    recipe: Array<ItemStack?>
) : MachineGuiBase(category, item, type, recipe, DECONSTRUCTOR_LAYOUT), RecipeDisplayItem {

    override fun registerDefaultRecipes() {
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.WATER_BUCKET)), arrayOf<ItemStack>(
            ItemStack(Material.BUCKET), CustomItemStack(Elements.HYDROGEN, 2), CustomItemStack(Elements.OXYGEN, 1)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.CARROT)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CARBON, 20)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.COCOA_BEANS)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CARBON, 7), CustomItemStack(Elements.HYDROGEN, 8)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.NETHER_WART)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CARBON, 19), CustomItemStack(Elements.HYDROGEN, 14)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.POTATO)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CARBON, 6), CustomItemStack(Elements.HYDROGEN, 10), CustomItemStack(Elements.NITROGEN, 1)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.PUMPKIN_SEEDS)), arrayOf<ItemStack>(
            CustomItemStack(Elements.HYDROGEN, 3), CustomItemStack(Elements.OXYGEN, 2)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.SWEET_BERRIES)), arrayOf<ItemStack>(
            CustomItemStack(Elements.HYDROGEN, 12), CustomItemStack(Elements.OXYGEN, 12)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.WHEAT_SEEDS)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CARBON, 3), CustomItemStack(Elements.OXYGEN, 3)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.APPLE)), arrayOf<ItemStack>(
            CustomItemStack(Elements.HYDROGEN, 5), CustomItemStack(Elements.CARBON, 5)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.BEETROOT_SEEDS)), arrayOf<ItemStack>(
            CustomItemStack(Elements.HYDROGEN, 8), CustomItemStack(Elements.CARBON, 12)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.BONE)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CALCIUM, 6), CustomItemStack(Elements.OXYGEN, 6)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.GOLD_INGOT)), arrayOf<ItemStack>(
            CustomItemStack(Elements.GOLD, 8)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.INK_SAC)), arrayOf<ItemStack>(
            CustomItemStack(Elements.CARBON, 4), CustomItemStack(Elements.HYDROGEN, 12)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.REDSTONE, 64)), arrayOf<ItemStack>(
            CustomItemStack(Elements.COPPER, 8)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.LAPIS_LAZULI, 64)), arrayOf<ItemStack>(
            CustomItemStack(Elements.SODIUM, 8), CustomItemStack(Elements.CALCIUM, 8), CustomItemStack(Elements.SILICON, 4)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.EMERALD, 64)), arrayOf<ItemStack>(
            CustomItemStack(Elements.BERYLLIUM, 2), CustomItemStack(Elements.ALUMINUM, 2), CustomItemStack(Elements.SILICON, 12)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.MELON_SEEDS)), arrayOf<ItemStack>(
            CustomItemStack(Elements.HYDROGEN, 6), CustomItemStack(Elements.CARBON, 4), CustomItemStack(Elements.OXYGEN, 2)
        ))
        registerRecipe(4, arrayOf<ItemStack>(ItemStack(Material.POISONOUS_POTATO)), arrayOf<ItemStack>(
            CustomItemStack(Elements.HYDROGEN, 5), CustomItemStack(Elements.CARBON, 5),
            CustomItemStack(Elements.OXYGEN, 2), CustomItemStack(Elements.OXYGEN, 2)
        ))
    }

    override fun getDisplayRecipes(): List<ItemStack> {
        val displayRecipes = ArrayList<ItemStack>(recipes.size * 8)
        for (recipe in recipes) {
            displayRecipes.add(recipe.input[0])
            for (output in recipe.output) {
                displayRecipes.add(output)
                displayRecipes.add(ItemStack(Material.AIR))
            }
            displayRecipes.add(ItemStack(Material.AIR))
        }
        return displayRecipes
    }

    override fun getProgressBar(): ItemStack = CustomItemStack(Material.EMERALD, "Deconstructing")

    override fun getMachineIdentifier(): String = "EM_DECONSTRUCTOR"

    override fun getInventoryTitle(): String = "&8Deconstructor"

    override fun getCapacity(): Int = 256

    override fun getEnergyConsumption(): Int = 128

    override fun getSpeed(): Int = 1
}
