package de.timonso.simpleEnchantments.enchantment

import de.timonso.simpleEnchantments.enchantment.impl.Soulbound
import de.timonso.simpleEnchantments.enchantment.impl.emberforge.EmberForgeImpl

object Enchantments{
    val ALL: List<SimpleEnchantment> = listOf(
        Soulbound,
        EmberForgeImpl
    )
}