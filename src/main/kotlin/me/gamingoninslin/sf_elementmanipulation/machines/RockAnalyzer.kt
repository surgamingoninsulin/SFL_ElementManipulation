package me.gamingoninslin.sf_elementmanipulation.machines

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.attributes.RecipeDisplayItem
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems
import io.github.thebusybiscuit.slimefun4.implementation.operations.CraftingOperation
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import me.gamingoninslin.sf_elementmanipulation.elements.Elements
import me.gamingoninslin.sf_elementmanipulation.gui.MachineGuiBase
import me.gamingoninslin.sf_elementmanipulation.gui.MachineLayout
import me.gamingoninslin.sf_elementmanipulation.misc.Analisis
import me.mrCookieSlime.Slimefun.api.BlockStorage
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.inventory.ItemStack
import java.util.concurrent.ThreadLocalRandom

val ROCK_ANALYZER_LAYOUT = MachineLayout(
    border = intArrayOf(0, 1, 2, 3, 12, 30, 36, 37, 38, 39),
    inputBorder = intArrayOf(9, 10, 11, 18, 20, 27, 28, 29),
    outputBorder = intArrayOf(4, 5, 6, 7, 8, 13, 17, 22, 26, 31, 35, 40, 41, 42, 43, 44),
    inputSlots = intArrayOf(19),
    outputSlots = intArrayOf(14, 15, 16, 23, 24, 25, 32, 33, 34),
    progressBarSlot = 21
)

class RockAnalyzer(
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    recipeType: RecipeType,
    recipe: Array<ItemStack?>
) : MachineGuiBase(itemGroup, item, recipeType, recipe, ROCK_ANALYZER_LAYOUT), RecipeDisplayItem {

    override fun getDisplayRecipes(): List<ItemStack> {
        val displayRecipes = ArrayList<ItemStack>(recipes.size * 4)
        displayRecipes.add(CustomItemStack(Material.STONE, "&7Any stone variants"))
        displayRecipes.add(CustomItemStack(Material.PAPER, "&7Elements according to the stone type you get", "&7Stone types are decided randomly"))
        displayRecipes.add(CustomItemStack(Material.YELLOW_STAINED_GLASS_PANE, "&eBonus results"))
        displayRecipes.add(CustomItemStack(SlimefunItems.STONE_CHUNK, 4))
        val possible = listOf(
            Analisis.HEMATITE, Analisis.MAGNETITE, Analisis.MAGNESIOFERRITE, Analisis.GOETHITE,
            Analisis.HYDROGOETHITE, Analisis.LIMONITE, Analisis.SIDERITE, Analisis.PYRITE,
            Analisis.PYRROTITE, Analisis.ILMENITE, Analisis.FOOL_GOLD, Analisis.CALAVERITE,
            Analisis.BISMITE, Analisis.BISMUTHINITE
        )
        for (result in possible) {
            displayRecipes.add(CustomItemStack(Material.GREEN_STAINED_GLASS_PANE, "&aPossible results"))
            displayRecipes.add(result)
        }
        return displayRecipes
    }

    // Upstream's bonus-output switch has no break statements, so a low random roll
    // cascades into every case below it - preserved as-is rather than "fixed".
    override fun tick(b: Block) {
        val inv = BlockStorage.getInventory(b)
        val currentOperation = getMachineProcessor().getOperation(b)

        if (currentOperation != null) {
            if (takeCharge(b.location)) {
                if (!currentOperation.isFinished) {
                    getMachineProcessor().updateProgressBar(inv, 21, currentOperation)
                    currentOperation.addProgress(1)
                } else {
                    inv.replaceExistingItem(21, CustomItemStack(Material.BLACK_STAINED_GLASS_PANE, " "))

                    for (output in currentOperation.results) {
                        if (inv.hasViewer()) {
                            val n = ThreadLocalRandom.current().nextInt(12)
                            if (n <= 0) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                            }
                            if (n <= 1) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 3), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 4), *outSlots)
                            }
                            if (n <= 2) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.MAGNESIUM.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                            }
                            if (n <= 3) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.HYDROGEN.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 1), *outSlots)
                            }
                            if (n <= 4) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.HYDROGEN.clone(), 8), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 4), *outSlots)
                            }
                            if (n <= 5) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.HYDROGEN.clone(), 6), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                            }
                            if (n <= 6) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.CARBON.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                            }
                            if (n <= 7) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.SILICON.clone(), 2), *outSlots)
                            }
                            if (n <= 8) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.SILICON.clone(), 1), *outSlots)
                            }
                            if (n <= 9) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                            }
                            if (n <= 10) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.BISMUTH.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.OXYGEN.clone(), 3), *outSlots)
                            }
                            if (n <= 11) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.BISMUTH.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.SILICON.clone(), 3), *outSlots)
                            }
                            if (n <= 12) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.GOLD.clone(), 1), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.TELLURIUM.clone(), 2), *outSlots)
                            }
                            if (n <= 13) {
                                inv.pushItem(output.clone(), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.IRON.clone(), 2), *outSlots)
                                inv.pushItem(CustomItemStack(Elements.SILICON.clone(), 3), *outSlots)
                            }
                        } else {
                            inv.pushItem(output.clone(), *outSlots)
                        }
                    }

                    getMachineProcessor().endOperation(b)
                }
            }
        } else {
            val next = findNextRecipe(inv)
            if (next != null) {
                getMachineProcessor().startOperation(b, CraftingOperation(next))
            }
        }
    }

    override fun registerDefaultRecipes() {
        val stoneMaterials = listOf(
            Material.COBBLESTONE, Material.STONE, Material.GRANITE, Material.DIORITE, Material.ANDESITE,
            Material.COBBLED_DEEPSLATE, Material.DEEPSLATE, Material.TUFF, Material.CALCITE,
            Material.DRIPSTONE_BLOCK, Material.POINTED_DRIPSTONE, Material.BASALT
        )
        for (material in stoneMaterials) {
            registerRecipe(4, arrayOf<ItemStack>(ItemStack(material)), arrayOf<ItemStack>(CustomItemStack(SlimefunItems.STONE_CHUNK, 4)))
        }
    }

    override fun getMachineIdentifier(): String = "ROCK_ANALYZER"

    override fun getProgressBar(): ItemStack = ItemStack(Material.SPYGLASS)

    private val outSlots: IntArray get() = getOutputSlots()
}
