package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.registry.keys.tags.EnchantmentTagKeys
import io.papermc.paper.registry.tag.TagKey
import org.bukkit.enchantments.Enchantment

enum class Source(val tag: TagKey<Enchantment>) {
    ENCHANTING_TABLE(EnchantmentTagKeys.IN_ENCHANTING_TABLE),

    LOOT(EnchantmentTagKeys.ON_RANDOM_LOOT),

    VILLAGER(EnchantmentTagKeys.TRADEABLE),

    VILLAGER_EXPENSIVE(EnchantmentTagKeys.DOUBLE_TRADE_PRICE),

    VILLAGER_PLAINS(EnchantmentTagKeys.TRADES_PLAINS_COMMON),
    VILLAGER_DESERT(EnchantmentTagKeys.TRADES_DESERT_COMMON),
    VILLAGER_JUNGLE(EnchantmentTagKeys.TRADES_JUNGLE_COMMON),
    VILLAGER_SAVANNA(EnchantmentTagKeys.TRADES_SAVANNA_COMMON),
    VILLAGER_SNOW(EnchantmentTagKeys.TRADES_SNOW_COMMON),
    VILLAGER_SWAMP(EnchantmentTagKeys.TRADES_SWAMP_COMMON),
    VILLAGER_TAIGA(EnchantmentTagKeys.TRADES_TAIGA_COMMON),

    MOB_EQUIPMENT(EnchantmentTagKeys.ON_MOB_SPAWN_EQUIPMENT),

    TRADED_EQUIPMENT(EnchantmentTagKeys.ON_TRADED_EQUIPMENT),
}