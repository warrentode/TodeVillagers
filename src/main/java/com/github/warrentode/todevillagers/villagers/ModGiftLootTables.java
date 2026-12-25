package com.github.warrentode.todevillagers.villagers;

import com.google.common.collect.Sets;
import net.minecraft.resources.Identifier;

import java.util.Collections;
import java.util.Set;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModGiftLootTables {
    private static final Set<Identifier> LOCATIONS = Sets.newHashSet();

    public static final Identifier RETIRED_TRADER_GIFT = register("gameplay/hero_of_the_village/retired_trader_gift");
    public static final Identifier GLASSBLOWER_GIFT = register("gameplay/hero_of_the_village/glassblower_gift");
    public static final Identifier DISC_JOCKEY_GIFT = register("gameplay/hero_of_the_village/disc_jockey_gift");
    public static final Identifier POTTER_GIFT = register("gameplay/hero_of_the_village/potter_gift");
    public static final Identifier BAKER_GIFT = register("gameplay/hero_of_the_village/baker_gift");

    private static final Set<Identifier> IMMUTABLE_LOCATIONS = Collections.unmodifiableSet(LOCATIONS);

    private static Identifier register(String path) {
        return register(Identifier.fromNamespaceAndPath(MODID, path));
    }

    private static Identifier register(Identifier path) {
        if (LOCATIONS.add(path)) {
            return path;
        }
        else {
            throw new IllegalArgumentException(path + " is already a registered built-in loot table");
        }
    }

    public static Set<Identifier> all() {
        return IMMUTABLE_LOCATIONS;
    }
}