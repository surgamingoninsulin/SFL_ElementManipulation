package me.gamingoninslin.sf_elementmanipulation.misc

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems
import io.github.thebusybiscuit.slimefun4.implementation.items.blocks.UnplaceableBlock
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

object MiscItems {

    val CLEAR_GLASS_1 = SlimefunItemStack(
        "EM_CLEAR_GLASS_1", Material.GLASS_PANE,
        "&8Clear glass &7(33%)", "&8This glass is more clear than the common", "&8Because the heat separated its molecules"
    )
    val CLEAR_GLASS_2 = SlimefunItemStack(
        "EM_CLEAR_GLASS_2", Material.GLASS_PANE,
        "&7Clear glass &7(66%)", "&7This glass is very clearer than the common",
        "&7Because the heat separated its molecules", "&7too distant one from each other"
    )
    val CLEAR_GLASS_3 = SlimefunItemStack(
        "EM_CLEAR_GLASS_3", Material.GLASS_PANE,
        "&fClear glass", "&fThis glass is so clear that it seems", "&fThere's nothing in your way"
    )
    val SYRINGE = SlimefunItemStack("EM_SYRINGE", Material.END_ROD, "&fSyringe", "&fUsed to put anesthetics")
    val RUBBER_PISTOL = SlimefunItemStack("EM_RUBBER_PISTOL", Material.COAL, "&fRubber pistol", "&fSyringe part")

    fun setup(addon: SlimefunAddon) {
        val e = Elements

        UnplaceableBlock(Categories.MISCELLANEOUS, CLEAR_GLASS_1, RecipeType.SMELTERY, arrayOf<ItemStack?>(
            e.CARBON, e.CARBON, e.CARBON,
            e.CARBON, ItemStack(Material.GLASS_PANE), e.CARBON,
            e.CARBON, e.CARBON, e.CARBON
        )).register(addon)

        UnplaceableBlock(Categories.MISCELLANEOUS, CLEAR_GLASS_2, RecipeType.SMELTERY, arrayOf<ItemStack?>(
            CLEAR_GLASS_1, null, null,
            null, null, null,
            null, null, null
        )).register(addon)

        UnplaceableBlock(Categories.MISCELLANEOUS, CLEAR_GLASS_3, RecipeType.SMELTERY, arrayOf<ItemStack?>(
            CLEAR_GLASS_2, null, null,
            null, null, null,
            null, null, null
        )).register(addon)

        UnplaceableBlock(Categories.MISCELLANEOUS, SYRINGE, RecipeType.SMELTERY, arrayOf<ItemStack?>(
            SlimefunItems.PLASTIC_SHEET, null, SlimefunItems.PLASTIC_SHEET,
            SlimefunItems.PLASTIC_SHEET, null, SlimefunItems.PLASTIC_SHEET,
            SlimefunItems.PLASTIC_SHEET, RUBBER_PISTOL, SlimefunItems.PLASTIC_SHEET
        )).register(addon)

        SlimefunItem(Categories.MISCELLANEOUS, RUBBER_PISTOL, RecipeType.ENHANCED_CRAFTING_TABLE, arrayOf<ItemStack?>(
            e.SULFUR, e.SULFUR, e.SULFUR,
            e.SULFUR, e.CARBON, e.SULFUR,
            e.SULFUR, e.SULFUR, e.SULFUR
        )).register(addon)
    }
}
