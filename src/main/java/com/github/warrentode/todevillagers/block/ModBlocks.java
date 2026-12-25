package com.github.warrentode.todevillagers.block;

import com.github.warrentode.todevillagers.block.custom.*;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.CeramicTableBlock;
import com.github.warrentode.todevillagers.block.custom.glasskiln.GlassKilnBlock;
import com.github.warrentode.todevillagers.block.custom.jar.JarBlock;
import com.github.warrentode.todevillagers.block.custom.plate.PlateBlock;
import com.github.warrentode.todevillagers.block.custom.vase.VaseBlock;
import com.github.warrentode.todevillagers.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;
import java.util.function.Supplier;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);

    public static final DeferredBlock<@NotNull Block> CERAMICS_TABLE = registerBlock("ceramics_table",
            CeramicTableBlock::new,
            () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion().strength(2.0F).sound(SoundType.WOOD));

    public static final DeferredBlock<@NotNull Block> GLASS_KILN_BLOCK = registerBlock("glass_kiln",
            GlassKilnBlock::new,
            () -> Block.Properties.ofFullCopy(Blocks.STONE).noOcclusion().sound(SoundType.DEEPSLATE_BRICKS).strength(6f)
                    .requiresCorrectToolForDrops().lightLevel(state -> state.getValue(GlassKilnBlock.LIT) ? 15 : 0));

    public static final DeferredBlock<@NotNull Block> WHEEL_CART = registerBlock("wheel_cart",
            WheelCartBlock::new,
            () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion().strength(2.0F).sound(SoundType.WOOD));

    public static final DeferredBlock<@NotNull Block> REDSTONE_INFUSED_GLASS = registerBlock("redstone_infused_glass",
            RedstoneInfusedGlassBlock::new,
            () -> Block.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK).sound(SoundType.GLASS).strength(0.3f)
                    .lightLevel(state -> state.getValue(RedstoneInfusedGlassBlock.LIT) ? 9 : 0).noOcclusion());

    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS = registerBlock("reinforced_glass",
            ReinforcedGlassBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_PANE = registerBlock("reinforced_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_STAIRS = registerBlock("reinforced_glass_stairs",
            properties -> new StairBlock(ModBlocks.REINFORCED_GLASS.get().defaultBlockState(), properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_SLAB = registerBlock("reinforced_glass_slab",
            SlabBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_WALL = registerBlock("reinforced_glass_wall",
            WallBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_FENCE = registerBlock("reinforced_glass_fence",
            FenceBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_FENCE_GATE = registerBlock("reinforced_glass_fence_gate",
            properties -> new FenceGateBlock(WoodType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_BUTTON = registerBlock("reinforced_glass_button",
            properties -> new ButtonBlock(BlockSetType.BAMBOO, 30, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_PRESSURE_PLATE = registerBlock("reinforced_glass_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_DOOR = registerBlock("reinforced_glass_door",
            properties -> new DoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());
    public static final DeferredBlock<@NotNull Block> REINFORCED_GLASS_TRAPDOOR = registerBlock("reinforced_glass_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());

    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS = registerBlock("glowing_glass",
            GlowingGlassBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_PANE = registerBlock("glowing_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_STAIRS = registerBlock("glowing_glass_stairs",
            properties -> new StairBlock(ModBlocks.GLOWING_GLASS.get().defaultBlockState(), properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_SLAB = registerBlock("glowing_glass_slab",
            SlabBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_WALL = registerBlock("glowing_glass_wall",
            WallBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_FENCE = registerBlock("glowing_glass_fence",
            FenceBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_FENCE_GATE = registerBlock("glowing_glass_fence_gate",
            properties -> new FenceGateBlock(WoodType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_BUTTON = registerBlock("glowing_glass_button",
            properties -> new ButtonBlock(BlockSetType.BAMBOO, 30, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_PRESSURE_PLATE = registerBlock("glowing_glass_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_DOOR = registerBlock("glowing_glass_door",
            properties -> new DoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> GLOWING_GLASS_TRAPDOOR = registerBlock("glowing_glass_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));

    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS = registerBlock("shifting_glass",
            ShiftingGlassBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_PANE = registerBlock("shifting_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_STAIRS = registerBlock("shifting_glass_stairs",
            properties -> new StairBlock(ModBlocks.SHIFTING_GLASS.get().defaultBlockState(), properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_SLAB = registerBlock("shifting_glass_slab",
            SlabBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_WALL = registerBlock("shifting_glass_wall",
            WallBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_FENCE = registerBlock("shifting_glass_fence",
            FenceBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_FENCE_GATE = registerBlock("shifting_glass_fence_gate",
            properties -> new FenceGateBlock(WoodType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_BUTTON = registerBlock("shifting_glass_button",
            properties -> new ButtonBlock(BlockSetType.BAMBOO, 30, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_PRESSURE_PLATE = registerBlock("shifting_glass_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_DOOR = registerBlock("shifting_glass_door",
            properties -> new DoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> SHIFTING_GLASS_TRAPDOOR = registerBlock("shifting_glass_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));

    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_PANE = registerBlock("tinted_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TINTED_GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_STAIRS = registerBlock("tinted_glass_stairs",
            properties -> new StairBlock(Blocks.TINTED_GLASS.defaultBlockState(), properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TINTED_GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_SLAB = registerBlock("tinted_glass_slab",
            SlabBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TINTED_GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_WALL = registerBlock("tinted_glass_wall",
            WallBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TINTED_GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_FENCE = registerBlock("tinted_glass_fence",
            FenceBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TINTED_GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_FENCE_GATE = registerBlock("tinted_glass_fence_gate",
            properties -> new FenceGateBlock(WoodType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_BUTTON = registerBlock("tinted_glass_button",
            properties -> new ButtonBlock(BlockSetType.BAMBOO, 30, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_PRESSURE_PLATE = registerBlock("tinted_glass_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion().lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_DOOR = registerBlock("tinted_glass_door",
            properties -> new DoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());
    public static final DeferredBlock<@NotNull Block> TINTED_GLASS_TRAPDOOR = registerBlock("tinted_glass_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.BAMBOO, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.3f).noOcclusion());

    // terracotta plates
    public static final DeferredBlock<@NotNull Block> PLATE_TERRACOTTA = registerBlock("plate_terracotta",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_WHITE = registerBlock("plate_white",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_ORANGE = registerBlock("plate_orange",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_MAGENTA = registerBlock("plate_magenta",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_LIGHT_BLUE = registerBlock("plate_light_blue",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_YELLOW = registerBlock("plate_yellow",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_LIME = registerBlock("plate_lime",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_PINK = registerBlock("plate_pink",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GRAY = registerBlock("plate_gray",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_LIGHT_GRAY = registerBlock("plate_light_gray",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_CYAN = registerBlock("plate_cyan",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_PURPLE = registerBlock("plate_purple",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_BLUE = registerBlock("plate_blue",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_BROWN = registerBlock("plate_brown",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GREEN = registerBlock("plate_green",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_RED = registerBlock("plate_red",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_BLACK = registerBlock("plate_black",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));

    // glazed terracotta plates
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_WHITE = registerBlock("plate_glazed_white",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_ORANGE = registerBlock("plate_glazed_orange",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_MAGENTA = registerBlock("plate_glazed_magenta",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_LIGHT_BLUE = registerBlock("plate_glazed_light_blue",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_YELLOW = registerBlock("plate_glazed_yellow",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_LIME = registerBlock("plate_glazed_lime",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_PINK = registerBlock("plate_glazed_pink",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_GRAY = registerBlock("plate_glazed_gray",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_LIGHT_GRAY = registerBlock("plate_glazed_light_gray",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_CYAN = registerBlock("plate_glazed_cyan",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_PURPLE = registerBlock("plate_glazed_purple",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_BLUE = registerBlock("plate_glazed_blue",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_BROWN = registerBlock("plate_glazed_brown",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_GREEN = registerBlock("plate_glazed_green",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_RED = registerBlock("plate_glazed_red",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> PLATE_GLAZED_BLACK = registerBlock("plate_glazed_black",
            PlateBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));

    // vases
    public static final DeferredBlock<@NotNull Block> VASE_RAW = registerBlock("vase_raw",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY).sound(SoundType.GRAVEL).strength(1));

    // terracotta vases
    public static final DeferredBlock<@NotNull Block> VASE_TERRACOTTA = registerBlock("vase_terracotta",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_WHITE = registerBlock("vase_white",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_ORANGE = registerBlock("vase_orange",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_MAGENTA = registerBlock("vase_magenta",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_LIGHT_BLUE = registerBlock("vase_light_blue",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_YELLOW = registerBlock("vase_yellow",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_LIME = registerBlock("vase_lime",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_PINK = registerBlock("vase_pink",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GRAY = registerBlock("vase_gray",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_LIGHT_GRAY = registerBlock("vase_light_gray",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_CYAN = registerBlock("vase_cyan",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_PURPLE = registerBlock("vase_purple",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_BLUE = registerBlock("vase_blue",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_BROWN = registerBlock("vase_brown",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GREEN = registerBlock("vase_green",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_RED = registerBlock("vase_red",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_BLACK = registerBlock("vase_black",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));

    // glazed terracotta vases
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_WHITE = registerBlock("vase_glazed_white",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_ORANGE = registerBlock("vase_glazed_orange",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_MAGENTA = registerBlock("vase_glazed_magenta",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_LIGHT_BLUE = registerBlock("vase_glazed_light_blue",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_YELLOW = registerBlock("vase_glazed_yellow",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_LIME = registerBlock("vase_glazed_lime",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_PINK = registerBlock("vase_glazed_pink",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_GRAY = registerBlock("vase_glazed_gray",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_LIGHT_GRAY = registerBlock("vase_glazed_light_gray",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_CYAN = registerBlock("vase_glazed_cyan",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_PURPLE = registerBlock("vase_glazed_purple",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_BLUE = registerBlock("vase_glazed_blue",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_BROWN = registerBlock("vase_glazed_brown",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_GREEN = registerBlock("vase_glazed_green",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_RED = registerBlock("vase_glazed_red",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> VASE_GLAZED_BLACK = registerBlock("vase_glazed_black",
            VaseBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));

    // jars
    public static final DeferredBlock<@NotNull Block> JAR_RAW = registerBlock("jar_raw",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY).sound(SoundType.GRAVEL).strength(1));

    // terracotta jars
    public static final DeferredBlock<@NotNull Block> JAR_TERRACOTTA = registerBlock("jar_terracotta",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_WHITE = registerBlock("jar_white",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_ORANGE = registerBlock("jar_orange",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_MAGENTA = registerBlock("jar_magenta",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_LIGHT_BLUE = registerBlock("jar_light_blue",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_YELLOW = registerBlock("jar_yellow",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_LIME = registerBlock("jar_lime",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_PINK = registerBlock("jar_pink",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GRAY = registerBlock("jar_gray",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_LIGHT_GRAY = registerBlock("jar_light_gray",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_CYAN = registerBlock("jar_cyan",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_PURPLE = registerBlock("jar_purple",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_BLUE = registerBlock("jar_blue",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_BROWN = registerBlock("jar_brown",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GREEN = registerBlock("jar_green",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_RED = registerBlock("jar_red",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_BLACK = registerBlock("jar_black",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));

    // glazed terracotta jars
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_WHITE = registerBlock("jar_glazed_white",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_ORANGE = registerBlock("jar_glazed_orange",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_MAGENTA = registerBlock("jar_glazed_magenta",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_LIGHT_BLUE = registerBlock("jar_glazed_light_blue",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_YELLOW = registerBlock("jar_glazed_yellow",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_LIME = registerBlock("jar_glazed_lime",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_PINK = registerBlock("jar_glazed_pink",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_GRAY = registerBlock("jar_glazed_gray",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_LIGHT_GRAY = registerBlock("jar_glazed_light_gray",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_CYAN = registerBlock("jar_glazed_cyan",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_PURPLE = registerBlock("jar_glazed_purple",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_BLUE = registerBlock("jar_glazed_blue",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_BROWN = registerBlock("jar_glazed_brown",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_GREEN = registerBlock("jar_glazed_green",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_RED = registerBlock("jar_glazed_red",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLAZED_BLACK = registerBlock("jar_glazed_black",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.BONE_BLOCK).strength(1));

    // glass jars
    public static final DeferredBlock<@NotNull Block> JAR_GLASS = registerBlock("jar_glass",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));

    // stained glass jars
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_WHITE = registerBlock("jar_glass_white",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_ORANGE = registerBlock("jar_glass_orange",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_MAGENTA = registerBlock("jar_glass_magenta",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_LIGHT_BLUE = registerBlock("jar_glass_light_blue",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_YELLOW = registerBlock("jar_glass_yellow",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_LIME = registerBlock("jar_glass_lime",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_PINK = registerBlock("jar_glass_pink",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_GRAY = registerBlock("jar_glass_gray",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_LIGHT_GRAY = registerBlock("jar_glass_light_gray",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_CYAN = registerBlock("jar_glass_cyan",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_PURPLE = registerBlock("jar_glass_purple",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_BLUE = registerBlock("jar_glass_blue",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_BROWN = registerBlock("jar_glass_brown",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_GREEN = registerBlock("jar_glass_green",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_RED = registerBlock("jar_glass_red",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_BLACK = registerBlock("jar_glass_black",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_TINTED = registerBlock("jar_glass_tinted",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));

    // modded glass jars
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_REINFORCED = registerBlock("jar_glass_reinforced",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().sound(SoundType.GLASS).strength(1));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_REDSTONE_INFUSED = registerBlock("jar_glass_redstone_infused",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK).noOcclusion()
                    .sound(SoundType.GLASS).strength(1).lightLevel(blockState -> 9));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_GLOWING = registerBlock("jar_glass_glowing",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion()
                    .sound(SoundType.GLASS).strength(1).lightLevel(blockState -> 15));
    public static final DeferredBlock<@NotNull Block> JAR_GLASS_SHIFTING = registerBlock("jar_glass_shifting",
            JarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion()
                    .sound(SoundType.GLASS).strength(1).lightLevel(blockState -> 15));

    private static <T extends Block> @NotNull DeferredBlock<T> registerBlock(String name,
                                                                             Function<BlockBehaviour.Properties, T> function,
                                                                             Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function, properties);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}