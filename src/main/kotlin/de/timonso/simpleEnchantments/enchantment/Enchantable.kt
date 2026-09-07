package de.timonso.simpleEnchantments.enchantment

import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component

interface Enchantable {
    val key: Key
    val title: String
    val rarity: Rarity
    val maxLevel: Int

    fun description(level: Int): List<Component>

    val displayName: Component
        get() = Component.text(title, rarity.color)
}