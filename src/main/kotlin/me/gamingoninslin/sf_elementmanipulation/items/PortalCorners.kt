package me.gamingoninslin.sf_elementmanipulation.items

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.libraries.dough.skins.PlayerSkin
import io.github.thebusybiscuit.slimefun4.utils.SlimefunUtils
import me.gamingoninslin.sf_elementmanipulation.machines.PortalTable
import me.gamingoninslin.sf_elementmanipulation.utils.BigLore
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import me.gamingoninslin.sf_elementmanipulation.utils.RecipeTypes
import me.gamingoninslin.sf_elementmanipulation.utils.Util
import net.md_5.bungee.api.ChatColor
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

object PortalCorners {

    val TOP_LEFT_PORTAL = SlimefunItemStack(
        "EM_TOP_LEFT_PORTAL", ItemStack(Material.GOLD_NUGGET),
        "&cTop left portal corner",
        "",
        "&cThe top left corner of the trans-dimensional portal",
        "&cThis one is responsible for making the other world physic"
    )

    fun setup(addon: SlimefunAddon) {
        val dimensionsInfo = SlimefunItem(
            Categories.INFO,
            Util.bigLoreItem(
                "EM_INFO_DIMENSIONS",
                SlimefunUtils.getCustomHead("d7c9b88ed3060bbef34a78f120dfe20bf76b982211fc46c640188b1517e196e2"),
                ChatColor.GREEN.toString() + "How to go to other dimensions",
                BigLore.INFO_DIMENSIONS,
                ChatColor.of("#192371"),
                "For going to other dimensions, you must have",
                "crafted one of any recipe in a deconstructor",
                "placed by you, 262144 times",
                "",
                "For example, you must have put a carrot in the deconstructor",
                "input slot 262144 times"
            ),
            RecipeTypes.INFO,
            arrayOf<ItemStack?>()
        )
        dimensionsInfo.register(addon)

        SlimefunItem(Categories.DIMENSIONS, TOP_LEFT_PORTAL, PortalTable.PORTAL_TABLE_RECIPETYPE, arrayOf<ItemStack?>())
            .register(addon)
    }
}
