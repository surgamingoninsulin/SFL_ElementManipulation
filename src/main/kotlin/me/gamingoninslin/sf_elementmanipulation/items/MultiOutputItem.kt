package me.gamingoninslin.sf_elementmanipulation.items

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import org.bukkit.inventory.ItemStack

class MultiOutputItem(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>,
    recipeOutput: ItemStack?
) : SlimefunItem(itemGroup, item, recipeType, recipe, recipeOutput) {
    init {
        setUseableInWorkbench(true)
    }
}
