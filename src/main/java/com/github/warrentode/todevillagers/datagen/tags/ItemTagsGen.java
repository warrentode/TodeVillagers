package com.github.warrentode.todevillagers.datagen.tags;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.item.ModItems;
import com.github.warrentode.todevillagers.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagEntry;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ItemTagsGen extends ItemTagsProvider {
    public ItemTagsGen(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MODID);
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider provider) {
        this.registerModTags();
    }

    private void registerModTags() {
        tag(ModTags.Items.COOKIES)
                .add(ItemIds.COOKIE);
        tag(ModTags.Items.CAKES)
                .add(BlockItemIds.CAKE.item());
        tag(ModTags.Items.PIES)
                .add(ItemIds.PUMPKIN_PIE);
        tag(Tags.Items.MUSIC_DISCS)
                .add(ModItems.CHAKRA_DREAM_MUSIC_DISC.key());
        tag(ModTags.Items.JAR_ITEMS)
                .add(ModItems.CERAMIC_CHIP.key())
                .add(ItemIds.HEART_OF_THE_SEA)
                .add(ItemIds.ENDER_PEARL)
                .add(ItemIds.ENDER_EYE)
                .add(ItemIds.DRAGON_BREATH)
                .add(ItemIds.LINGERING_POTION)
                .add(ItemIds.SPLASH_POTION)
                .add(ItemIds.POTION)
                .add(ItemIds.EXPERIENCE_BOTTLE)
                .add(ItemIds.HONEY_BOTTLE)
                .add(ItemIds.GLASS_BOTTLE)
                .add(ItemIds.BOWL)
                .add(ItemIds.SUGAR)
                .addTag(Tags.Items.STRINGS)
                .addTag(Tags.Items.DYES)
                .addTag(Tags.Items.SLIME_BALLS)
                .addTag(Tags.Items.SEEDS)
                .addTag(Tags.Items.RODS)
                .addTag(Tags.Items.RAW_MATERIALS)
                .addTag(Tags.Items.NETHER_STARS)
                .addTag(Tags.Items.MUSHROOMS)
                .addTag(Tags.Items.GUNPOWDERS)
                .addTag(Tags.Items.EGGS)
                .addTag(Tags.Items.BONES)
                .addTag(Tags.Items.GEMS)
                .addTag(Tags.Items.NUGGETS)
                .addTag(Tags.Items.DUSTS)
                .addTag(Tags.Items.DYES)
                .addTag(Tags.Items.MUSIC_DISCS)
                .add(TagEntry.optionalElement(Objects.requireNonNull(Identifier.tryParse("todecoins:tip_jar_items"))));
        tag(ModTags.Items.VASE_PLANTS)
                .add(BlockItemIds.FIREFLY_BUSH.item())
                .add(BlockItemIds.RED_SHRUB.item())
                .add(BlockItemIds.BAMBOO.item())
                .add(BlockItemIds.DEAD_BUSH.item())
                .add(BlockItemIds.SWEET_BERRY_CROP.item())
                .add(BlockItemIds.CRIMSON_FUNGUS.item())
                .add(BlockItemIds.WARPED_FUNGUS.item())
                .add(BlockItemIds.RED_MUSHROOM.item())
                .add(BlockItemIds.BROWN_MUSHROOM.item())
                .add(BlockItemIds.LARGE_FERN.item())
                .add(BlockItemIds.FERN.item())
                .addTag(ItemTags.SAPLINGS)
                .addTag(Tags.BlockItems.FLOWERS.item());
        tag(ModTags.Items.BUCKET_REMAINDERS)
                .addTag(Tags.Items.BUCKETS);
        tag(ModTags.Items.MATCHING_ITEM_REMAINDERS)
                .addTag(ModTags.Items.TOOLS_CHISELS)
                .addTag(ModTags.Items.TOOLS_KNIVES)
                .addTag(ModTags.Items.GLASSBLOWER_TOOLS);
        tag(ModTags.Items.TOOLS_KNIVES)
                .addTag(ModTags.Items.STONE_TIER_KNIVES);
        tag(ModTags.Items.STONE_TIER_KNIVES)
                .add(ModItems.KNIFE_CERAMIC.key());
        tag(ModTags.Items.TOOLS_CHISELS)
                .addTag(ModTags.Items.IRON_TIER_CHISELS);
        tag(ModTags.Items.IRON_TIER_CHISELS)
                .add(ModItems.CHISEL_IRON.key());
        tag(ModTags.Items.CERAMIC_REPAIRABLE)
                .add(ItemIds.BRICK);
        tag(ModTags.Items.BOTTLE_REMAINDERS)
                .add(ItemIds.EXPERIENCE_BOTTLE)
                .add(ItemIds.LINGERING_POTION)
                .add(ItemIds.SPLASH_POTION)
                .add(ItemIds.POTION);
        tag(ModTags.Items.BOWL_REMAINDERS)
                .addTag(ModTags.Items.SOUPS);
        tag(ModTags.Items.SOUPS)
                .add(ItemIds.SUSPICIOUS_STEW)
                .add(ItemIds.BEETROOT_SOUP)
                .add(ItemIds.MUSHROOM_STEW)
                .add(ItemIds.RABBIT_STEW);
        tag(ModTags.Items.GLASSBLOWER_TOOLS)
                .add(ModItems.MARVER.key())
                .add(ModItems.GLASSBLOWING_PIPE.key())
                .add(ModItems.GLASSBLOWER_SHEARS.key());

        tag(ModTags.Items.GLASS_BLOCKS)
                .addTag(Tags.BlockItems.GLASS_BLOCKS_COLORLESS.item())
                .addTag(Tags.BlockItems.GLASS_BLOCKS_TINTED.item())
                .addTag(ModTags.Items.STAINED_GLASS_BLOCKS)
                .add(ModItems.getKey(ModBlocks.REDSTONE_INFUSED_GLASS.asItem()))
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS.get().asItem()));
        tag(ModTags.Items.STAINED_GLASS_BLOCKS)
                .add(BlockItemIds.STAINED_GLASS.black().item())
                .add(BlockItemIds.STAINED_GLASS.blue().item())
                .add(BlockItemIds.STAINED_GLASS.brown().item())
                .add(BlockItemIds.STAINED_GLASS.cyan().item())
                .add(BlockItemIds.STAINED_GLASS.gray().item())
                .add(BlockItemIds.STAINED_GLASS.green().item())
                .add(BlockItemIds.STAINED_GLASS.lightBlue().item())
                .add(BlockItemIds.STAINED_GLASS.lightGray().item())
                .add(BlockItemIds.STAINED_GLASS.lime().item())
                .add(BlockItemIds.STAINED_GLASS.magenta().item())
                .add(BlockItemIds.STAINED_GLASS.orange().item())
                .add(BlockItemIds.STAINED_GLASS.pink().item())
                .add(BlockItemIds.STAINED_GLASS.purple().item())
                .add(BlockItemIds.STAINED_GLASS.red().item())
                .add(BlockItemIds.STAINED_GLASS.white().item())
                .add(BlockItemIds.STAINED_GLASS.yellow().item());
        tag(ModTags.Items.GLASS_PANES)
                .addTag(Tags.BlockItems.GLASS_PANES_COLORLESS.item())
                .addTag(ModTags.Items.GLASS_PANES_TINTED)
                .addTag(ModTags.Items.STAINED_GLASS_PANES)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_PANE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_PANE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_PANE.get().asItem()));
        tag(ModTags.Items.STAINED_GLASS_PANES)
                .add(BlockItemIds.STAINED_GLASS_PANE.black().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.blue().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.brown().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.cyan().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.gray().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.green().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.lightBlue().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.lightGray().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.lime().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.magenta().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.orange().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.pink().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.purple().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.red().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.white().item())
                .add(BlockItemIds.STAINED_GLASS_PANE.yellow().item());
        tag(ModTags.Items.GLASS_PANES_TINTED)
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_PANE.get().asItem()));

        tag(ModTags.Items.GLASS_BUTTONS)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_BUTTON.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_BUTTON.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_BUTTON.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_BUTTON.get().asItem()));
        tag(ModTags.Items.GLASS_DOORS)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_DOOR.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_DOOR.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_DOOR.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_DOOR.get().asItem()));
        tag(ModTags.Items.GLASS_FENCE_GATES)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_FENCE_GATE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_FENCE_GATE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_FENCE_GATE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_FENCE_GATE.get().asItem()));
        tag(ModTags.Items.GLASS_FENCES)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_FENCE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_FENCE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_FENCE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_FENCE.get().asItem()));
        tag(ModTags.Items.GLASS_PRESSURE_PLATES)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_PRESSURE_PLATE.get().asItem()));
        tag(ModTags.Items.GLASS_SLABS)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_SLAB.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_SLAB.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_SLAB.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_SLAB.get().asItem()));
        tag(ModTags.Items.GLASS_STAIRS)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_STAIRS.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_STAIRS.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_STAIRS.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_STAIRS.get().asItem()));
        tag(ModTags.Items.GLASS_TRAPDOORS)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_TRAPDOOR.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_TRAPDOOR.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_TRAPDOOR.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_TRAPDOOR.get().asItem()));
        tag(ModTags.Items.GLASS_WALLS)
                .add(ModItems.getKey(ModBlocks.REINFORCED_GLASS_WALL.get().asItem()))
                .add(ModItems.getKey(ModBlocks.GLOWING_GLASS_WALL.get().asItem()))
                .add(ModItems.getKey(ModBlocks.SHIFTING_GLASS_WALL.get().asItem()))
                .add(ModItems.getKey(ModBlocks.TINTED_GLASS_WALL.get().asItem()));
    }
}