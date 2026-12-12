package me.gamingoninslin.sf_elementmanipulation.utils

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.groups.FlexItemGroup
import io.github.thebusybiscuit.slimefun4.api.player.PlayerProfile
import io.github.thebusybiscuit.slimefun4.core.guide.SlimefunGuideMode
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu
import org.bukkit.NamespacedKey
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

/**
 * Stock Slimefun-Legacy only lets NestedItemGroup nest plain SubItemGroup children, which
 * can't host a custom open() (needed by JunctionGroup's recipe browser). This is a small
 * from-scratch "folder of folders" group instead: it shows each child ItemGroup's icon and,
 * on click, hands off to the current guide implementation's own openItemGroup(), which knows
 * how to open both plain ItemGroups and FlexItemGroups (like JunctionGroup) correctly.
 */
class HubItemGroup(
    key: NamespacedKey,
    icon: ItemStack,
    private val title: String,
    private val children: List<ItemGroup>
) : FlexItemGroup(key, icon) {

    override fun isVisible(p: Player, profile: PlayerProfile, layout: SlimefunGuideMode): Boolean = true

    override fun open(player: Player, playerProfile: PlayerProfile, slimefunGuideMode: SlimefunGuideMode) {
        val menu = ChestMenu(title)
        menu.setSize(54)
        menu.setEmptySlotsClickable(false)

        val guide = Slimefun.getRegistry().getSlimefunGuide(slimefunGuideMode)
        drawGuideBorder(menu)
        menu.addItem(1, ChestMenuUtils.getBackButton(player, "")) { _, _, _, _ ->
            guide.openMainMenu(playerProfile, 1)
            false
        }
        menu.addItem(7, ChestMenuUtils.getSearchButton(player)) { _, _, _, _ ->
            guide.openSearch(playerProfile, "", false)
            false
        }
        menu.addItem(46, ChestMenuUtils.getPreviousButton(player, 1, 1), ChestMenuUtils.getEmptyClickHandler())
        menu.addItem(49, ChestMenuUtils.getMenuButton(player)) { _, _, _, _ ->
            guide.openMainMenu(playerProfile, 1)
            false
        }
        menu.addItem(52, ChestMenuUtils.getNextButton(player, 1, 1), ChestMenuUtils.getEmptyClickHandler())

        var slot = 10
        for (child in children) {
            menu.addItem(slot, child.getItem(player)) { p, _, _, _ ->
                guide.openItemGroup(playerProfile, child, 1)
                false
            }
            slot += 2
        }

        player.playSound(player.location, Sound.ITEM_BOOK_PAGE_TURN, 1f, 1f)
        playerProfile.guideHistory.add(this, 1)
        menu.open(player)
    }

    private fun drawGuideBorder(menu: ChestMenu) {
        ChestMenuUtils.drawBackground(
            menu,
            0, 2, 3, 4, 5, 6, 8,
            45, 47, 48, 50, 51, 53
        )
    }
}
