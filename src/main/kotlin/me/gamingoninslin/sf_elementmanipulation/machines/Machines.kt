package me.gamingoninslin.sf_elementmanipulation.machines

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineTier
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineType
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems
import io.github.thebusybiscuit.slimefun4.utils.LoreBuilder
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

object Machines {

    val EMDeconstructor = SlimefunItemStack(
        "EM_DECONSTRUCTOR", Material.SMITHING_TABLE, "&fDeconstructor",
        "&8Used to make items from elements", "&8Machine",
        LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE),
        LoreBuilder.power(128, "/s")
    )

    val EMUltraCompressor = SlimefunItemStack(
        "EM_ULTRA_COMPRESSOR", Material.PISTON, "&fUltra compressor",
        "&8Used to compress elements", "&8Machine",
        LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE),
        LoreBuilder.power(4092, "/s")
    )

    val EMJunctionTable = SlimefunItemStack(
        "EM_JUNCTION_TABLE", Material.SMITHING_TABLE, "&aJunction table",
        "&7Used to craft items from elements", "",
        LoreBuilder.power(4096, "per item")
    )

    val DRUGS_TABLE = SlimefunItemStack(
        "EM_DRUGS_TABLE", Material.TINTED_GLASS, "&aDrugs table",
        "&7Used to create drugs]", "",
        LoreBuilder.power(4096, "per item")
    )

    val PORTAL_TABLE = SlimefunItemStack(
        "EM_PORTAL_TABLE", Material.SMITHING_TABLE, "&dPortal table",
        "&7Used to craft Portal corners", "",
        LoreBuilder.power(8192, "per item")
    )

    val ROCK_ANALYZER = SlimefunItemStack(
        "EM_ROCK_ANALYZER", Material.LODESTONE, "&7Rock analyzer",
        "&7Analyzes rocks to get solid elements", "&7like transition-metals", "",
        LoreBuilder.power(512, "/t")
    )

    fun setup(addon: SlimefunAddon) {
        Deconstructor(
            Categories.MACHINES, EMDeconstructor, RecipeType.ENHANCED_CRAFTING_TABLE, arrayOf(
                SlimefunItems.POWER_CRYSTAL, SlimefunItems.ELECTRIC_ORE_GRINDER_3, SlimefunItems.POWER_CRYSTAL,
                SlimefunItems.REINFORCED_PLATE, SlimefunItems.NUCLEAR_REACTOR, SlimefunItems.REINFORCED_PLATE,
                SlimefunItems.REINFORCED_PLATE, SlimefunItems.LARGE_CAPACITOR, SlimefunItems.REINFORCED_PLATE
            )
        ).setProcessingSpeed(1).setCapacity(256).setEnergyConsumption(128).register(addon)

        RockAnalyzer(
            Categories.MACHINES, ROCK_ANALYZER, RecipeType.ENHANCED_CRAFTING_TABLE, arrayOf(
                ItemStack(Material.NETHER_STAR), ItemStack(Material.SPYGLASS), ItemStack(Material.NETHER_STAR),
                SlimefunItems.REINFORCED_PLATE, ItemStack(Material.GLASS), SlimefunItems.REINFORCED_PLATE,
                ItemStack(Material.BLACK_CONCRETE), SlimefunItems.LARGE_CAPACITOR, ItemStack(Material.BLACK_CONCRETE)
            )
        ).setCapacity(2048).setEnergyConsumption(512).setProcessingSpeed(1).register(addon)

        UltraCompressor(
            Categories.MACHINES, EMUltraCompressor, RecipeType.ENHANCED_CRAFTING_TABLE, arrayOf(
                SlimefunItems.ELECTRIC_PRESS_2, SlimefunItems.ELECTRIC_PRESS_2, SlimefunItems.ELECTRIC_PRESS_2,
                SlimefunItems.REINFORCED_PLATE, ItemStack(Material.GLASS), SlimefunItems.REINFORCED_PLATE,
                SlimefunItems.REINFORCED_PLATE, SlimefunItems.LARGE_CAPACITOR, SlimefunItems.REINFORCED_PLATE
            )
        ).setProcessingSpeed(1).setCapacity(64).setEnergyConsumption(16).register(addon)

        JunctionTable(
            Categories.MACHINES, EMJunctionTable, RecipeType.ENHANCED_CRAFTING_TABLE, arrayOf(
                ItemStack(Material.NETHER_STAR), ItemStack(Material.GLASS), ItemStack(Material.NETHER_STAR),
                SlimefunItems.REINFORCED_PLATE, SlimefunItems.CRAFTING_MOTOR, SlimefunItems.REINFORCED_PLATE,
                ItemStack(Material.BLACK_CONCRETE), SlimefunItems.LARGE_CAPACITOR, ItemStack(Material.BLACK_CONCRETE)
            ), 4096
        ).register(addon)

        // DrugsTable / PortalTable are ported (machines/DrugsTable.kt, machines/PortalTable.kt)
        // but left unregistered by default, matching upstream's own commented-out setup().
    }
}
