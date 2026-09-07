package de.timonso.simpleEnchantments.enchantment

import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import io.papermc.paper.registry.keys.EnchantmentKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor

enum class VanillaEnchantment(
    override val key: Key,
    override val title: String,
    override val rarity: Rarity,
    private val describe: (Int) -> List<Component>,
) : Enchantable {

    UNBREAKING(
        EnchantmentKeys.UNBREAKING.key(),
        "Unbreaking",
        Rarity.COMMON,
        { level -> listOf(value("Hält im Schnitt ", level + 1, "× so lange")) },
    ),

    EFFICIENCY(
        EnchantmentKeys.EFFICIENCY.key(),
        "Efficiency",
        Rarity.COMMON,
        { level -> listOf(value("Abbaugeschwindigkeit +", level * level + 1)) },
    ),

    FORTUNE(
        EnchantmentKeys.FORTUNE.key(),
        "Fortune",
        Rarity.EPIC,
        { level -> listOf(value("Chance auf bis zu ", level + 1, "× so viele Drops")) },
    ),

    SILK_TOUCH(
        EnchantmentKeys.SILK_TOUCH.key(),
        "Silk Touch",
        Rarity.EPIC,
        { listOf(plain("Blöcke droppen sich selbst statt ihrer Rohstoffe.")) },
    ),

    MENDING(
        EnchantmentKeys.MENDING.key(),
        "Mending",
        Rarity.LEGENDARY,
        { listOf(plain("Aufgesammelte Erfahrung repariert das Item.")) },
    ),

    SHARPNESS(
        EnchantmentKeys.SHARPNESS.key(),
        "Sharpness",
        Rarity.COMMON,
        { level -> listOf(value("Zusätzlicher Schaden: ", 1 + (level - 1) * 0.5)) },
    ),

    PROTECTION(
        EnchantmentKeys.PROTECTION.key(),
        "Protection",
        Rarity.COMMON,
        { level -> listOf(value("Reduziert die meisten Schadensarten um ", level * 4, " %")) },
    ),

    SMITE(
        EnchantmentKeys.SMITE.key(),
        "Smite",
        Rarity.COMMON,
        { level -> listOf(value("Zusätzlicher Schaden gegen Untote: ", 2.5 * level)) },
    ),

    BANE_OF_ARTHROPODS(
        EnchantmentKeys.BANE_OF_ARTHROPODS.key(),
        "Bane of Arthropods",
        Rarity.COMMON,
        { level -> listOf(value("Zusätzlicher Schaden gegen Gliederfüßer: ", 2.5 * level)) },
    ),

    IMPALING(
        EnchantmentKeys.IMPALING.key(),
        "Impaling",
        Rarity.COMMON,
        { level -> listOf(value("Zusätzlicher Schaden gegen Wasserwesen: ", 2.5 * level)) },
    ),

    THORNS(
        EnchantmentKeys.THORNS.key(),
        "Thorns",
        Rarity.EPIC,
        {
            listOf(
                plain("Chance, Angreifer zu verletzen — auf Kosten der Haltbarkeit.")
            )
        },
    ),

    FEATHER_FALLING(
        EnchantmentKeys.FEATHER_FALLING.key(),
        "Feather Falling",
        Rarity.COMMON,
        { level -> listOf(value("Reduziert Fallschaden um ", level * 12, " %")) },
    ),

    RESPIRATION(
        EnchantmentKeys.RESPIRATION.key(),
        "Respiration",
        Rarity.EPIC,
        { level -> listOf(value("Verlängert die Luft unter Wasser um ", level * 15, " Sekunden")) },
    ),

    PROJECTILE_PROTECTION(
        EnchantmentKeys.PROJECTILE_PROTECTION.key(),
        "Projectile Protection",
        Rarity.COMMON,
        { level -> listOf(value("Reduziert Projektilschaden um ", level * 8, " %")) },
    ),

    KNOCKBACK(
        EnchantmentKeys.KNOCKBACK.key(),
        "Knockback",
        Rarity.COMMON,
        { listOf(plain("Schlägt Gegner deutlich weiter zurück.")) },
    ),

    FIRE_ASPECT(
        EnchantmentKeys.FIRE_ASPECT.key(),
        "Fire Aspect",
        Rarity.EPIC,
        { level -> listOf(value("Setzt Gegner für ", level * 4, " Sekunden in Brand")) },
    ),

    LUCK_OF_THE_SEA(
        EnchantmentKeys.LUCK_OF_THE_SEA.key(),
        "Luck of the Sea",
        Rarity.EPIC,
        { listOf(plain("Erhöht die Chance auf Schätze beim Angeln.")) },
    ),

    CHANNELING(
        EnchantmentKeys.CHANNELING.key(),
        "Channeling",
        Rarity.LEGENDARY,
        { listOf(plain("Ruft bei Gewitter einen Blitz auf das getroffene Ziel.")) },
    ),

    SOUL_SPEED(
        EnchantmentKeys.SOUL_SPEED.key(),
        "Soul Speed",
        Rarity.EPIC,
        { level ->
            listOf(
                value(
                    "Tempo auf Seelensand und Seelenerde: +",
                    ((level * 0.105 + 0.3) * 100).toInt(),
                    " %",
                )
            )
        },
    ),

    LOYALTY(
        EnchantmentKeys.LOYALTY.key(),
        "Loyalty",
        Rarity.EPIC,
        { listOf(plain("Der Dreizack kehrt nach dem Wurf zurück.")) },
    ),

    QUICK_CHARGE(
        EnchantmentKeys.QUICK_CHARGE.key(),
        "Quick Charge",
        Rarity.COMMON,
        { listOf(plain("Verkürzt die Ladezeit der Armbrust.")) },
    ),

    AQUA_AFFINITY(
        EnchantmentKeys.AQUA_AFFINITY.key(),
        "Aqua Affinity",
        Rarity.COMMON,
        { listOf(plain("Kein Abbau-Malus mehr unter Wasser.")) },
    ),

    MULTISHOT(
        EnchantmentKeys.MULTISHOT.key(),
        "Multishot",
        Rarity.EPIC,
        { listOf(plain("Verschießt drei Pfeile auf einmal.")) },
    ),

    WIND_BURST(
        EnchantmentKeys.WIND_BURST.key(),
        "Wind Burst",
        Rarity.LEGENDARY,
        { listOf(plain("Der Schmetterangriff schleudert dich wieder nach oben.")) },
    ),

    BLAST_PROTECTION(
        EnchantmentKeys.BLAST_PROTECTION.key(),
        "Blast Protection",
        Rarity.COMMON,
        { level -> listOf(value("Reduziert Explosionsschaden um ", level * 8, " %")) },
    ),

    SWEEPING_EDGE(
        EnchantmentKeys.SWEEPING_EDGE.key(),
        "Sweeping Edge",
        Rarity.EPIC,
        { level ->
            listOf(
                value(
                    "Flächenangriff macht ",
                    level * 100 / (level + 1),
                    " % des Waffenschadens",
                )
            )
        },
    ),

    PIERCING(
        EnchantmentKeys.PIERCING.key(),
        "Piercing",
        Rarity.EPIC,
        { level -> listOf(value("Pfeile durchdringen ", level, " Gegner")) },
    ),

    FIRE_PROTECTION(
        EnchantmentKeys.FIRE_PROTECTION.key(),
        "Fire Protection",
        Rarity.EPIC,
        { level -> listOf(value("Reduziert Feuerschaden um ", level * 8, " %")) },
    ),

    SWIFT_SNEAK(
        EnchantmentKeys.SWIFT_SNEAK.key(),
        "Swift Sneak",
        Rarity.EPIC,
        { level -> listOf(value("Schleichen mit ", 30 + level * 15, " % der Laufgeschwindigkeit")) },
    ),

    LURE(
        EnchantmentKeys.LURE.key(),
        "Lure",
        Rarity.COMMON,
        { level -> listOf(value("Fische beißen ", level * 5, " Sekunden früher an")) },
    ),

    PUNCH(
        EnchantmentKeys.PUNCH.key(),
        "Punch",
        Rarity.EPIC,
        { listOf(plain("Pfeile schlagen Gegner weiter zurück.")) },
    ),

    FROST_WALKER(
        EnchantmentKeys.FROST_WALKER.key(),
        "Frost Walker",
        Rarity.EPIC,
        { level -> listOf(value("Gefriert Wasser im Umkreis von ", level + 2, " Blöcken")) },
    ),

    POWER(
        EnchantmentKeys.POWER.key(),
        "Power",
        Rarity.COMMON,
        { listOf(plain("Erhöht den Schaden von Pfeilen deutlich.")) },
    ),

    RIPTIDE(
        EnchantmentKeys.RIPTIDE.key(),
        "Riptide",
        Rarity.EPIC,
        { listOf(plain("Der Dreizack schleudert dich im Wasser oder Regen vorwärts.")) },
    ),

    LUNGE(
        EnchantmentKeys.LUNGE.key(),
        "Lunge",
        Rarity.EPIC,
        { level ->
            listOf(
                plain("Der Stoßangriff schleudert dich vorwärts."),
                value("Kosten: ", level, " Hunger pro Stoß"),
            )
        },
    ),

    BREACH(
        EnchantmentKeys.BREACH.key(),
        "Breach",
        Rarity.LEGENDARY,
        { listOf(plain("Ignoriert einen Teil der gegnerischen Rüstung.")) },
    ),

    DENSITY(
        EnchantmentKeys.DENSITY.key(),
        "Density",
        Rarity.LEGENDARY,
        { listOf(plain("Verstärkt den Schmetterangriff der Keule je Fallhöhe.")) },
    ),

    LOOTING(
        EnchantmentKeys.LOOTING.key(),
        "Looting",
        Rarity.EPIC,
        { level -> listOf(value("Bis zu ", level, " zusätzliche Drops von Mobs")) },
    ),

    BINDING_CURSE(
        EnchantmentKeys.BINDING_CURSE.key(),
        "Binding Curse",
        Rarity.LEGENDARY,
        { listOf(plain("Das Item lässt sich nicht mehr ablegen.")) },
    ),

    DEPTH_STRIDER(
        EnchantmentKeys.DEPTH_STRIDER.key(),
        "Depth Strider",
        Rarity.EPIC,
        { level ->
            listOf(
                if (level >= 3) plain("Im Wasser so schnell wie an Land.")
                else value("Nimmt ", level * 100 / 3, " % der Wasserbremsung weg")
            )
        },
    ),

    VANISHING_CURSE(
        EnchantmentKeys.VANISHING_CURSE.key(),
        "Vanishing Curse",
        Rarity.LEGENDARY,
        { listOf(plain("Das Item verschwindet beim Tod.")) },
    ),

    INFINITY(
        EnchantmentKeys.INFINITY.key(),
        "Infinity",
        Rarity.LEGENDARY,
        { listOf(plain("Pfeile werden nicht verbraucht.")) },
    ),

    FLAME(
        EnchantmentKeys.FLAME.key(),
        "Flame",
        Rarity.EPIC,
        { listOf(plain("Pfeile setzen Gegner in Brand.")) },
    ),
    ;

    override val maxLevel: Int
        get() = RegistryAccess.registryAccess()
            .getRegistry(RegistryKey.ENCHANTMENT)
            .getOrThrow(key)
            .maxLevel

    override fun description(level: Int): List<Component> = describe(level)

    companion object {
        private fun plain(text: String): Component =
            Component.text(text, NamedTextColor.DARK_GRAY)

        private fun value(text: String, amount: Any, suffix: String = ""): Component =
            Component.text(text, NamedTextColor.DARK_GRAY)
                .append(Component.text("$amount$suffix", NamedTextColor.GRAY))
    }
}