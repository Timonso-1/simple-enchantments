package de.timonso.simpleEnchantments.enchantment.impl.soulbound

import de.timonso.simpleEnchantments.enchantment.Rarity
import de.timonso.simpleEnchantments.enchantment.SimpleEnchantment
import io.papermc.paper.registry.keys.EnchantmentKeys
import io.papermc.paper.registry.keys.tags.ItemTypeTagKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.inventory.EquipmentSlotGroup

object SoulboundImpl : SimpleEnchantment {

    override val key = Key.key("simple-enchantments", "soulbound")
    override val title = "Soulbound"
    override fun description(level: Int) = listOf(
        Component.text("Du behältst das Item beim Tod.", NamedTextColor.DARK_GRAY)
    )

    override val rarity = Rarity.LEGENDARY
    override val maxLevel = 1
    override val supportedItems = ItemTypeTagKeys.ENCHANTABLE_DURABILITY
    override val activeSlots = listOf(EquipmentSlotGroup.ANY)
    override val exclusiveWith = listOf(EnchantmentKeys.VANISHING_CURSE, EnchantmentKeys.BINDING_CURSE)
}
