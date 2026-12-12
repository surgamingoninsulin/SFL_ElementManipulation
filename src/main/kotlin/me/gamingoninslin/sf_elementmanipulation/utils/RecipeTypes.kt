package me.gamingoninslin.sf_elementmanipulation.utils

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import me.gamingoninslin.sf_elementmanipulation.SFElementManipulation
import me.gamingoninslin.sf_elementmanipulation.machines.Machines
import org.bukkit.Material

object RecipeTypes {
    val INFO_BOOK = SlimefunItemStack(
        "EM_INFO_BOOK",
        Material.BOOK,
        "&aInformation book",
        "&2This is an informational book"
    )

    val EM_DECONSTRUCTOR: RecipeType by lazy {
        RecipeType(
            SFElementManipulation.instance.key("em_deconstructor_recipetype"),
            Machines.EMDeconstructor,
            "",
            "&8Extract using the deconstructor"
        )
    }

    val INFO: RecipeType by lazy {
        RecipeType(
            SFElementManipulation.instance.key("em_info_recipetype"),
            INFO_BOOK,
            "",
            "&2This is an informational book, you must make what the \"recipe\" tells you"
        )
    }
}
