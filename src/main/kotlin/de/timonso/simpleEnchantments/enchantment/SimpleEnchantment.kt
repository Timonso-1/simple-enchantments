package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.registry.tag.TagKey
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import io.papermc.paper.registry.TypedKey
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ItemType

interface SimpleEnchantment {
    val key: Key
    val name: String
    val description: Component
    val rarity: Rarity
    val maxLevel: Int
    val supportedItems: TagKey<ItemType>
    val activeSlots: List<EquipmentSlotGroup>
    val kind: Kind get() = rarity.defaultKind
    val sources: Set<Source> get() = rarity.defaultSources
    val tags: List<TagKey<Enchantment>>
        get() = sources.map { it.tag } + kind.tag
    val exclusiveWith: List<TypedKey<Enchantment>> get() = emptyList()
    val displayName: Component
        get() = Component.text(name, rarity.color)
}

val SimpleEnchantment.bukkit: Enchantment
    get() = RegistryAccess.registryAccess()
        .getRegistry(RegistryKey.ENCHANTMENT)
        .getOrThrow(key)

fun ItemStack.levelOf(ench: SimpleEnchantment): Int =
    getEnchantmentLevel(ench.bukkit)

fun SimpleEnchantment.loreLines(level: Int, withDescription: Boolean): List<Component> =
    buildList {
        val title = if (maxLevel > 1) {
            displayName.append(Component.text(" $level"))
        } else {
            displayName
        }
        add(title.decoration(TextDecoration.ITALIC, false))
        if (withDescription) {
            add(
                description.color(NamedTextColor.DARK_GRAY)
                    .decoration(TextDecoration.ITALIC, false)
            )
        }
    }

fun ItemStack.allEnchantments(): Map<Enchantment, Int> {
    val all = LinkedHashMap<Enchantment, Int>()
    getData(DataComponentTypes.ENCHANTMENTS)?.enchantments()?.let(all::putAll)
    getData(DataComponentTypes.STORED_ENCHANTMENTS)?.enchantments()?.let(all::putAll)
    return all
}
