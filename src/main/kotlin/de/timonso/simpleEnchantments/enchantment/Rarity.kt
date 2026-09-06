package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.registry.data.EnchantmentRegistryEntry
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextColor

enum class Rarity(
    val weight: Int,
    val anvilCost: Int,
    val minCost: EnchantmentRegistryEntry.EnchantmentCost,
    val maxCost: EnchantmentRegistryEntry.EnchantmentCost,
    val defaultKind: Kind,
    private val ownSources: Set<Source>,
    val color: TextColor,
) {
    COMMON(
        10, 1,
        EnchantmentRegistryEntry.EnchantmentCost.of(5, 8),
        EnchantmentRegistryEntry.EnchantmentCost.of(55, 8),
        Kind.NORMAL, setOf(Source.TRADED_EQUIPMENT),
        NamedTextColor.GREEN,
    ),
    EPIC(
        5, 2,
        EnchantmentRegistryEntry.EnchantmentCost.of(8, 10),
        EnchantmentRegistryEntry.EnchantmentCost.of(58, 10),
        Kind.NORMAL, setOf(Source.MOB_EQUIPMENT),
        NamedTextColor.DARK_PURPLE,
    ),
    MYTHIC(
        2, 4,
        EnchantmentRegistryEntry.EnchantmentCost.of(12, 12),
        EnchantmentRegistryEntry.EnchantmentCost.of(62, 12),
        Kind.NORMAL, setOf(Source.ENCHANTING_TABLE),
        NamedTextColor.RED,
    ),
    LEGENDARY(
        1, 8,
        EnchantmentRegistryEntry.EnchantmentCost.of(16, 14),
        EnchantmentRegistryEntry.EnchantmentCost.of(66, 14),
        Kind.TREASURE, setOf(Source.LOOT, Source.VILLAGER),
        NamedTextColor.GOLD,
    );

    init {
        require(defaultKind != Kind.TREASURE || Source.ENCHANTING_TABLE !in ownSources) {
            "$name ist TREASURE und hat trotzdem ENCHANTING_TABLE"
        }
    }

    val defaultSources: Set<Source>
        get() = entries.drop(ordinal).flatMapTo(LinkedHashSet()) { it.ownSources }
}