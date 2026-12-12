package me.gamingoninslin.sf_elementmanipulation.machines

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.core.multiblocks.MultiBlockMachine
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.ItemUtils
import io.github.thebusybiscuit.slimefun4.libraries.paperlib.PaperLib
import io.github.thebusybiscuit.slimefun4.utils.SlimefunUtils
import me.gamingoninslin.sf_elementmanipulation.SFElementManipulation
import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.Effect
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.block.Dispenser
import org.bukkit.entity.Player
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack

class PortalTable(
    category: ItemGroup,
    item: SlimefunItemStack,
    recipe: Array<ItemStack?>,
    blockFace: BlockFace
) : MultiBlockMachine(category, item, recipe, blockFace) {

    override fun onInteract(p: Player, b: Block) {
        val dispBlock = b.getRelative(BlockFace.DOWN)
        val state = PaperLib.getBlockState(dispBlock, false).state

        if (state is Dispenser) {
            val inv = state.inventory
            for (input in RecipeType.getRecipeInputList(this)) {
                if (canCraft(inv, input)) {
                    val output = RecipeType.getRecipeOutputList(this, input).clone()
                    if (SlimefunUtils.canPlayerUseItem(p, output, true)) {
                        craft(dispBlock, p, b, inv, input, output)
                    }
                    return
                }
            }

            if (SlimefunUtils.isInventoryEmpty(inv)) {
                Slimefun.getLocalization().sendMessage(p, "machines.inventory-empty", true)
            } else {
                Slimefun.getLocalization().sendMessage(p, "machines.pattern-not-found", true)
            }
        }
    }

    private fun canCraft(inv: Inventory, recipe: Array<ItemStack?>): Boolean {
        for (j in inv.contents.indices) {
            if (!SlimefunUtils.isItemSimilar(inv.contents[j], recipe[j], true)) {
                return false
            }
        }
        return true
    }

    private fun craft(dispenser: Block, p: Player, b: Block, inv: Inventory, recipe: Array<ItemStack?>, output: ItemStack) {
        val outputInv = findOutputInventory(output, dispenser, inv)

        craftItem(inv, recipe, b)
        if (outputInv != null) {
            outputInv.addItem(output)
        } else {
            dispenser.world.dropItem(b.location, output)
            Slimefun.getLocalization().sendMessage(p, "machines.full-inventory", true)
        }
        p.sendMessage(ChatColor.WHITE.toString() + ChatColor.BOLD + ItemUtils.getItemName(output) + " is done!")
    }

    private fun craftItem(inv: Inventory, recipe: Array<ItemStack?>, b: Block) {
        for (j in 0 until 9) {
            val item = inv.contents.getOrNull(j)
            val recipeItem = recipe.getOrNull(j)
            if (item != null && item.type.name != "AIR" && recipeItem != null && SlimefunUtils.isItemSimilar(item, recipeItem, true)) {
                ItemUtils.consumeItem(item, recipeItem.amount, true)
            }
        }

        val plugin = SFElementManipulation.instance
        Bukkit.getScheduler().runTaskLater(plugin, Runnable {
            b.world.playEffect(b.location, Effect.MOBSPAWNER_FLAMES, 1)
            b.world.spawnParticle(Particle.CLOUD, b.location.add(0.3, 0.4, 0.45), 2, 0.1, 0.1, 0.1, 0.1)
            b.world.playSound(b.location, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f)
        }, 30)
    }

    companion object {
        val PORTAL_TABLE_RECIPETYPE: RecipeType by lazy {
            RecipeType(
                NamespacedKey(SFElementManipulation.instance, "em_portal_table_type"),
                Machines.PORTAL_TABLE,
                "",
                "&dThis is the right place to",
                "&dmanipulate atoms the most subatomic",
                "&dway, and create corners for making inter-dimensional portals"
            )
        }
    }
}
