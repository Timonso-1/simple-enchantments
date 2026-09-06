package de.timonso.simpleEnchantments.enchantment

import de.timonso.simpleEnchantments.enchantment.impl.emberforge.EmberForgeImpl
import de.timonso.simpleEnchantments.enchantment.impl.soulbound.SoulboundImpl

object Enchantments{
    val ALL: List<SimpleEnchantment> = listOf(
        SoulboundImpl,
        EmberForgeImpl
    )
}