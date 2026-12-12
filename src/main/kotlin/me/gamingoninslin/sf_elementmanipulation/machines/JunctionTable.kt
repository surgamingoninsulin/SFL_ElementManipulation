package me.gamingoninslin.sf_elementmanipulation.machines

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import me.gamingoninslin.sf_elementmanipulation.SFElementManipulation
import me.gamingoninslin.sf_elementmanipulation.category.JunctionGroup
import me.gamingoninslin.sf_elementmanipulation.gui.CraftingLayout
import me.gamingoninslin.sf_elementmanipulation.gui.CraftingTableBase
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

val JUNCTION_TABLE_LAYOUT = CraftingLayout(
    inputSlots = intArrayOf(
        0, 1, 2, 3, 4, 5,
        9, 10, 11, 12, 13, 14,
        18, 19, 20, 21, 22, 23,
        27, 28, 29, 30, 31, 32,
        36, 37, 38, 39, 40, 41,
        45, 46, 47, 48, 49, 50
    ),
    outputSlots = intArrayOf(34, 43),
    recipeSlot = 7,
    statusSlot = 16,
    inputBorder = intArrayOf(),
    outputBorder = intArrayOf(24, 33, 42, 51, 52, 53, 25, 26, 35, 44),
    background = intArrayOf(6, 8, 15, 17)
)

class JunctionTable(
    category: ItemGroup,
    item: SlimefunItemStack,
    type: RecipeType,
    recipe: Array<ItemStack?>,
    energy: Int
) : CraftingTableBase(category, item, type, recipe, JUNCTION_TABLE_LAYOUT, energy) {

    override fun getInventoryTitle(): String = "&aJunction table"

    override fun onRecipeSlotClick(player: Player) {
        JunctionGroup.open(player)
    }

    companion object {
        val TYPE: RecipeType by lazy {
            RecipeType(
                SFElementManipulation.instance.key("em_junction_table"),
                Machines.EMJunctionTable,
                "",
                "&cUse the junctions category to see the correct recipe!"
            )
        }
    }
}
