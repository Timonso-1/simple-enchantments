package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.registry.data.EnchantmentRegistryEntry

enum class Rarity(
    val weight: Int,
    val anvilCost: Int,
    val minCost: EnchantmentRegistryEntry.EnchantmentCost,
    val maxCost: EnchantmentRegistryEntry.EnchantmentCost,
    val defaultKind: Kind,
    val defaultSources: Set<Source>,
) {
    COMMON(
        10, 1,
        EnchantmentRegistryEntry.EnchantmentCost.of(5, 8),
        EnchantmentRegistryEntry.EnchantmentCost.of(55, 8),
        Kind.NORMAL, setOf(Source.ENCHANTING_TABLE),
    ),
    UNCOMMON(
        5, 2,
        EnchantmentRegistryEntry.EnchantmentCost.of(8, 10),
        EnchantmentRegistryEntry.EnchantmentCost.of(58, 10),
        Kind.NORMAL, setOf(Source.ENCHANTING_TABLE),
    ),
    RARE(
        2, 4,
        EnchantmentRegistryEntry.EnchantmentCost.of(12, 12),
        EnchantmentRegistryEntry.EnchantmentCost.of(62, 12),
        Kind.NORMAL, setOf(Source.ENCHANTING_TABLE, Source.LOOT),
    ),
    VERY_RARE(
        1, 8,
        EnchantmentRegistryEntry.EnchantmentCost.of(16, 14),
        EnchantmentRegistryEntry.EnchantmentCost.of(66, 14),
        Kind.TREASURE, setOf(Source.LOOT, Source.VILLAGER),
    ),
}