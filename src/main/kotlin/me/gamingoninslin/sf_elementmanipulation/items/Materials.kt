package me.gamingoninslin.sf_elementmanipulation.items

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import me.gamingoninslin.sf_elementmanipulation.machines.JunctionTable
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

object Materials {

    val WATER_BUCKET = SlimefunItemStack("EM_WATERBUCKET", Material.WATER_BUCKET, "&fWater bucket", "&fUsable in vanilla workbench")
    val CARROT = SlimefunItemStack("EM_CARROT", Material.CARROT, "&fCarrot", "&fUsable in vanilla workbench")
    val COCOA = SlimefunItemStack("EM_COCOA", Material.COCOA_BEANS, "&fCocoa beans", "&fUsable in vanilla workbench")
    val NETHER_WART = SlimefunItemStack("EM_WART", Material.NETHER_WART, "&fNether wart", "&fUsable in vanilla workbench")
    val POTATO = SlimefunItemStack("EM_POTATO", Material.POTATO, "&fPotato", "&fUsable in vanilla workbench")
    val PUMPKIN_SEEDS = SlimefunItemStack("EM_PUMPKIN_SEEDS", Material.PUMPKIN_SEEDS, "&fPumpkin seeds", "&fUsable in vanilla workbench")
    val REDSTONE = SlimefunItemStack("EM_REDSTONE", Material.REDSTONE, "&fRedstone", "&fUsable in vanilla workbench")
    val SWEET_BERRIES = SlimefunItemStack("EM_BERRIES", Material.SWEET_BERRIES, "&fSweet berries", "&fUsable in vanilla workbench")
    val WHEAT_SEEDS = SlimefunItemStack("EM_WHEAT_SEEDS", Material.WHEAT_SEEDS, "&fWheat seeds", "&fUsable in vanilla workbench")
    val APPLE = SlimefunItemStack("EM_APPLE", Material.APPLE, "&fApple", "&fUsable in vanilla workbench")
    val BEETROOT_SEEDS = SlimefunItemStack("EM_BEETROOT_SEEDS", Material.BEETROOT_SEEDS, "&fBeetroot seeds", "&fUsable in vanilla workbench")
    val BONE = SlimefunItemStack("EM_BONE", Material.BONE, "&fBone", "&fUsable in vanilla workbench")
    val GOLD_INGOT = SlimefunItemStack("EM_GOLD_INGOT", Material.GOLD_NUGGET, "&fGold ingot", "&fUsable in vanilla workbench")
    val HONEY = SlimefunItemStack("EM_HONEY", Material.HONEY_BOTTLE, "&fHoney bottle", "&fUsable in vanilla workbench")
    val INK = SlimefunItemStack("EM_INK", Material.INK_SAC, "&fInk sac", "&fUsable in vanilla workbench")
    val LAPIS_LAZULI = SlimefunItemStack("EM_LAPIS", Material.LAPIS_LAZULI, "&fLapis lazuli", "&fUsable in vanilla workbench")
    val MELON_SEEDS = SlimefunItemStack("EM_MELON_SEEDS", Material.MELON_SLICE, "&fMelon seeds", "&fUsable in vanilla workbench")
    val POISON_POTATO = SlimefunItemStack("EM_POISON_POTATO", Material.POISONOUS_POTATO, "&fPoisonous potato", "&fUsable in vanilla workbench")
    val SUGAR = SlimefunItemStack("EM_SUGAR", Material.SUGAR, "&fSugar", "&fUsable in vanilla workbench")
    val CLAY = SlimefunItemStack("EM_CLAY", Material.CLAY_BALL, "&fClay ball", "&fUsable in vanilla workbench")
    val COAL = SlimefunItemStack("EM_COAL", Material.COAL, "&fCoal", "&fUsable in vanilla workbench")
    val DIAMOND = SlimefunItemStack("EM_DIAMOND", Material.DIAMOND, "&fDiamond", "&fUsable in vanilla workbench")
    val EMERALD = SlimefunItemStack("EM_EMERALD", Material.EMERALD, "&fEmerald", "&fUsable in vanilla workbench")
    val FLINT = SlimefunItemStack("EM_FLINT", Material.FLINT, "&fFlint", "&fUsable in vanilla workbench")
    val TEAR = SlimefunItemStack("EM_TEAR", Material.GHAST_TEAR, "&fGhast tear", "&fUsable in vanilla workbench")
    val QUARTZ = SlimefunItemStack("EM_QUARTZ", Material.QUARTZ, "&fNether quartz", "&fUsable in vanilla workbench")
    val SAND = SlimefunItemStack("EM_SAND", Material.SAND, "&fSand", "&fUsable in vanilla workbench")
    val EGG = SlimefunItemStack("EM_EGG", Material.EGG, "&fEgg", "&fUsable in vanilla workbench")
    val LEAVES = SlimefunItemStack("EM_LEAVES", Material.OAK_LEAVES, "&fOak leaves", "&fUsable in vanilla workbench")
    val MAGMA = SlimefunItemStack("EM_MAGMA_BALL", Material.MAGMA_CREAM, "&fMagma ball", "&fUsable in vanilla workbench")
    val TERRACOTA = SlimefunItemStack("EM_TERRACOTA", Material.TERRACOTTA, "&fTerracota", "&fUsable in vanilla workbench")
    val OBSIDIAN = SlimefunItemStack("EM_OBSIDIAN", Material.OBSIDIAN, "&fObsidian", "&fUsable in vanilla workbench")
    val GLASS = SlimefunItemStack("EM_GLASS", Material.GLASS, "&fGlass", "&fUsable in vanilla workbench")
    val SUGAR_CANE = SlimefunItemStack("EM_SUGAR_CANE", Material.SUGAR_CANE, "&fSugar cane", "&fUsable in vanilla workbench")

    private fun r(vararg items: ItemStack?): Array<ItemStack?> = arrayOf(*items)

    fun setup(addon: SlimefunAddon) {
        val e = Elements
        val type = JunctionTable.TYPE

        Item(Categories.JUNCTION_CHEAT, CARROT, type, r(
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, null, null, null, null, e.CARBON,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.CARBON,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.CARBON,
            e.CARBON, null, null, null, null, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, COCOA, type, r(
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, null, null, null, null, e.CARBON,
            e.NITROGEN, null, e.OXYGEN, e.OXYGEN, null, e.NITROGEN,
            e.NITROGEN, null, e.OXYGEN, e.OXYGEN, null, e.NITROGEN,
            e.HYDROGEN, null, null, null, null, e.HYDROGEN,
            e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, NETHER_WART, type, r(
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.CARBON,
            e.CARBON, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.HYDROGEN, e.CARBON,
            e.CARBON, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.HYDROGEN, e.CARBON,
            e.CARBON, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, POTATO, type, r(
            e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN,
            e.HYDROGEN, null, null, null, null, e.HYDROGEN,
            e.HYDROGEN, null, e.OXYGEN, e.OXYGEN, null, e.HYDROGEN,
            e.CARBON, null, e.OXYGEN, e.OXYGEN, null, e.CARBON,
            e.CARBON, null, null, null, null, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, PUMPKIN_SEEDS, type, r(
            null, null, null, null, null, null,
            null, null, e.HYDROGEN, null, null, null,
            null, e.HYDROGEN, e.HYDROGEN, null, null, null,
            null, null, null, e.OXYGEN, e.OXYGEN, null,
            null, null, null, e.OXYGEN, null, null,
            null, null, null, null, null, null
        )).register(addon)

        val emRedstone = MultiOutputItem(Categories.JUNCTION_CHEAT, REDSTONE, type, r(
            null, SlimefunItems.PLASTIC_SHEET, e.COPPER, e.COPPER, SlimefunItems.PLASTIC_SHEET, null,
            null, SlimefunItems.PLASTIC_SHEET, e.COPPER, e.COPPER, SlimefunItems.PLASTIC_SHEET, null,
            null, SlimefunItems.PLASTIC_SHEET, e.COPPER, e.COPPER, SlimefunItems.PLASTIC_SHEET, null,
            null, SlimefunItems.PLASTIC_SHEET, e.COPPER, e.COPPER, SlimefunItems.PLASTIC_SHEET, null,
            null, SlimefunItems.PLASTIC_SHEET, e.COPPER, e.COPPER, SlimefunItems.PLASTIC_SHEET, null,
            null, SlimefunItems.PLASTIC_SHEET, e.COPPER, e.COPPER, SlimefunItems.PLASTIC_SHEET, null
        ), SlimefunItemStack(REDSTONE, 64))

        Item(Categories.JUNCTION_CHEAT, SWEET_BERRIES, type, r(
            e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN,
            e.HYDROGEN, e.HYDROGEN, null, null, e.HYDROGEN, e.HYDROGEN,
            e.HYDROGEN, null, e.OXYGEN, e.OXYGEN, null, e.HYDROGEN,
            e.CARBON, null, e.OXYGEN, e.OXYGEN, null, e.CARBON,
            e.CARBON, e.CARBON, null, null, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, WHEAT_SEEDS, type, r(
            null, null, null, null, null, null,
            null, null, e.CARBON, null, null, null,
            null, e.CARBON, e.CARBON, null, null, null,
            null, null, null, e.OXYGEN, e.OXYGEN, null,
            null, null, null, e.OXYGEN, null, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, APPLE, type, r(
            null, null, null, e.OXYGEN, null, null,
            null, e.HYDROGEN, e.HYDROGEN, e.OXYGEN, e.CARBON, null,
            null, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.CARBON, null,
            null, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.CARBON, null,
            null, e.HYDROGEN, e.OXYGEN, e.CARBON, e.CARBON, null,
            null, null, e.OXYGEN, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, BEETROOT_SEEDS, type, r(
            e.CARBON, null, null, null, null, e.CARBON,
            e.CARBON, e.HYDROGEN, null, null, e.HYDROGEN, e.CARBON,
            e.CARBON, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.HYDROGEN, e.CARBON,
            e.CARBON, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.HYDROGEN, e.CARBON,
            e.CARBON, e.HYDROGEN, null, null, e.HYDROGEN, e.CARBON,
            e.CARBON, null, null, null, null, e.CARBON
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, BONE, type, r(
            null, e.OXYGEN, e.CALCIUM, e.CALCIUM, e.OXYGEN, null,
            null, e.OXYGEN, e.CALCIUM, e.CALCIUM, e.OXYGEN, null,
            null, e.OXYGEN, e.CALCIUM, e.CALCIUM, e.OXYGEN, null,
            null, e.OXYGEN, e.CALCIUM, e.CALCIUM, e.OXYGEN, null,
            null, e.OXYGEN, e.CALCIUM, e.CALCIUM, e.OXYGEN, null,
            null, e.OXYGEN, e.CALCIUM, e.CALCIUM, e.OXYGEN, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, GOLD_INGOT, type, r(
            null, null, e.GOLD, e.GOLD, null, null,
            null, null, e.GOLD, e.GOLD, null, null,
            null, null, e.GOLD, e.GOLD, null, null,
            null, null, e.GOLD, e.GOLD, null, null,
            null, null, e.GOLD, e.GOLD, null, null,
            null, null, e.GOLD, e.GOLD, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, HONEY, type, r(
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.OXYGEN,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.OXYGEN,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.OXYGEN,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.OXYGEN,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.OXYGEN,
            e.CARBON, null, e.HYDROGEN, e.HYDROGEN, null, e.OXYGEN
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, INK, type, r(
            null, null, null, null, null, null,
            null, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, null,
            null, e.HYDROGEN, e.CARBON, e.CARBON, e.HYDROGEN, null,
            null, e.HYDROGEN, e.CARBON, e.CARBON, e.HYDROGEN, null,
            null, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, null,
            null, null, null, null, null, null
        )).register(addon)

        val emLapis = MultiOutputItem(Categories.JUNCTION_CHEAT, LAPIS_LAZULI, type, r(
            e.SODIUM, e.SODIUM, e.OXYGEN, e.OXYGEN, e.CALCIUM, e.CALCIUM,
            e.SODIUM, e.SILICON, e.SULFUR, e.SULFUR, e.SILICON, e.CALCIUM,
            e.SODIUM, e.ALUMINUM, ItemStack(Material.BLUE_DYE), ItemStack(Material.BLUE_DYE), e.ALUMINUM, e.CALCIUM,
            e.SODIUM, e.ALUMINUM, ItemStack(Material.BLUE_DYE), ItemStack(Material.BLUE_DYE), e.ALUMINUM, e.CALCIUM,
            e.SODIUM, e.SILICON, e.SULFUR, e.SULFUR, e.SILICON, e.CALCIUM,
            e.SODIUM, e.SODIUM, e.OXYGEN, e.OXYGEN, e.CALCIUM, e.CALCIUM
        ), SlimefunItemStack(LAPIS_LAZULI, 64))

        Item(Categories.JUNCTION_CHEAT, MELON_SEEDS, type, r(
            null, null, e.HYDROGEN, e.HYDROGEN, null, null,
            null, e.HYDROGEN, e.CARBON, e.CARBON, e.HYDROGEN, null,
            e.HYDROGEN, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.HYDROGEN,
            null, e.HYDROGEN, e.CARBON, e.CARBON, e.HYDROGEN, null,
            null, null, e.HYDROGEN, e.HYDROGEN, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, POISON_POTATO, type, r(
            e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN,
            e.HYDROGEN, e.SILVER, null, null, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, null, e.OXYGEN, e.OXYGEN, null, e.HYDROGEN,
            e.CARBON, null, e.OXYGEN, e.OXYGEN, null, e.CARBON,
            e.CARBON, e.CARBON, null, null, e.NITROGEN, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, SUGAR, type, r(
            e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN, e.HYDROGEN
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, CLAY, type, r(
            null, null, null, null, null, null,
            null, null, null, null, null, null,
            null, null, e.SILICON, e.OXYGEN, null, null,
            null, null, e.OXYGEN, null, null, null,
            null, null, null, null, null, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, COAL, type, r(
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        val emEmerald = MultiOutputItem(Categories.JUNCTION_CHEAT, EMERALD, type, r(
            e.BERYLLIUM, e.BERYLLIUM, e.SILICON, e.SILICON, e.OXYGEN, e.OXYGEN,
            e.BERYLLIUM, e.SILICON, e.SILICON, e.SILICON, e.SILICON, e.OXYGEN,
            e.SILICON, e.SILICON, e.SILICON, e.SILICON, e.SILICON, e.SILICON,
            e.SILICON, e.SILICON, e.SILICON, e.SILICON, e.SILICON, e.SILICON,
            e.ALUMINUM, e.SILICON, e.SILICON, e.SILICON, e.SILICON, e.OXYGEN,
            e.ALUMINUM, e.ALUMINUM, e.SILICON, e.SILICON, e.OXYGEN, e.OXYGEN
        ), SlimefunItemStack(EMERALD, 64))

        Item(Categories.JUNCTION_CHEAT, FLINT, type, r(
            null, null, null, null, null, null,
            null, null, null, null, null, null,
            null, null, null, e.OXYGEN, null, null,
            null, null, e.OXYGEN, e.SILICON, null, null,
            null, null, null, null, null, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, TEAR, type, r(
            null, null, null, null, null, null,
            null, null, null, null, null, null,
            null, null, e.HYDROGEN, e.HYDROGEN, null, null,
            null, null, e.HYDROGEN, e.SODIUM, null, null,
            null, null, null, null, null, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, WATER_BUCKET, type, r(
            null, null, null, null, null, null,
            null, null, null, null, null, null,
            null, null, e.OXYGEN, e.HYDROGEN, null, null,
            null, null, e.HYDROGEN, ItemStack(Material.BUCKET), null, null,
            null, null, null, null, null, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, QUARTZ, type, r(
            null, null, null, null, null, null,
            null, null, null, null, null, null,
            null, null, e.OXYGEN, null, null, null,
            null, null, e.SILICON, e.OXYGEN, null, null,
            null, null, null, null, null, null,
            null, null, null, null, null, null
        )).register(addon)

        // blocks

        Item(Categories.JUNCTION_CHEAT, SAND, type, r(
            e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON,
            e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN,
            e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON,
            e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN,
            e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON,
            e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN, e.SILICON, e.OXYGEN
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, EGG, type, r(
            null, null, null, null, null, null,
            null, null, e.CALCIUM, e.CALCIUM, null, null,
            null, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, null,
            null, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, null,
            null, null, e.CARBON, e.CARBON, null, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, LEAVES, type, r(
            null, null, null, null, null, null,
            e.HYDROGEN, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.HYDROGEN, e.HYDROGEN,
            e.CARBON, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.CARBON,
            e.CARBON, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.CARBON,
            e.HYDROGEN, e.HYDROGEN, e.OXYGEN, e.OXYGEN, e.HYDROGEN, e.HYDROGEN,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, MAGMA, type, r(
            null, null, null, null, null, null,
            null, e.MAGNESIUM, e.MAGNESIUM, e.MAGNESIUM, e.MAGNESIUM, null,
            null, e.MAGNESIUM, e.SILICON, e.OXYGEN, e.MAGNESIUM, null,
            null, e.MAGNESIUM, e.OXYGEN, e.IRON, e.MAGNESIUM, null,
            null, e.MAGNESIUM, e.MAGNESIUM, e.MAGNESIUM, e.MAGNESIUM, null,
            null, null, null, null, null, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, TERRACOTA, type, r(
            e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON,
            e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM,
            e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON,
            e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM,
            e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON,
            e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM, e.SILICON, e.ALUMINUM
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, OBSIDIAN, type, r(
            e.SILICON, e.OXYGEN, e.IRON, e.OXYGEN, e.OXYGEN, null,
            e.OXYGEN, e.IRON, e.IRON, e.OXYGEN, e.OXYGEN, null,
            e.SILICON, e.OXYGEN, e.IRON, e.OXYGEN, e.OXYGEN, null,
            e.OXYGEN, e.IRON, e.IRON, e.OXYGEN, e.OXYGEN, null,
            e.SILICON, e.OXYGEN, e.IRON, e.OXYGEN, e.OXYGEN, null,
            e.OXYGEN, e.IRON, e.IRON, e.OXYGEN, e.OXYGEN, null
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, GLASS, type, r(
            e.SODIUM, e.CARBON, e.OXYGEN, e.OXYGEN, e.OXYGEN, e.SODIUM,
            e.OXYGEN, null, null, null, null, e.CARBON,
            e.OXYGEN, null, null, null, null, e.OXYGEN,
            e.OXYGEN, null, null, null, null, e.OXYGEN,
            e.CARBON, null, null, null, null, e.OXYGEN,
            e.SODIUM, e.OXYGEN, e.OXYGEN, e.OXYGEN, e.CARBON, e.SODIUM
        )).register(addon)

        Item(Categories.JUNCTION_CHEAT, SUGAR_CANE, type, r(
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON,
            e.HYDROGEN, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.OXYGEN, e.OXYGEN, e.CARBON, e.HYDROGEN,
            e.HYDROGEN, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.HYDROGEN,
            e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        emRedstone.register(addon)
        emLapis.register(addon)
        emEmerald.register(addon)
    }
}
