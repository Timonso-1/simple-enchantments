package de.timonso.simpleEnchantments.enchantment.impl

import de.timonso.simpleEnchantments.enchantment.Rarity
import de.timonso.simpleEnchantments.enchantment.SimpleEnchantment
import de.timonso.simpleEnchantments.enchantment.levelOf
import io.papermc.paper.registry.keys.EnchantmentKeys
import io.papermc.paper.registry.keys.tags.ItemTypeTagKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.inventory.EquipmentSlotGroup

object Soulbound : SimpleEnchantment, Listener {

    override val key = Key.key("simple-enchantments", "soulbound")
    override val name = "Soulbound"
    override val description = Component.text("Du behältst das Item beim Tod.")
    override val rarity = Rarity.LEGENDARY
    override val maxLevel = 1
    override val supportedItems = ItemTypeTagKeys.ENCHANTABLE_DURABILITY
    override val activeSlots = listOf(EquipmentSlotGroup.ANY)
    override val exclusiveWith = listOf(EnchantmentKeys.VANISHING_CURSE, EnchantmentKeys.BINDING_CURSE)

    @EventHandler
    fun onDeath(event: PlayerDeathEvent) {
        val iter = event.drops.iterator()
        while (iter.hasNext()) {
            val stack = iter.next()
            if (stack.levelOf(this) > 0) {
                event.itemsToKeep += stack
                iter.remove()
            }
        }
    }
}