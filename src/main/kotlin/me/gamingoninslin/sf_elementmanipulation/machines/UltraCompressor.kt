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

val ULTRA_COMPRESSOR_LAYOUT = MachineLayout(
    border = intArrayOf(4, 5, 6, 7, 8, 13, 31, 40, 41, 42, 43, 44),
    inputBorder = intArrayOf(0, 1, 2, 3, 9, 12, 18, 21, 27, 30, 36, 37, 38, 39),
    outputBorder = intArrayOf(14, 15, 16, 17, 23, 26, 32, 33, 34, 35),
    inputSlots = intArrayOf(10, 11, 19, 20, 28, 29),
    outputSlots = intArrayOf(24, 25),
    progressBarSlot = 22
)

class UltraCompressor(
    category: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : MachineGuiBase(category, item, recipeType, recipe, ULTRA_COMPRESSOR_LAYOUT), RecipeDisplayItem {

    override fun registerDefaultRecipes() {
        registerRecipe(
            15,
            arrayOf<ItemStack>(
                CustomItemStack(Elements.CARBON, 64),
                CustomItemStack(Elements.CARBON, 64),
                CustomItemStack(Elements.CARBON, 64),
                CustomItemStack(Elements.CARBON, 64)
            ),
            arrayOf<ItemStack>(ItemStack(Material.DIAMOND))
        )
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

    override fun getProgressBar(): ItemStack = CustomItemStack(Material.PISTON, "Compressing")

    override fun getMachineIdentifier(): String = "EM_ULTRA_COMPRESSOR"

    override fun getInventoryTitle(): String = "&8Ultra compressor"

    override fun getCapacity(): Int = 8192

    override fun getEnergyConsumption(): Int = 4096

    override fun getSpeed(): Int = 1
}
