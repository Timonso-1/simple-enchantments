package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.registry.tag.TagKey
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ItemType

interface SimpleEnchantment {
    val key: Key
    val displayName: Component
    val description: Component
    val rarity: Rarity
    val maxLevel: Int
    val supportedItems: TagKey<ItemType>
    val activeSlots: List<EquipmentSlotGroup>
    val kind: Kind get() = rarity.defaultKind
    val sources: Set<Source> get() = rarity.defaultSources
    val tags: List<TagKey<Enchantment>>
        get() = sources.map { it.tag } + kind.tag
}

val SimpleEnchantment.bukkit: Enchantment
    get() = RegistryAccess.registryAccess()
        .getRegistry(RegistryKey.ENCHANTMENT)
        .getOrThrow(key)

fun ItemStack.levelOf(ench: SimpleEnchantment): Int =
    getEnchantmentLevel(ench.bukkit)



