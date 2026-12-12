package me.gamingoninslin.sf_elementmanipulation.utils

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import net.md_5.bungee.api.ChatColor
import org.bukkit.inventory.ItemStack

object Util {

    fun bigLoreItem(
        id: String,
        itemStack: ItemStack,
        name: String,
        color: BigLore,
        colorForLore: ChatColor,
        vararg lore: String
    ): SlimefunItemStack {
        val passiveColor = ChatColor.GRAY
        val finalLore = mutableListOf("")
        lore.forEach { finalLore.add(passiveColor.toString() + it) }
        finalLore.add("")
        finalLore.add(colourString(ChatColor.GREEN, color.lore))

        return SlimefunItemStack(
            id,
            itemStack,
            colourString(colorForLore, name),
            *finalLore.toTypedArray()
        )
    }

    fun colourString(color: ChatColor, string: String): String = color.toString() + string
}
