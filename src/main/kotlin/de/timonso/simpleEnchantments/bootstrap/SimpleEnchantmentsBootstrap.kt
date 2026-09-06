package de.timonso.simpleEnchantments.bootstrap

import io.papermc.paper.plugin.bootstrap.BootstrapContext
import io.papermc.paper.plugin.bootstrap.PluginBootstrap
import io.papermc.paper.registry.event.RegistryEvents
import io.papermc.paper.registry.keys.EnchantmentKeys
import de.timonso.simpleEnchantments.enchantment.Enchantments

class SimpleEnchantmentsBootstrap : PluginBootstrap {
    override fun bootstrap(context: BootstrapContext) {
        context.lifecycleManager.registerEventHandler(RegistryEvents.ENCHANTMENT.compose()) { event ->
            Enchantments.ALL.forEach { ench ->
                event.registry().register(EnchantmentKeys.create(ench.key)) { b ->
                    b.description(ench.displayName)
                        .supportedItems(event.getOrCreateTag(ench.supportedItems))
                        .maxLevel(ench.maxLevel)
                        .weight(ench.rarity.weight)
                        .anvilCost(ench.rarity.anvilCost)
                        .minimumCost(ench.rarity.minCost)
                        .maximumCost(ench.rarity.maxCost)
                        .activeSlots(ench.activeSlots)
                }
            }
        }
    }
}