package me.gamingoninslin.sf_elementmanipulation.category

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.groups.FlexItemGroup
import io.github.thebusybiscuit.slimefun4.api.player.PlayerProfile
import io.github.thebusybiscuit.slimefun4.api.researches.Research
import io.github.thebusybiscuit.slimefun4.core.guide.SlimefunGuideMode
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.ItemUtils
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import me.gamingoninslin.sf_elementmanipulation.machines.DrugsTable
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu
import org.bukkit.ChatColor
import org.bukkit.NamespacedKey
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

// See JunctionGroup.kt for the reimplementation notes that apply here too.
class DrugsGroup(key: NamespacedKey, item: ItemStack, tier: Int) : FlexItemGroup(key, item, tier) {

    override fun isVisible(p: Player, profile: PlayerProfile, layout: SlimefunGuideMode): Boolean = false

    override fun open(player: Player, playerProfile: PlayerProfile, slimefunGuideMode: SlimefunGuideMode) {
        openList(player, slimefunGuideMode)
        playerProfile.guideHistory.add(this, 1)
    }

    companion object {
        fun open(player: Player) {
            openList(player, SlimefunGuideMode.SURVIVAL_MODE)
        }

        private fun recipeItems(): List<SlimefunItem> =
            Slimefun.getRegistry().allSlimefunItems.filter { it.recipeType === DrugsTable.TYPE }

        private fun openList(player: Player, guideMode: SlimefunGuideMode) {
            val menu = ChestMenu("&bDrugs")
            menu.setSize(54)
            menu.setEmptySlotsClickable(false)
            drawGuideBorder(menu)
            menu.addItem(1, ChestMenuUtils.getBackButton(player, "")) { p, _, _, _ ->
                openHub(p, guideMode)
                false
            }
            addGuideButtons(menu, player, guideMode, false)

            var i = 9
            for (sfItem in recipeItems()) {
                if (i >= 45) break

                val research: Research? = sfItem.research
                val unlocked = research == null ||
                    PlayerProfile.find(player).map { it.hasUnlocked(research) }.orElse(true)
                if (!unlocked) {
                    val locked = CustomItemStack(
                        ChestMenuUtils.getNotResearchedItem(),
                        ChatColor.WHITE.toString() + sfItem.itemName,
                        "&4&lLOCKED",
                        "",
                        "&7Cost: &b${research.cost} Level(s)"
                    )
                    menu.addItem(i, locked, ChestMenuUtils.getEmptyClickHandler())
                } else {
                    menu.addItem(i, sfItem.item) { p, _, _, _ ->
                        openRecipe(p, sfItem, guideMode)
                        false
                    }
                }
                i++
            }

            player.playSound(player.location, Sound.ITEM_BOOK_PAGE_TURN, 1f, 1f)
            menu.open(player)
        }

        private fun openRecipe(player: Player, sfItem: SlimefunItem, guideMode: SlimefunGuideMode) {
            val recipeSlots = intArrayOf(
                2, 3, 4, 5, 6, 7,
                11, 12, 13, 14, 15, 16,
                20, 21, 22, 23, 24, 25,
                29, 30, 31, 32, 33, 34,
                35, 36, 37, 38, 39, 40,
                47, 48, 49, 50, 51, 52
            )
            val menu = ChestMenu(ItemUtils.getItemName(sfItem.item))
            menu.setSize(54)
            menu.setEmptySlotsClickable(false)
            drawGuideBorder(menu)
            menu.addItem(1, ChestMenuUtils.getBackButton(player, "")) { p, _, _, _ ->
                openHub(p, guideMode)
                false
            }
            addGuideButtons(menu, player, guideMode, true)

            val recipe = sfItem.recipe
            for (i in recipeSlots.indices) {
                if (i >= recipe.size) break
                val recipeItem = recipe[i] ?: continue
                menu.addItem(recipeSlots[i], recipeItem, ChestMenuUtils.getEmptyClickHandler())
            }

            menu.addItem(45, sfItem.item, ChestMenuUtils.getEmptyClickHandler())
            player.playSound(player.location, Sound.ITEM_BOOK_PAGE_TURN, 1f, 1f)
            menu.open(player)
        }

        private fun drawGuideBorder(menu: ChestMenu) {
            ChestMenuUtils.drawBackground(
                menu,
                0, 2, 3, 4, 5, 6, 8,
                45, 47, 48, 50, 51, 53
            )
        }

        private fun addGuideButtons(
            menu: ChestMenu,
            player: Player,
            guideMode: SlimefunGuideMode,
            recipeView: Boolean
        ) {
            val profile = PlayerProfile.find(player).orElse(null) ?: return
            val guide = Slimefun.getRegistry().getSlimefunGuide(guideMode)
            menu.addItem(7, ChestMenuUtils.getSearchButton(player)) { _, _, _, _ ->
                guide.openSearch(profile, "", false)
                false
            }
            menu.addItem(46, ChestMenuUtils.getPreviousButton(player, 1, 1), ChestMenuUtils.getEmptyClickHandler())
            menu.addItem(49, ChestMenuUtils.getMenuButton(player)) { p, _, _, _ ->
                if (recipeView) {
                    openList(p, guideMode)
                } else {
                    openHub(p, guideMode)
                }
                false
            }
            menu.addItem(52, ChestMenuUtils.getNextButton(player, 1, 1), ChestMenuUtils.getEmptyClickHandler())
        }

        private fun openHub(player: Player, guideMode: SlimefunGuideMode) {
            val profile = PlayerProfile.find(player).orElse(null)
            if (profile == null) {
                player.closeInventory()
            } else {
                Categories.HUB.open(player, profile, guideMode)
            }
        }
    }
}
