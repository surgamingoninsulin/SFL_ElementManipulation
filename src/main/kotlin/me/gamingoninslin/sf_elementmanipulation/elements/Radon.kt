package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import org.bukkit.GameMode
import org.bukkit.inventory.ItemStack
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

class Radon(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemUseHandler>(itemGroup, item, recipeType, recipe) {

    override fun getItemHandler(): ItemUseHandler = ItemUseHandler { e ->
        val p = e.player
        val itemStack = p.inventory.itemInMainHand
        if (p.gameMode != GameMode.CREATIVE) {
            itemStack.amount = itemStack.amount - 1
        }
        e.cancel()
        p.addPotionEffect(PotionEffect(PotionEffectType.WITHER, 20 * 20, 1))
        p.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, 20 * 20, 1))
        p.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 20 * 20, 1))
        p.addPotionEffect(PotionEffect(PotionEffectType.MINING_FATIGUE, 20 * 20, 1))
        p.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, 20 * 20, 1))
        p.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, 20 * 20, 1))
        p.fireTicks = 20 * 20
    }
}
