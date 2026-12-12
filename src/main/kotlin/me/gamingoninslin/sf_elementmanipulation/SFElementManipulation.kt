package me.gamingoninslin.sf_elementmanipulation

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import me.gamingoninslin.sf_elementmanipulation.items.Materials
import me.gamingoninslin.sf_elementmanipulation.machines.Machines
import me.gamingoninslin.sf_elementmanipulation.misc.MiscItems
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import org.bstats.bukkit.Metrics
import org.bukkit.NamespacedKey
import org.bukkit.plugin.java.JavaPlugin

/**
 * Kotlin port of lucasGithuber/Element-Manipulation for Slimefun Legacy (Paper 1.21.11+ - 26.3).
 * Drugs and inter-dimensional portal features are ported but left disabled by default,
 * matching upstream's own commented-out state for those two modules.
 */
class SFElementManipulation : JavaPlugin() {

    // SlimefunAddon's default getName()/getLogger() collide with JavaPlugin's own
    // final implementations; Kotlin (unlike javac) refuses to compile that overlap
    // if this class implements SlimefunAddon directly, so the addon identity is
    // exposed as a small delegate object instead.
    val addon: SlimefunAddon = object : SlimefunAddon {
        override fun getJavaPlugin(): JavaPlugin = this@SFElementManipulation

        override fun getBugTrackerURL(): String = "https://github.com/surgamingoninsulin/SF_ElementManipulation/issues"
    }

    fun key(id: String): NamespacedKey = NamespacedKey(this, id)

    override fun onEnable() {
        instance = this

        saveDefaultConfig()

        Metrics(this, 5778)

        Categories.setup(addon)
        Elements.setup(addon)
        Materials.setup(addon)
        Machines.setup(addon)
        MiscItems.setup(addon)
        // Drugs.setup(addon)
        // PortalCorners.setup(addon)

        logger.info("SF_ElementManipulation enabled (Slimefun Legacy).")
    }

    override fun onDisable() {
        logger.info("SF_ElementManipulation disabled.")
    }

    companion object {
        lateinit var instance: SFElementManipulation
            private set
    }
}
