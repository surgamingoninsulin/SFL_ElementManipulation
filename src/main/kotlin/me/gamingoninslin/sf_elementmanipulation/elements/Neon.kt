package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.events.PlayerRightClickEvent
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import org.bukkit.GameMode
import org.bukkit.block.Sign
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

class Neon(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemUseHandler>(itemGroup, item, recipeType, recipe) {

    override fun getItemHandler(): ItemUseHandler = ItemUseHandler { e ->
        if (!e.player.isSneaking) {
            setLight(e)
        }
        e.cancel()
    }

    private fun setLight(event: PlayerRightClickEvent) {
        val block = event.clickedBlock.orElse(null) ?: return
        val p: Player = event.player
        val itemStack = p.inventory.itemInMainHand
        if (p.gameMode != GameMode.CREATIVE) {
            itemStack.amount = itemStack.amount - 1
        }
        val state = block.state
        if (state is Sign) {
            state.isGlowingText = true
            state.update()
        }
    }
}
