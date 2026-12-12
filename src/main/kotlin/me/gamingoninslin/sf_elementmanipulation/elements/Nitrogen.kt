package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import org.bukkit.GameMode
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

class Nitrogen(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemUseHandler>(itemGroup, item, recipeType, recipe) {

    override fun getItemHandler(): ItemUseHandler = ItemUseHandler { removeAir(it.player) }

    private fun removeAir(p: Player) {
        if (p.remainingAir < 0) {
            val itemStack = p.inventory.itemInMainHand
            if (p.gameMode != GameMode.CREATIVE) {
                itemStack.amount = itemStack.amount - 1
            }
            p.remainingAir = p.remainingAir - 20
        }
    }
}
