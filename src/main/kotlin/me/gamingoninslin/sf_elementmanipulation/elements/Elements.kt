package me.gamingoninslin.sf_elementmanipulation.elements

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import me.gamingoninslin.sf_elementmanipulation.utils.Categories
import me.gamingoninslin.sf_elementmanipulation.utils.RecipeTypes
import net.md_5.bungee.api.ChatColor
import org.bukkit.Material
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemStack

/**
 * Upstream defines ~85 elements as near-identical hand-written SlimefunItemStack blocks
 * (same material/color per family, same Symbol/Atomic number/Atomic mass/group-tag lore
 * pattern). Ported here as one data table + a builder instead, to cut ~600 lines of
 * copy-paste while keeping every item id, material, lore line and atomic value identical
 * to upstream. A handful of elements (Oxygen, Nitrogen, Helium, Neon, Radon, the alkalines)
 * still get their own behavior class, exactly as upstream does.
 */
object Elements {

    private enum class Behavior { NORMAL, OXYGEN, NITROGEN, WATER_REACTIVE, HELIUM, NEON, RADON }

    private const val NON_METALS = "&aElement group: non-metals"
    private const val ALKALINES = "&aElement group: alkalines"
    private const val HALOGENS = "&aElement group: halogens"
    private const val ALKALINE_EARTH = "&aElement group: alkaline earth metals"
    private const val SEMI_METALS = "&aElement group: semi metals"
    private const val OTHER_METALS = "&aElement group: other metals"
    private const val TRANSITION_METALS = "&aElement group: Transition metals"
    private const val NOBLE_GASSES = "&aElement group: Noble gasses"

    private data class Spec(
        val varName: String,
        val id: String,
        val material: Material,
        val colorHex: String,
        val symbol: String,
        val atomicNumber: Int,
        val atomicMass: String,
        val group: String,
        val behavior: Behavior = Behavior.NORMAL,
        val extraLore: List<String> = emptyList(),
        val glow: Boolean = false
    )

    private val SPECS: List<Spec> = listOf(
        // non-metals (LIME_DYE, #38CA08)
        Spec("HYDROGEN", "EM_HYDROGEN", Material.LIME_DYE, "#38CA08", "H", 1, "1.008", NON_METALS),
        Spec("CARBON", "EM_CARBON", Material.LIME_DYE, "#38CA08", "C", 6, "12.011", NON_METALS),
        Spec(
            "NITROGEN", "EM_NITROGEN", Material.LIME_DYE, "#38CA08", "N", 7, "14.007", NON_METALS,
            Behavior.NITROGEN, listOf("&aRight click to \"un-breathe\" &7(Main hand only)")
        ),
        Spec(
            "OXYGEN", "EM_OXYGEN", Material.LIME_DYE, "#38CA08", "O", 8, "15.999", NON_METALS,
            Behavior.OXYGEN, listOf("&aRight-click to breathe &7(Main hand only)")
        ),
        Spec("PHOSPHORUS", "EM_PHOSPHORUS", Material.LIME_DYE, "#38CA08", "P", 15, "30.974", NON_METALS),
        Spec("SULFUR", "SULFUR", Material.LIME_DYE, "#38CA08", "S", 16, "32.065", NON_METALS),
        Spec("SELENIUM", "EM_SELENIUM", Material.LIME_DYE, "#38CA08", "Se", 34, "78.96", NON_METALS),

        // alkalines (ORANGE_DYE, #F3A33B) - water reactive
        Spec("LITHIUM", "EM_LITHIUM", Material.ORANGE_DYE, "#F3A33B", "Li", 3, "6.941", ALKALINES, Behavior.WATER_REACTIVE),
        Spec("SODIUM", "EM_SODIUM", Material.ORANGE_DYE, "#F3A33B", "Na", 11, "22.990", ALKALINES, Behavior.WATER_REACTIVE),
        Spec("POTASSIUM", "EM_POTASSIUM", Material.ORANGE_DYE, "#F3A33B", "K", 19, "39.098", ALKALINES, Behavior.WATER_REACTIVE),
        Spec("RUBIDIUM", "EM_RUBIDIUM", Material.ORANGE_DYE, "#F3A33B", "Rb", 37, "85.468", ALKALINES, Behavior.WATER_REACTIVE),
        Spec("CAESIUM", "EM_CAESIUM", Material.ORANGE_DYE, "#F3A33B", "Cs", 55, "132.905", ALKALINES, Behavior.WATER_REACTIVE),
        Spec("FRANCIUM", "EM_FRANCIUM", Material.ORANGE_DYE, "#F3A33B", "Fr", 87, "[223]", ALKALINES, Behavior.WATER_REACTIVE),

        // halogens (CYAN_DYE, #EEFF00)
        Spec("FLUORINE", "EM_FLUORINE", Material.CYAN_DYE, "#EEFF00", "F", 9, "19.998", HALOGENS),
        Spec("CHLORINE", "EM_CHANGE", Material.CYAN_DYE, "#EEFF00", "Cl", 17, "35.453", HALOGENS),
        Spec("BROMINE", "EM_BROMINE", Material.CYAN_DYE, "#EEFF00", "Br", 35, "79.904", HALOGENS),
        Spec("IODINE", "EM_IODINE", Material.CYAN_DYE, "#EEFF00", "I", 53, "126.904 47", HALOGENS),
        Spec("ASTATINE", "EM_ASTATINE", Material.CYAN_DYE, "#EEFF00", "At", 85, "[210]", HALOGENS),
        Spec("TENNESSINE", "EM_TENNESSINE", Material.CYAN_DYE, "#EEFF00", "Ts", 117, "[294]", HALOGENS),

        // alkaline earth metals (YELLOW_DYE, #EDE342)
        Spec("BERYLLIUM", "EM_BERYLLIUM", Material.YELLOW_DYE, "#EDE342", "Be", 4, "9.012", ALKALINE_EARTH),
        Spec("MAGNESIUM", "EM_MAGNESIUM", Material.YELLOW_DYE, "#EDE342", "Mg", 12, "24.305", ALKALINE_EARTH),
        Spec("CALCIUM", "EM_CALCIUM", Material.YELLOW_DYE, "#EDE342", "Ca", 20, "40.078", ALKALINE_EARTH),
        Spec("STRONTIUM", "EM_STRONTIUM", Material.YELLOW_DYE, "#EDE342", "Sr", 38, "87.62", ALKALINE_EARTH),
        Spec("BARIUM", "EM_BARIUM", Material.YELLOW_DYE, "#EDE342", "Ba", 56, "137.327", ALKALINE_EARTH),
        Spec("RADIUM", "EM_RADIUM", Material.YELLOW_DYE, "#EDE342", "Ra", 88, "[226]", ALKALINE_EARTH),

        // semi-metals (LIGHT_BLUE_DYE, #8B8B8B)
        Spec("BORON", "EM_BORON", Material.LIGHT_BLUE_DYE, "#8B8B8B", "B", 5, "10.811", SEMI_METALS),
        Spec("SILICON", "EM_SILICON", Material.LIGHT_BLUE_DYE, "#8B8B8B", "Si", 14, "28.086", SEMI_METALS),
        Spec("GERMANIUM", "EM_GERMANIUM", Material.LIGHT_BLUE_DYE, "#8B8B8B", "Ge", 32, "72.64", SEMI_METALS),
        Spec("ARSENIC", "EM_ARSENIC", Material.LIGHT_BLUE_DYE, "#8B8B8B", "As", 33, "74.922", SEMI_METALS),
        Spec("ANTIMONY", "EM_ANTIMONY", Material.LIGHT_BLUE_DYE, "#8B8B8B", "Sb", 51, "121.76", SEMI_METALS),
        Spec("TELLURIUM", "EM_TELLURIUM", Material.LIGHT_BLUE_DYE, "#8B8B8B", "Te", 52, "127.6", SEMI_METALS),
        Spec("POLONIUM", "EM_POLONIUM", Material.LIGHT_BLUE_DYE, "#8B8B8B", "Po", 84, "[210]", SEMI_METALS),

        // other metals (GRAY_DYE, #8B8B8B)
        Spec("ALUMINUM", "EM_ALUMINUM", Material.GRAY_DYE, "#8B8B8B", "Al", 13, "26.982", OTHER_METALS),
        Spec("GALLIUM", "EM_GALLIUM", Material.GRAY_DYE, "#8B8B8B", "Ga", 31, "69.723", OTHER_METALS),
        Spec("INDIUM", "EM_INDIUM", Material.GRAY_DYE, "#8B8B8B", "In", 49, "114.818", OTHER_METALS),
        Spec("THALLIUM", "EM_THALLIUM", Material.GRAY_DYE, "#8B8B8B", "Tl", 81, "204.383", OTHER_METALS),
        Spec("NIHONIUM", "EM_NIHONIUM", Material.GRAY_DYE, "#8B8B8B", "Nh", 113, "[286]", OTHER_METALS),
        Spec("TIN", "EM_TIN", Material.GRAY_DYE, "#8B8B8B", "Sn", 50, "118.71", OTHER_METALS),
        Spec("LEAD", "EM_LEAD", Material.GRAY_DYE, "#8B8B8B", "Pb", 82, "207.2", OTHER_METALS),
        Spec("FLEROVIUM", "EM_FLEROVIUM", Material.GRAY_DYE, "#8B8B8B", "Fl", 114, "[289]", OTHER_METALS),
        Spec("BISMUTH", "EM_BISMUTH", Material.GRAY_DYE, "#8B8B8B", "Bi", 83, "208.98", OTHER_METALS, glow = true),
        Spec("MOSCOVIUM", "EM_MOSCOVIUM", Material.GRAY_DYE, "#8B8B8B", "Mc", 115, "[288]", OTHER_METALS),
        Spec("LIVERMORIUM", "EM_LIVERMORIUM", Material.GRAY_DYE, "#8B8B8B", "Lv", 116, "[293]", OTHER_METALS),

        // transition metals (MAGENTA_DYE, #f08080)
        Spec("SCANDIUM", "EM_SCANDIUM", Material.MAGENTA_DYE, "#f08080", "Sc", 21, "44.956", TRANSITION_METALS),
        Spec("VANADIUM", "EM_VANADIUM", Material.MAGENTA_DYE, "#f08080", "V", 23, "50.942", TRANSITION_METALS),
        Spec("CHROMIUM", "EM_CHROMIUM", Material.MAGENTA_DYE, "#f08080", "Cr", 24, "51.996", TRANSITION_METALS),
        Spec("MANGANESE", "EM_MANGANESE", Material.MAGENTA_DYE, "#f08080", "Mn", 25, "54.938", TRANSITION_METALS),
        Spec("IRON", "EM_IRON", Material.MAGENTA_DYE, "#f08080", "Fe", 26, "55.845", TRANSITION_METALS),
        Spec("COBALT", "EM_COBALT", Material.MAGENTA_DYE, "#f08080", "Co", 27, "58.933", TRANSITION_METALS),
        Spec("NICKEL", "EM_NICKEL", Material.MAGENTA_DYE, "#f08080", "Ni", 28, "58.693", TRANSITION_METALS),
        Spec("COPPER", "EM_COPPER", Material.MAGENTA_DYE, "#f08080", "Cu", 29, "63.546", TRANSITION_METALS),
        Spec("ZINC", "EM_ZINC", Material.MAGENTA_DYE, "#f08080", "Zn", 30, "65.409", TRANSITION_METALS),
        Spec("YTTRIUM", "EM_YTTRIUM", Material.MAGENTA_DYE, "#f08080", "Y", 39, "88.906", TRANSITION_METALS),
        Spec("ZIRCONIUM", "EM_ZIRCONIUM", Material.MAGENTA_DYE, "#f08080", "Zr", 40, "91.224", TRANSITION_METALS),
        Spec("NIOBIUM", "EM_NIOBIUM", Material.MAGENTA_DYE, "#f08080", "Nb", 41, "92.906", TRANSITION_METALS),
        Spec("MOLYBDENUM", "EM_MOLYBDENUM", Material.MAGENTA_DYE, "#f08080", "Mo", 42, "95.94", TRANSITION_METALS),
        Spec("TECHNETIUM", "EM_TECHNETIUM", Material.MAGENTA_DYE, "#f08080", "Tc", 43, "[98]", TRANSITION_METALS),
        Spec("RUTHENIUM", "EM_RUTHENIUM", Material.MAGENTA_DYE, "#f08080", "Ru", 44, "101.07", TRANSITION_METALS),
        Spec("RHODIUM", "EM_RHODIUM", Material.MAGENTA_DYE, "#f08080", "Rh", 45, "102.905 50", TRANSITION_METALS),
        Spec("PALLADIUM", "EM_PALLADIUM", Material.MAGENTA_DYE, "#f08080", "Pd", 46, "106.42", TRANSITION_METALS),
        Spec("SILVER", "EM_SILVER", Material.MAGENTA_DYE, "#f08080", "Ag", 47, "107.868", TRANSITION_METALS),
        Spec("CADMIUM", "EM_CADMIUM", Material.MAGENTA_DYE, "#f08080", "Cd", 48, "112.411", TRANSITION_METALS),
        Spec("HAFNIUM", "EM_HAFNIUM", Material.MAGENTA_DYE, "#f08080", "Hf", 72, "178.49", TRANSITION_METALS),
        Spec("TANTALUM", "EM_TANTALUM", Material.MAGENTA_DYE, "#f08080", "Ta", 73, "180.948", TRANSITION_METALS),
        Spec("TUNGSTEN", "EM_TUNGSTEN", Material.MAGENTA_DYE, "#f08080", "W", 74, "183.84", TRANSITION_METALS),
        Spec("RHENIUM", "EM_RHENIUM", Material.MAGENTA_DYE, "#f08080", "Re", 75, "186.207", TRANSITION_METALS),
        Spec("PLATINUM", "EM_PLATINUM", Material.MAGENTA_DYE, "#f08080", "Pt", 78, "195.084", TRANSITION_METALS),
        Spec("GOLD", "EM_GOLD", Material.MAGENTA_DYE, "#f08080", "Au", 79, "196.967", TRANSITION_METALS),
        Spec("MERCURY", "EM_MERCURY", Material.MAGENTA_DYE, "#f08080", "Hg", 80, "200.59", TRANSITION_METALS),
        Spec("RUTHERFORDIUM", "EM_RUTHERFORDIUM", Material.MAGENTA_DYE, "#f08080", "Rf", 104, "261", TRANSITION_METALS),
        Spec("DUBNIUM", "EM_DUBNIUM", Material.MAGENTA_DYE, "#f08080", "Db", 105, "[262]", TRANSITION_METALS),
        Spec("SEABORGIUM", "EM_SEABORGIUM", Material.MAGENTA_DYE, "#f08080", "Sg", 106, "[266]", TRANSITION_METALS),
        Spec("BOHRIUM", "EM_BOHRIUM", Material.MAGENTA_DYE, "#f08080", "Bh", 107, "[264]", TRANSITION_METALS),
        Spec("HASSIUM", "EM_HASSIUM", Material.MAGENTA_DYE, "#f08080", "Hs", 108, "[277]", TRANSITION_METALS),
        Spec("MEITNERIUM", "EM_MEITNERIUM", Material.MAGENTA_DYE, "#f08080", "Mt", 109, "[268]", TRANSITION_METALS),
        Spec("DARMSTADTIUM", "EM_DARMSTADTIUM", Material.MAGENTA_DYE, "#f08080", "Ds", 110, "[271]", TRANSITION_METALS),
        Spec("ROENTGENIUM", "EM_ROENTGENIUM", Material.MAGENTA_DYE, "#f08080", "Rg", 111, "[272]", TRANSITION_METALS),
        Spec("COPERNICIUM", "EM_COPERNICIUM", Material.MAGENTA_DYE, "#f08080", "Cn", 112, "[277]", TRANSITION_METALS),

        // noble gasses (CYAN_DYE, #0097B1)
        Spec(
            "HELIUM", "EM_HELIUM", Material.CYAN_DYE, "#0097B1", "He", 2, "4.008", NOBLE_GASSES,
            Behavior.HELIUM, listOf("&aRight-click to levitate &7(Main hand only)")
        ),
        Spec(
            "NEON", "EM_NEON", Material.CYAN_DYE, "#0097B1", "Ne", 10, "20.18", NOBLE_GASSES,
            Behavior.NEON, listOf("&aRight-click in a sign to make it glow &7(Main hand only)")
        ),
        Spec("ARGON", "EM_ARGON", Material.CYAN_DYE, "#0097B1", "Ar", 18, "39.948", NOBLE_GASSES),
        Spec("KRYPTON", "EM_KRYPTON", Material.CYAN_DYE, "#0097B1", "Kr", 36, "83.798", NOBLE_GASSES),
        Spec("XENON", "EM_XENON", Material.CYAN_DYE, "#0097B1", "Xe", 54, "131.293", NOBLE_GASSES),
        Spec(
            "RADON", "EM_RADON", Material.CYAN_DYE, "#0097B1", "Rn", 86, "[220]", NOBLE_GASSES,
            Behavior.RADON, listOf("&aDo not breathe &7(Main hand only)")
        ),
        Spec("OGANESSON", "EM_OGANESSON", Material.CYAN_DYE, "#0097B1", "Og", 118, "[294]", NOBLE_GASSES)
    )

    private fun build(spec: Spec): SlimefunItemStack {
        val displayName = spec.varName.lowercase().replaceFirstChar { it.titlecase() }
        val lore = buildList {
            add("&8Symbol: ${spec.symbol}")
            add("&8Atomic number: ${spec.atomicNumber}")
            add("&8Atomic mass: ${spec.atomicMass}")
            add(spec.group)
            addAll(spec.extraLore)
        }
        val stack = SlimefunItemStack(
            spec.id,
            spec.material,
            "${ChatColor.of(spec.colorHex)}$displayName",
            *lore.toTypedArray()
        )
        if (spec.glow) {
            val meta = stack.itemMeta
            meta?.addItemFlags(ItemFlag.HIDE_ENCHANTS)
            stack.itemMeta = meta
            stack.addUnsafeEnchantment(Enchantment.LUCK_OF_THE_SEA, 1)
        }
        return stack
    }

    private val items: Map<String, SlimefunItemStack> by lazy {
        SPECS.associate { it.varName to build(it) }
    }

    private fun emptyRecipe(): Array<ItemStack?> = arrayOfNulls(9)

    fun setup(addon: SlimefunAddon) {
        for (spec in SPECS) {
            val item = items.getValue(spec.varName)
            val slimefunItem: SlimefunItem = when (spec.behavior) {
                Behavior.OXYGEN -> Oxygen(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
                Behavior.NITROGEN -> Nitrogen(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
                Behavior.WATER_REACTIVE -> WaterReactiveElement(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
                Behavior.HELIUM -> Helium(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
                Behavior.NEON -> Neon(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
                Behavior.RADON -> Radon(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
                Behavior.NORMAL -> ChemicalElements(Categories.ELEMENTS, item, RecipeTypes.EM_DECONSTRUCTOR, emptyRecipe())
            }
            slimefunItem.register(addon)
        }
    }

    // Named accessors for the elements referenced by other machines/items elsewhere in the addon.
    val HYDROGEN: SlimefunItemStack get() = items.getValue("HYDROGEN")
    val OXYGEN: SlimefunItemStack get() = items.getValue("OXYGEN")
    val CARBON: SlimefunItemStack get() = items.getValue("CARBON")
    val NITROGEN: SlimefunItemStack get() = items.getValue("NITROGEN")
    val CALCIUM: SlimefunItemStack get() = items.getValue("CALCIUM")
    val GOLD: SlimefunItemStack get() = items.getValue("GOLD")
    val COPPER: SlimefunItemStack get() = items.getValue("COPPER")
    val SODIUM: SlimefunItemStack get() = items.getValue("SODIUM")
    val SILICON: SlimefunItemStack get() = items.getValue("SILICON")
    val BERYLLIUM: SlimefunItemStack get() = items.getValue("BERYLLIUM")
    val ALUMINUM: SlimefunItemStack get() = items.getValue("ALUMINUM")
    val IRON: SlimefunItemStack get() = items.getValue("IRON")
    val MAGNESIUM: SlimefunItemStack get() = items.getValue("MAGNESIUM")
    val BISMUTH: SlimefunItemStack get() = items.getValue("BISMUTH")
    val TELLURIUM: SlimefunItemStack get() = items.getValue("TELLURIUM")
    val SULFUR: SlimefunItemStack get() = items.getValue("SULFUR")
    val SILVER: SlimefunItemStack get() = items.getValue("SILVER")
}
