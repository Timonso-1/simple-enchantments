package de.timonso.simpleEnchantments.enchantment.impl.emberforge.listener

import de.timonso.simpleEnchantments.enchantment.impl.emberforge.EmberForgeImpl
import de.timonso.simpleEnchantments.enchantment.levelOf
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.inventory.ItemStack

class EmberForgeListener : Listener {

    @EventHandler(ignoreCancelled = true)
    fun onBlockBreak(event: BlockBreakEvent) {
        val player = event.player
        if (player.gameMode == GameMode.CREATIVE) return

        val tool = player.inventory.itemInMainHand
        if (tool.levelOf(EmberForgeImpl) <= 0) return

        val block = event.block

        val drops = block.getDrops(tool, player)
        if (drops.isEmpty()) return

        val smelted = drops.mapNotNull { stack ->
            smeltResult(stack.type)?.let { ItemStack(it, stack.amount) }
        }
        if (smelted.isEmpty()) return

        event.isDropItems = false
        val center = block.location.add(0.5, 0.5, 0.5)
        smelted.forEach { block.world.dropItemNaturally(center, it) }
    }

    private fun smeltResult(material: Material): Material? = when (material) {
        Material.RAW_IRON -> Material.IRON_INGOT
        Material.RAW_GOLD -> Material.GOLD_INGOT
        Material.RAW_COPPER -> Material.COPPER_INGOT
        Material.ANCIENT_DEBRIS -> Material.NETHERITE_SCRAP
        else -> null
    }
}
