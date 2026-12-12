package me.gamingoninslin.sf_elementmanipulation.utils

import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ClickAction
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.ItemStack

/**
 * A plain [ChestMenu.MenuClickHandler] only intercepts the "simple" click path; shift-clicks,
 * number-key swaps and drag-clicks go through [ChestMenu.AdvancedMenuClickHandler]'s
 * InventoryClickEvent overload instead and slip past a plain handler, letting the icon (or
 * whatever's on the cursor) leave the menu. Every clickable slot in these custom menus needs
 * both overloads blocked, so this is the one place that does it.
 */
fun clickHandler(action: (Player) -> Unit): ChestMenu.AdvancedMenuClickHandler = object : ChestMenu.AdvancedMenuClickHandler {
    override fun onClick(p: Player, slot: Int, item: ItemStack?, clickAction: ClickAction): Boolean {
        action(p)
        return false
    }

    override fun onClick(e: InventoryClickEvent, p: Player, slot: Int, item: ItemStack?, clickAction: ClickAction): Boolean {
        action(p)
        return false
    }
}

fun blockedSlot(): ChestMenu.AdvancedMenuClickHandler = clickHandler {}
