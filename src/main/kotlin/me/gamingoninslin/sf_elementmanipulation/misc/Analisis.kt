package me.gamingoninslin.sf_elementmanipulation.misc

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import org.bukkit.Material
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemStack

object Analisis {
    val FOOL_GOLD = SlimefunItemStack("EM_FOOL_GOLD", ItemStack(Material.GOLD_NUGGET), "&6Fool's gold", "&8Fake gold", "&8FeS3")
    val HEMATITE = SlimefunItemStack("EM_HEMATITE", ItemStack(Material.IRON_NUGGET), "&7Hematite", "&8Very common in earth", "&8Fe2O3")
    val MAGNETITE = SlimefunItemStack("EM_MAGNETITE", ItemStack(Material.IRON_NUGGET), "&7Magnetite", "&8Magnetic", "&8Fe3O4")
    val MAGNESIOFERRITE = SlimefunItemStack("EM_MAGNESIOFERRITE", ItemStack(Material.IRON_NUGGET), "&7Magnesioferrite", "&8Fumarolic ", "&8MgO-Fe2O3")
    val GOETHITE = SlimefunItemStack("EM_GOETHITE", ItemStack(Material.IRON_NUGGET), "&7Goethite", "&8Can be &4red, &6orange, &8 and &eyellow", "&8Fe2O3-H2O")
    val HYDROGOETHITE = SlimefunItemStack("EM_HYDROGOETHITE", ItemStack(Material.IRON_NUGGET), "&7Hydrogoethite", "&8Kinda contains water", "&83(Fe2O3)-4(H2O)")
    val LIMONITE = SlimefunItemStack("EM_LIMONITE", ItemStack(Material.IRON_NUGGET), "&7Limonite", "&8Not made of lemon. kinda contains water", "&82(Fe2O3)-3(H2O)")
    val SIDERITE = SlimefunItemStack("EM_SIDERITE", ItemStack(Material.IRON_NUGGET), "&7Siderite", "&8Contains carbon", "&8FeCO3")
    val PYRITE = SlimefunItemStack("EM_PYRITE", ItemStack(Material.IRON_NUGGET), "&7Pyrite", "&8Shiny! Reflects some light", "&8FeS2").also { stack ->
        val meta = stack.itemMeta
        meta?.addItemFlags(ItemFlag.HIDE_ENCHANTS)
        stack.itemMeta = meta
        stack.addUnsafeEnchantment(Enchantment.LUCK_OF_THE_SEA, 1)
    }
    val PYRROTITE = SlimefunItemStack("EM_PYRROTITE", ItemStack(Material.IRON_NUGGET), "&7Pyrrotite", "&8Magnetism so small it doesnt work", "&8Fe1S")
    val ILMENITE = SlimefunItemStack("EM_ILMENITE", ItemStack(Material.IRON_NUGGET), "&7Ilmenite", "&8Contains titanium", "&8FeTiO3")
    val BISMUTHINITE = SlimefunItemStack("EM_BISMUTHINITE", Elements.BISMUTH, "&7Bismuthinite", "&dGlows", "&8Bi2S3")
    val BISMITE = SlimefunItemStack("EM_BISMITE", Elements.BISMUTH, "&7Bismite", "&dGlows", "&8Bi2O3")
    val CALAVERITE = SlimefunItemStack("EM_CALAVERITE", ItemStack(Material.GOLD_NUGGET), "&eCalaverite", "&eReal gold", "&8AuTe2")
}
