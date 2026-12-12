package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.NotPlaceable
import io.github.thebusybiscuit.slimefun4.core.attributes.Radioactive
import io.github.thebusybiscuit.slimefun4.core.attributes.Radioactivity
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import org.bukkit.inventory.ItemStack

// Ported from upstream, which defines this class but never instantiates it.
class RadioactiveElement(
    itemGroup: ItemGroup,
    private val radioactivity: Radioactivity,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SlimefunItem(itemGroup, item, recipeType, recipe), Radioactive, NotPlaceable {

    init {
        addItemHandler(onRightClick())
    }

    private fun onRightClick(): ItemUseHandler = ItemUseHandler { it.cancel() }

    override fun getRadioactivity(): Radioactivity = radioactivity
}
