package de.timonso.simpleEnchantments.enchantment

import de.timonso.simpleEnchantments.enchantment.impl.Emberforge
import de.timonso.simpleEnchantments.enchantment.impl.Soulbound

object Enchantments{
    val ALL: List<SimpleEnchantment> = listOf(
        Soulbound,
        Emberforge,
    )
}