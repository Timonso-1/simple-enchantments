package de.timonso.simpleEnchantments.listener

import com.github.retrooper.packetevents.event.PacketListenerAbstract
import com.github.retrooper.packetevents.event.PacketListenerPriority
import com.github.retrooper.packetevents.event.PacketSendEvent
import com.github.retrooper.packetevents.protocol.packettype.PacketType
import com.github.retrooper.packetevents.protocol.player.Equipment
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEquipment
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerMerchantOffers
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetCursorItem
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetPlayerInventory
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetSlot
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowItems
import de.timonso.simpleEnchantments.enchantment.Enchantable
import de.timonso.simpleEnchantments.enchantment.Enchantments
import de.timonso.simpleEnchantments.enchantment.VanillaEnchantment
import de.timonso.simpleEnchantments.enchantment.allEnchantments
import de.timonso.simpleEnchantments.enchantment.loreLines
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.format.TextDecoration
import io.github.retrooper.packetevents.util.SpigotConversionUtil
import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.datacomponent.item.ItemLore
import io.papermc.paper.datacomponent.item.TooltipDisplay
import com.github.retrooper.packetevents.protocol.item.ItemStack as PeItemStack

object EnchantmentLoreListener : PacketListenerAbstract(PacketListenerPriority.NORMAL) {

    private val known: Map<Key, Enchantable> by lazy {
        (Enchantments.ALL + VanillaEnchantment.entries).associateBy { it.key }
    }

    override fun onPacketSend(event: PacketSendEvent) {
        when (event.packetType) {

            PacketType.Play.Server.SET_SLOT -> {
                val wrapper = WrapperPlayServerSetSlot(event)
                wrapper.item = decorate(wrapper.item) ?: return
                event.markForReEncode(true)
            }

            PacketType.Play.Server.SET_CURSOR_ITEM -> {
                val wrapper = WrapperPlayServerSetCursorItem(event)
                wrapper.stack = decorate(wrapper.stack) ?: return
                event.markForReEncode(true)
            }

            PacketType.Play.Server.SET_PLAYER_INVENTORY -> {
                val wrapper = WrapperPlayServerSetPlayerInventory(event)
                wrapper.stack = decorate(wrapper.stack) ?: return
                event.markForReEncode(true)
            }

            PacketType.Play.Server.WINDOW_ITEMS -> {
                val wrapper = WrapperPlayServerWindowItems(event)
                var changed = false

                val items = wrapper.items.map { item ->
                    decorate(item)?.also { changed = true } ?: item
                }

                wrapper.carriedItem.orElse(null)?.let { carried ->
                    decorate(carried)?.let {
                        wrapper.setCarriedItem(it)
                        changed = true
                    }
                }

                if (!changed) return
                wrapper.items = items
                event.markForReEncode(true)
            }

            PacketType.Play.Server.ENTITY_EQUIPMENT -> {
                val wrapper = WrapperPlayServerEntityEquipment(event)
                var changed = false
                val equipment = wrapper.equipment.map { slot ->
                    val decorated = decorate(slot.item) ?: return@map slot
                    changed = true
                    Equipment(slot.slot, decorated)
                }
                if (!changed) return
                wrapper.equipment = equipment
                event.markForReEncode(true)
            }

            PacketType.Play.Server.MERCHANT_OFFERS -> {
                val wrapper = WrapperPlayServerMerchantOffers(event)
                var changed = false
                wrapper.merchantOffers.forEach { offer ->
                    decorate(offer.outputItem)?.let { offer.outputItem = it; changed = true }
                    decorate(offer.firstInputItem)?.let { offer.firstInputItem = it; changed = true }
                    decorate(offer.secondInputItem)?.let { offer.secondInputItem = it; changed = true }
                }
                if (!changed) return
                event.markForReEncode(true)
            }

            else -> return
        }
    }

    private fun decorate(peItem: PeItemStack?): PeItemStack? {
        if (peItem == null || peItem.isEmpty) return null

        val bukkit = SpigotConversionUtil.toBukkitItemStack(peItem)
        val all = bukkit.allEnchantments()

        if (all.keys.none { known.containsKey(it.key()) }) return null

        val withDescription = all.size < 5
        val lines = all.flatMap { (ench, level) ->
            known[ench.key()]?.loreLines(level, withDescription)
                ?: listOf(ench.displayName(level).decoration(TextDecoration.ITALIC, false))
        }

        bukkit.setData(DataComponentTypes.LORE, ItemLore.lore(lines))
        bukkit.setData(
            DataComponentTypes.TOOLTIP_DISPLAY,
            TooltipDisplay.tooltipDisplay().addHiddenComponents(
                DataComponentTypes.ENCHANTMENTS,
                DataComponentTypes.STORED_ENCHANTMENTS,
            )
        )
        return SpigotConversionUtil.fromBukkitItemStack(bukkit)
    }
}