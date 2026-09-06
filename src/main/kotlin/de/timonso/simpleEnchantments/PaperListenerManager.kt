package de.timonso.simpleEnchantments

import de.timonso.simpleEnchantments.enchantment.impl.emberforge.listener.EmberForgeListener
import org.bukkit.plugin.java.JavaPlugin

class PaperListenerManager(private val plugin: JavaPlugin) {

    private val listeners = listOf(
        EmberForgeListener(),
    )
    fun registerAll() {
        listeners.forEach { plugin.server.pluginManager.registerEvents(it, plugin) }
    }
}
