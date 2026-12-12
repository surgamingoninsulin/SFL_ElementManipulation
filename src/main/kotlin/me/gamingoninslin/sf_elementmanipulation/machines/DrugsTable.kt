package me.gamingoninslin.sf_elementmanipulation.machines

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import me.gamingoninslin.sf_elementmanipulation.SFElementManipulation
import me.gamingoninslin.sf_elementmanipulation.category.DrugsGroup
import me.gamingoninslin.sf_elementmanipulation.gui.CraftingLayout
import me.gamingoninslin.sf_elementmanipulation.gui.CraftingTableBase
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

val DRUGS_TABLE_LAYOUT = CraftingLayout(
    inputSlots = intArrayOf(
        2, 3, 4, 5, 6, 7,
        11, 12, 13, 14, 15, 16,
        20, 21, 22, 23, 24, 25,
        29, 30, 31, 32, 33, 34,
        38, 39, 40, 41, 42, 43,
        47, 48, 49, 50, 51, 52
    ),
    outputSlots = intArrayOf(45),
    recipeSlot = 0,
    statusSlot = 27,
    inputBorder = intArrayOf(1, 10, 19, 28, 37, 46, 8, 17, 26, 35, 44, 53),
    outputBorder = intArrayOf(36),
    background = intArrayOf(9, 18)
)

class DrugsTable(
    category: ItemGroup,
    item: SlimefunItemStack,
    type: RecipeType,
    recipe: Array<ItemStack?>,
    energy: Int
) : CraftingTableBase(category, item, type, recipe, DRUGS_TABLE_LAYOUT, energy) {

    override fun getInventoryTitle(): String = "&aDrugs table"

    override fun onRecipeSlotClick(player: Player) {
        DrugsGroup.open(player)
    }

    companion object {
        val TYPE: RecipeType by lazy {
            RecipeType(
                SFElementManipulation.instance.key("em_drugs_table"),
                Machines.DRUGS_TABLE,
                "",
                "&cUse the drugs category to see the correct recipe!"
            )
        }
    }
}
