package de.timonso.simpleEnchantments

import com.github.retrooper.packetevents.PacketEvents
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.event.Listener
import de.timonso.simpleEnchantments.enchantment.Enchantments
import de.timonso.simpleEnchantments.listener.EnchantmentLoreListener

class PaperMain : JavaPlugin() {

    override fun onEnable() {
        val listeners = Enchantments.ALL.filterIsInstance<Listener>()
        PacketEvents.getAPI().eventManager.registerListener(EnchantmentLoreListener)
        listeners.forEach { server.pluginManager.registerEvents(it, this) }
        logger.info("${Enchantments.ALL.size} Enchantments, ${listeners.size} Listeners registered.")
    }

    override fun onDisable() {
    }
}
