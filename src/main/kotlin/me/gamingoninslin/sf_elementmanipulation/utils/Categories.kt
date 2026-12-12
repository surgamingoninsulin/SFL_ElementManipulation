package me.gamingoninslin.sf_elementmanipulation.utils

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import me.gamingoninslin.sf_elementmanipulation.SFElementManipulation
import org.bukkit.Material
import org.bukkit.entity.Player

/**
 * Upstream nests ELEMENTS/MACHINES/JUNCTION_CATEGORY/MISCELLANEOUS inside one "Elements
 * Manipulation" entry point using InfinityLib's MultiGroup, which accepts arbitrary ItemGroup
 * subtypes as children. Slimefun-Legacy's own nested-group API (NestedItemGroup/SubItemGroup)
 * only accepts plain SubItemGroup children bound to a single parent, which JUNCTION_CATEGORY (a
 * FlexItemGroup with its own recipe browser) can't be - so HUB (utils/HubItemGroup.kt) is a
 * small custom replacement for MultiGroup instead. Only HUB is visible at the guide's top
 * level; ELEMENTS/MACHINES/MISCELLANEOUS/JUNCTION_CATEGORY are all registered (so their items
 * work normally) but hide themselves from the top-level list and are only reachable through HUB.
 */
object Categories {

    val ELEMENTS: ItemGroup by lazy {
        object : ItemGroup(
            SFElementManipulation.instance.key("em_elements"),
            CustomItemStack(Material.PRISMARINE_SHARD, "&aElements")
        ) {
            override fun isVisible(p: Player): Boolean = false
        }
    }

    val MACHINES: ItemGroup by lazy {
        object : ItemGroup(
            SFElementManipulation.instance.key("em_machines"),
            CustomItemStack(Material.BLAST_FURNACE, "&7Machines")
        ) {
            override fun isVisible(p: Player): Boolean = false
        }
    }

    val JUNCTION_CATEGORY: me.gamingoninslin.sf_elementmanipulation.category.JunctionGroup by lazy {
        me.gamingoninslin.sf_elementmanipulation.category.JunctionGroup(
            SFElementManipulation.instance.key("junction_category"),
            CustomItemStack(Material.SMITHING_TABLE, "&fJunctions"),
            3
        )
    }

    val DRUGS_CATEGORY: me.gamingoninslin.sf_elementmanipulation.category.DrugsGroup by lazy {
        me.gamingoninslin.sf_elementmanipulation.category.DrugsGroup(
            SFElementManipulation.instance.key("drugs_category"),
            CustomItemStack(Material.SUGAR, "&eDrugs"),
            4
        )
    }

    val DIMENSIONS: ItemGroup by lazy {
        ItemGroup(
            SFElementManipulation.instance.key("em_dimensions"),
            CustomItemStack(Material.RED_STAINED_GLASS, "&cDimensions")
        )
    }

    val MISCELLANEOUS: ItemGroup by lazy {
        object : ItemGroup(
            SFElementManipulation.instance.key("em_misc"),
            CustomItemStack(Material.LIGHT_WEIGHTED_PRESSURE_PLATE, "&eMisc")
        ) {
            override fun isVisible(p: Player): Boolean = false
        }
    }

    val INFO: ItemGroup by lazy {
        ItemGroup(
            SFElementManipulation.instance.key("em_info"),
            CustomItemStack(Material.KNOWLEDGE_BOOK, "&aInfo")
        )
    }

    // Every junction recipe needs *an* ItemGroup to register into, but its real recipe is a
    // custom 36-slot grid that Slimefun's default per-item recipe view can't render correctly
    // (that's what the old "INCORRECT RECIPES" label upstream was warning you about - it's a
    // fallback list using the wrong renderer). Now that JUNCTION_CATEGORY's real browser is
    // reachable from HUB, this stays registered (so the items still work) but hidden always.
    val JUNCTION_CHEAT: ItemGroup by lazy {
        object : ItemGroup(
            SFElementManipulation.instance.key("junction_cheat"),
            CustomItemStack(Material.SMITHING_TABLE, "&bJunctions (internal)")
        ) {
            override fun isVisible(p: Player): Boolean = false
        }
    }

    val DRUGS_CHEAT: ItemGroup by lazy {
        object : ItemGroup(
            SFElementManipulation.instance.key("drugs_cheat"),
            CustomItemStack(Material.SUGAR, "&bDrugs (internal)")
        ) {
            override fun isVisible(p: Player): Boolean = false
        }
    }

    val HUB: HubItemGroup by lazy {
        HubItemGroup(
            SFElementManipulation.instance.key("em_main"),
            CustomItemStack(Heads.HUB_HEAD.asItemStack(), "&5Elements Manipulation"),
            "&5Elements Manipulation",
            listOf(ELEMENTS, MACHINES, JUNCTION_CATEGORY, MISCELLANEOUS)
        )
    }

    fun setup(addon: SlimefunAddon) {
        ELEMENTS.register(addon)
        MACHINES.register(addon)
        MISCELLANEOUS.register(addon)
        JUNCTION_CATEGORY.register(addon)
        JUNCTION_CHEAT.register(addon)
        HUB.register(addon)
        // DRUGS_CATEGORY.register(addon)
        // DIMENSIONS.register(addon)
        // INFO.register(addon)
        // DRUGS_CHEAT.register(addon)
    }
}
