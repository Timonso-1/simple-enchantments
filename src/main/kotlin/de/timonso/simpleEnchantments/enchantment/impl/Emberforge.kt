package de.timonso.simpleEnchantments.enchantment.impl

import de.timonso.simpleEnchantments.enchantment.Rarity
import de.timonso.simpleEnchantments.enchantment.SimpleEnchantment
import de.timonso.simpleEnchantments.enchantment.levelOf
import io.papermc.paper.registry.keys.tags.ItemTypeTagKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.inventory.ItemStack
import kotlin.collections.listOf

object Emberforge: SimpleEnchantment, Listener {

    override val key = Key.key("simple-enchantments", "emberforge")
    override val name = "Emberforge"
    override val description = Component.text("Schmilzt abgebaute Erze direkt.")
    override val rarity = Rarity.EPIC
    override val maxLevel = 1
    override val supportedItems = ItemTypeTagKeys.PICKAXES
    override val activeSlots= listOf(EquipmentSlotGroup.ANY)

    @EventHandler
    fun onBlockBreak(event: BlockBreakEvent) {
        val player = event.player
        val itemInHand = player.inventory.itemInMainHand

        if (itemInHand.levelOf(this) > 0) {
            val block = event.block

            val smeltedItem = when (block.type) {
                Material.IRON_ORE,
                Material.DEEPSLATE_IRON_ORE,
                Material.RAW_IRON_BLOCK -> Material.IRON_INGOT

                Material.GOLD_ORE,
                Material.DEEPSLATE_GOLD_ORE,
                Material.RAW_GOLD_BLOCK -> Material.GOLD_INGOT

                Material.COPPER_ORE,
                Material.DEEPSLATE_COPPER_ORE,
                Material.RAW_COPPER_BLOCK -> Material.COPPER_INGOT

                else -> null
            }

            smeltedItem?.let {
                event.isDropItems = false

                block.world.dropItemNaturally(block.location, ItemStack(it))
            }
        }
    }
}