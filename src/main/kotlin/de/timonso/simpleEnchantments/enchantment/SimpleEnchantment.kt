package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import io.papermc.paper.registry.TypedKey
import io.papermc.paper.registry.tag.TagKey
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ItemType

interface SimpleEnchantment : Enchantable {
    val supportedItems: TagKey<ItemType>
    val activeSlots: List<EquipmentSlotGroup>
    val kind: Kind get() = rarity.defaultKind
    val sources: Set<Source> get() = rarity.defaultSources
    val tags: List<TagKey<Enchantment>>
        get() = sources.map { it.tag } + kind.tag
    val exclusiveWith: List<TypedKey<Enchantment>> get() = emptyList()
}

val SimpleEnchantment.bukkit: Enchantment
    get() = RegistryAccess.registryAccess()
        .getRegistry(RegistryKey.ENCHANTMENT)
        .getOrThrow(key)

fun ItemStack.levelOf(ench: SimpleEnchantment): Int =
    getEnchantmentLevel(ench.bukkit)

private val ROMAN = arrayOf("I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X")

private fun romanLevel(level: Int): String =
    if (level in 1..ROMAN.size) ROMAN[level - 1] else level.toString()

fun Enchantable.loreLines(level: Int, withDescription: Boolean): List<Component> =
    buildList {
        val title = if (level != 1 || maxLevel != 1) {
            displayName.append(Component.text(" ${romanLevel(level)}"))
        } else {
            displayName
        }
        add(title.decoration(TextDecoration.ITALIC, false))
        if (withDescription) {
            description(level).forEach {
                add(it.decoration(TextDecoration.ITALIC, false))
            }
            add(Component.empty())
        }
        add(Component.text("simp-ench").color(NamedTextColor.BLUE))
    }

fun ItemStack.allEnchantments(): Map<Enchantment, Int> {
    val all = LinkedHashMap<Enchantment, Int>()
    getData(DataComponentTypes.ENCHANTMENTS)?.enchantments()?.let(all::putAll)
    getData(DataComponentTypes.STORED_ENCHANTMENTS)?.enchantments()?.let(all::putAll)
    return all
}
