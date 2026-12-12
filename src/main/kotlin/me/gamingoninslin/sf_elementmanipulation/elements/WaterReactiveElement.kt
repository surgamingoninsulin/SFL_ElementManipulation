package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemDropHandler
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.Item
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

class WaterReactiveElement(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemDropHandler>(itemGroup, item, recipeType, recipe) {

    override fun getItemHandler(): ItemDropHandler = ItemDropHandler { _, p, item ->
        if (isItem(item.itemStack)) {
            if (!canUse(p, true)) {
                return@ItemDropHandler true
            }
            Slimefun.runSync({ activate(p, item) }, 20L)
            true
        } else {
            false
        }
    }

    private fun activate(p: Player, reactiveElement: Item) {
        if (!reactiveElement.isValid) {
            return
        }

        val l = reactiveElement.location
        val entities = l.world.getNearbyEntities(l, 2.0, 2.0, 2.0)
        val nearby = entities.firstOrNull()

        if (nearby != null) {
            val stack = (nearby as Item).itemStack

            if (stack.amount >= 1) {
                Slimefun.runSync({
                    if (reactiveElement.isValid && reactiveElement.location.block.type == Material.WATER) {
                        l.block.type = Material.AIR
                        l.world.createExplosion(l, 3f)
                        l.world.playSound(l, Sound.ENTITY_GENERIC_EXPLODE, 0.3f, 1f)
                        reactiveElement.remove()
                    }
                }, 10L)
            } else {
                p.sendMessage(ChatColor.RED.toString() + "Element wasnt able to explode")
            }
        }
    }
}
