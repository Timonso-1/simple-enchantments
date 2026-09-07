package de.timonso.simpleEnchantments.enchantment.impl.emberforge

import de.timonso.simpleEnchantments.enchantment.Rarity
import de.timonso.simpleEnchantments.enchantment.SimpleEnchantment
import io.papermc.paper.registry.keys.EnchantmentKeys
import io.papermc.paper.registry.keys.tags.ItemTypeTagKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.inventory.EquipmentSlotGroup

object EmberForgeImpl : SimpleEnchantment {

    override val key = Key.key("simple-enchantments", "emberforge")
    override val title = "Emberforge"
    override fun description(level: Int) = listOf(
        Component.text("Schmilzt abgebaute Erze direkt.", NamedTextColor.DARK_GRAY)
    )

    override val rarity = Rarity.EPIC
    override val maxLevel = 1
    override val supportedItems = ItemTypeTagKeys.PICKAXES
    override val activeSlots = listOf(EquipmentSlotGroup.ANY)
    override val exclusiveWith = listOf(EnchantmentKeys.SILK_TOUCH)
}
