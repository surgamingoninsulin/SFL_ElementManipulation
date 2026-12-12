package me.gamingoninslin.sf_elementmanipulation.drugs

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.NotPlaceable
import io.github.thebusybiscuit.slimefun4.core.handlers.ItemUseHandler
import io.github.thebusybiscuit.slimefun4.implementation.items.SimpleSlimefunItem
import me.gamingoninslin.sf_elementmanipulation.SFElementManipulation
import org.bukkit.GameMode
import org.bukkit.inventory.ItemStack
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

class Cocaine(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : SimpleSlimefunItem<ItemUseHandler>(itemGroup, item, recipeType, recipe), NotPlaceable {

    private val durationsPath = "drugs.cocaine.effects-duration."
    private val powersPath = "drugs.cocaine.effects-power."

    override fun preRegister() {
        addItemHandler(onUse())
    }

    override fun getItemHandler(): ItemUseHandler = ItemUseHandler { it.cancel() }

    private fun onUse(): ItemUseHandler = ItemUseHandler { e ->
        val p = e.player
        val itemStack = p.inventory.itemInMainHand
        if (p.gameMode != GameMode.CREATIVE && itemStack.amount >= 4) {
            itemStack.amount = itemStack.amount - 4
        }
        val config = SFElementManipulation.instance.config
        p.addPotionEffect(PotionEffect(PotionEffectType.NIGHT_VISION, config.getInt(durationsPath + "night-vision") * 20, config.getInt(powersPath + "night-vision") - 1, false, false, false))
        p.addPotionEffect(PotionEffect(PotionEffectType.SPEED, config.getInt(durationsPath + "speed") * 20, config.getInt(powersPath + "speed") - 1, false, false, false))
        p.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, config.getInt(durationsPath + "nausea") * 20, config.getInt(powersPath + "nausea") - 1, false, false, false))
        p.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, config.getInt(durationsPath + "strength") * 20, config.getInt(powersPath + "strength") - 1, false, false, false))
        p.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, config.getInt(durationsPath + "regeneration") * 20, config.getInt(powersPath + "regeneration") - 1, false, false, false))
    }
}
