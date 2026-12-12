package me.gamingoninslin.sf_elementmanipulation.utils

import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerInteractEvent

// Ported as-is from upstream, which never wired any handler into this event.
class ElementsListener : Listener {
    @EventHandler(priority = EventPriority.LOWEST)
    fun onUseNeon(event: PlayerInteractEvent) {
    }
}
