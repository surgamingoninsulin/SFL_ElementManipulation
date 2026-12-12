package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.NotPlaceable
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import org.bukkit.GameMode
import org.bukkit.inventory.ItemStack
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// preRegister() adds a second ItemUseHandler for the potion effect on top of the
// cancel-handler returned by getItemHandler() - both fire, matching upstream.
class Helium(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemUseHandler>(itemGroup, item, recipeType, recipe), NotPlaceable {

    override fun preRegister() {
        addItemHandler(onUse())
    }

    override fun getItemHandler(): ItemUseHandler = ItemUseHandler { it.cancel() }

    private fun onUse(): ItemUseHandler = ItemUseHandler { e ->
        val p = e.player
        val itemStack = p.inventory.itemInMainHand
        if (p.gameMode != GameMode.CREATIVE) {
            itemStack.amount = itemStack.amount - 1
        }
        p.addPotionEffect(PotionEffect(PotionEffectType.LEVITATION, 5 * 20, 0, false, false, false))
    }
}
