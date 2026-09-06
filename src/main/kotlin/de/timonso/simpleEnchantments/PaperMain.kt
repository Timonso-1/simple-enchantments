package de.timonso.simpleEnchantments

import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.event.Listener
import de.timonso.simpleEnchantments.enchantment.Enchantments

class PaperMain : JavaPlugin() {

    override fun onEnable() {
        val listeners = Enchantments.ALL.filterIsInstance<Listener>()
        listeners.forEach { server.pluginManager.registerEvents(it, this) }
        logger.info("${Enchantments.ALL.size} Enchantments, ${listeners.size} Listeners registered.")
    }

    override fun onDisable() {
    }
}
