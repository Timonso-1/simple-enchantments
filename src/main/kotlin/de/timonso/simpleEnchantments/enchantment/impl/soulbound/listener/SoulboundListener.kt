package de.timonso.simpleEnchantments.enchantment.impl.soulbound.listener

import de.timonso.simpleEnchantments.enchantment.impl.soulbound.SoulboundImpl
import de.timonso.simpleEnchantments.enchantment.levelOf
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.PlayerDeathEvent

class SoulboundListener : Listener {

    @EventHandler
    fun onDeath(event: PlayerDeathEvent) {
        val iter = event.drops.iterator()
        while (iter.hasNext()) {
            val stack = iter.next()
            if (stack.levelOf(SoulboundImpl) > 0) {
                event.itemsToKeep += stack
                iter.remove()
            }
        }
    }
}
