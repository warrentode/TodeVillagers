package com.github.warrentode.todevillagers.villagers;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.datagen.villager.ModTradeSets;
import com.github.warrentode.todevillagers.sounds.ModSounds;
import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES = DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS = DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, MODID);

    public static final Holder<PoiType> DJ_POI = POI_TYPES.register("dj_poi",
            () -> new PoiType(ImmutableSet.copyOf(
                    Blocks.NOTE_BLOCK.getStateDefinition().getPossibleStates()),
                    1, 1));
    public static final Holder<PoiType> GLASSBLOWING_POI = POI_TYPES.register("glassblowing_poi",
            () -> new PoiType(ImmutableSet.copyOf(
                    ModBlocks.GLASS_KILN_BLOCK.get().getStateDefinition().getPossibleStates()),
                    1, 1));
    public static final Holder<PoiType> TRADER_POI = POI_TYPES.register("trader_poi",
            () -> new PoiType(ImmutableSet.copyOf(
                    ModBlocks.WHEEL_CART.get().getStateDefinition().getPossibleStates()),
                    1, 1));
    public static final Holder<PoiType> POTTER_POI = POI_TYPES.register("potter_poi",
            () -> new PoiType(ImmutableSet.copyOf(
                    ModBlocks.CERAMICS_TABLE.get().getStateDefinition().getPossibleStates()),
                    1, 1));
    public static final Holder<PoiType> BAKER_POI = POI_TYPES.register("baker_poi",
            () -> new PoiType(ImmutableSet.copyOf(
                    Blocks.FURNACE.getStateDefinition().getPossibleStates()),
                    1, 1));

    @Contract("_ -> new")
    private static @NotNull Component professionName(String name) {
        return Component.translatable("entity." + MODID + ".villager." + name);
    }

    public static final Holder<VillagerProfession> DISC_JOCKEY =
            VILLAGER_PROFESSIONS.register("disc_jockey",
                    () -> new VillagerProfession(professionName("disc_jockey"),
                            heldJobSite -> heldJobSite.value() == DJ_POI.value(),
                            acquirableJobSite -> acquirableJobSite.value() == DJ_POI.value(),
                            ImmutableSet.of(), ImmutableSet.of(Blocks.NOTE_BLOCK),
                            ModSounds.VILLAGER_WORK_DISC_JOCKEY.get(),
                            Int2ObjectMap.ofEntries(
                                    Int2ObjectMap.entry(1, ModTradeSets.DISC_JOCKEY_LEVEL_1),
                                    Int2ObjectMap.entry(2, ModTradeSets.DISC_JOCKEY_LEVEL_2),
                                    Int2ObjectMap.entry(3, ModTradeSets.DISC_JOCKEY_LEVEL_3),
                                    Int2ObjectMap.entry(4, ModTradeSets.DISC_JOCKEY_LEVEL_4),
                                    Int2ObjectMap.entry(5, ModTradeSets.DISC_JOCKEY_LEVEL_5)
                            )
                    ));
    public static final Holder<VillagerProfession> GLASSBLOWER =
            VILLAGER_PROFESSIONS.register("glassblower",
                    () -> new VillagerProfession(professionName("glassblower"),
                            heldJobSite -> heldJobSite.value() == GLASSBLOWING_POI.value(),
                            acquirableJobSite -> acquirableJobSite.value() == GLASSBLOWING_POI.value(),
                            ImmutableSet.of(), ImmutableSet.of(),
                            ModSounds.VILLAGER_WORK_GLASSBLOWER.get(),
                            Int2ObjectMap.ofEntries(
                                    Int2ObjectMap.entry(1, ModTradeSets.GLASSBLOWER_LEVEL_1),
                                    Int2ObjectMap.entry(2, ModTradeSets.GLASSBLOWER_LEVEL_2),
                                    Int2ObjectMap.entry(3, ModTradeSets.GLASSBLOWER_LEVEL_3),
                                    Int2ObjectMap.entry(4, ModTradeSets.GLASSBLOWER_LEVEL_4),
                                    Int2ObjectMap.entry(5, ModTradeSets.GLASSBLOWER_LEVEL_5)
                            )
                    ));
    public static final Holder<VillagerProfession> RETIRED_TRADER =
            VILLAGER_PROFESSIONS.register("retired_trader",
                    () -> new VillagerProfession(professionName("retired_trader"),
                            heldJobSite -> heldJobSite.value() == TRADER_POI.value(),
                            acquirableJobSite -> acquirableJobSite.value() == TRADER_POI.value(),
                            ImmutableSet.of(), ImmutableSet.of(),
                            ModSounds.VILLAGER_WORK_RETIRED_TRADER.get(),
                            Int2ObjectMap.ofEntries(
                                    Int2ObjectMap.entry(1, ModTradeSets.RETIRED_TRADER_LEVEL_1),
                                    Int2ObjectMap.entry(2, ModTradeSets.RETIRED_TRADER_LEVEL_2),
                                    Int2ObjectMap.entry(3, ModTradeSets.RETIRED_TRADER_LEVEL_3),
                                    Int2ObjectMap.entry(4, ModTradeSets.RETIRED_TRADER_LEVEL_4),
                                    Int2ObjectMap.entry(5, ModTradeSets.RETIRED_TRADER_LEVEL_5)
                            )
                    ));
    public static final Holder<VillagerProfession> POTTER =
            VILLAGER_PROFESSIONS.register("potter",
                    () -> new VillagerProfession(professionName("potter"),
                            heldJobSite -> heldJobSite.value() == POTTER_POI.value(),
                            acquirableJobSite -> acquirableJobSite.value() == POTTER_POI.value(),
                            ImmutableSet.of(), ImmutableSet.of(),
                            ModSounds.VILLAGER_WORK_POTTER.get(),
                            Int2ObjectMap.ofEntries(
                                    Int2ObjectMap.entry(1, ModTradeSets.POTTER_LEVEL_1),
                                    Int2ObjectMap.entry(2, ModTradeSets.POTTER_LEVEL_2),
                                    Int2ObjectMap.entry(3, ModTradeSets.POTTER_LEVEL_3),
                                    Int2ObjectMap.entry(4, ModTradeSets.POTTER_LEVEL_4),
                                    Int2ObjectMap.entry(5, ModTradeSets.POTTER_LEVEL_5)
                            )
                    ));
    public static final Holder<VillagerProfession> BAKER =
            VILLAGER_PROFESSIONS.register("baker",
                    () -> new VillagerProfession(professionName("baker"),
                            heldJobSite -> heldJobSite.value() == BAKER_POI.value(),
                            acquirableJobSite -> acquirableJobSite.value() == BAKER_POI.value(),
                            ImmutableSet.of(), ImmutableSet.of(),
                            ModSounds.VILLAGER_WORK_BAKER.get(),
                            Int2ObjectMap.ofEntries(
                                    Int2ObjectMap.entry(1, ModTradeSets.BAKER_LEVEL_1),
                                    Int2ObjectMap.entry(2, ModTradeSets.BAKER_LEVEL_2),
                                    Int2ObjectMap.entry(3, ModTradeSets.BAKER_LEVEL_3),
                                    Int2ObjectMap.entry(4, ModTradeSets.BAKER_LEVEL_4),
                                    Int2ObjectMap.entry(5, ModTradeSets.BAKER_LEVEL_5)
                            )
                    ));

    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);
    }
}