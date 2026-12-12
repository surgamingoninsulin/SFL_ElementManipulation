package me.gamingoninslin.sf_elementmanipulation.drugs

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import me.gamingoninslin.sf_elementmanipulation.machines.DrugsTable
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

object Drugs {
    val CAFFEINE = SlimefunItemStack("EM_CAFFEINE", Material.COCOA_BEANS, "&6Caffeine", "&6Lets you awaken")
    val COCAINE = SlimefunItemStack("EM_COCAINE", Material.SUGAR, "&fCocaine", "&fMakes you feel good")

    fun setup(addon: SlimefunAddon) {
        val e = Elements
        Caffeine(Categories.DRUGS_CHEAT, CAFFEINE, DrugsTable.TYPE, arrayOf(
            null, null, null, e.OXYGEN, null, null,
            null, null, null, e.CARBON, null, null,
            e.NITROGEN, null, e.CARBON, null, e.NITROGEN, e.HYDROGEN,
            e.HYDROGEN, null, e.CARBON, null, e.CARBON, e.OXYGEN,
            null, e.NITROGEN, null, e.NITROGEN, null, null,
            null, null, null, e.HYDROGEN, null, null
        )).register(addon)

        Cocaine(Categories.DRUGS_CHEAT, COCAINE, DrugsTable.TYPE, arrayOf(
            null, null, null, null, e.HYDROGEN, null,
            e.NITROGEN, null, e.OXYGEN, null, e.NITROGEN, null,
            null, e.OXYGEN, null, e.CARBON, null, null,
            e.HYDROGEN, null, e.CARBON, e.CARBON, e.CARBON, null,
            null, null, null, e.CARBON, null, null,
            null, null, null, e.HYDROGEN, e.NITROGEN, e.HYDROGEN
        )).register(addon)
    }
}
