package me.gamingoninslin.sf_elementmanipulation.utils

import io.github.thebusybiscuit.slimefun4.libraries.dough.skins.PlayerSkin
import io.github.thebusybiscuit.slimefun4.utils.SlimefunUtils
import org.bukkit.inventory.ItemStack
import java.nio.charset.StandardCharsets
import java.util.UUID

enum class Heads(val texture: String) {
    HUB_HEAD("b51702a0bd387783a4f4e47cfa48a7a17c8bcc2336eb6088a178834d783da707"),
    PORTAL_CENTER("20f7cc0e855b48110028d648b67190ecd334801eaf2572ac3c0d4ca9d6ce80f"),
    TOP_LEFT_PORTAL("a4abcad181add45705b3382665c662b22aace9c64e8d37b1c965b4b4bc5d6b3"),
    TOP_RIGHT_PORTAL("1c8b5976e59bd7f0b121426366a0db049e809dda74914603dc6d4fac781e578e"),
    BOTTOM_LEFT_PORTAL("cd31f29add46dc2a5b04b73d4b8217dff2e25b8c2b6a96f3c702716c4325c23a"),
    BOTTOM_RIGHT_PORTAL("549e7ff19a6619b0be11218ac337163f9924e01bc52b60032ef321b5136d4e17");

    val uniqueId: UUID = UUID.nameUUIDFromBytes(texture.toByteArray(StandardCharsets.UTF_8))

    fun asItemStack(): ItemStack = SlimefunUtils.getCustomHead(texture)

    fun asSkin(): PlayerSkin = PlayerSkin.fromHashCode(texture)

    companion object {
        fun fromHashCode(hashCode: String): PlayerSkin {
            val uuid = UUID.nameUUIDFromBytes(hashCode.toByteArray(StandardCharsets.UTF_8))
            return PlayerSkin.fromHashCode(uuid, hashCode)
        }
    }
}
