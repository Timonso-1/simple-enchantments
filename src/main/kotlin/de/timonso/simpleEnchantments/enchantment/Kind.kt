package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.registry.keys.tags.EnchantmentTagKeys
import io.papermc.paper.registry.tag.TagKey
import org.bukkit.enchantments.Enchantment

enum class Kind(val tag: TagKey<Enchantment>) {
    NORMAL(EnchantmentTagKeys.NON_TREASURE),
    TREASURE(EnchantmentTagKeys.TREASURE),
}