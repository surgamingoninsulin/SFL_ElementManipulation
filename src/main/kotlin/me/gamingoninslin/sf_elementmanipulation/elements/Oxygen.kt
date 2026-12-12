package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import org.bukkit.GameMode
import org.bukkit.inventory.ItemStack

class Oxygen(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemUseHandler>(itemGroup, item, recipeType, recipe) {

    override fun getItemHandler(): ItemUseHandler = ItemUseHandler { giveAir(it.player) }

    private fun giveAir(p: org.bukkit.entity.Player) {
        if (p.remainingAir < 10 * 20) {
            val itemStack = p.inventory.itemInMainHand
            if (p.gameMode != GameMode.CREATIVE && itemStack.amount >= 4) {
                itemStack.amount = itemStack.amount - 4
            }
            p.remainingAir = p.remainingAir + 20
        }
    }
}
