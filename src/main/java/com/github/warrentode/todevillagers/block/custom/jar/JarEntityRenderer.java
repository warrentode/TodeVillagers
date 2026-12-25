package com.github.warrentode.todevillagers.block.custom.jar;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.util.ArrayList;
import java.util.List;

public class JarEntityRenderer implements BlockEntityRenderer<@NotNull JarBlockEntity, JarEntityRenderer.@NotNull JarRenderState> {
    private static final float ITEM_SIZE = 0.28F;
    private static final float JAR_BOTTOM = 0.10F;
    private static final double X_CENTER = 0.5D;
    private static final double Z_CENTER = 0.5D;
    /**
     * Paint Brush analogy: How wide your brush spreads each stroke.
     */
    private static final double SCATTER_RADIUS = 0.08D;
    /**
     * Paint Brush analogy: Tiny lifts in paint texture so layers don’t visually merge.
     */
    private static final double ITEM_Z_FIGHT_OFFSET = 0.01D;
    // Maximum random tilt applied to flat coins above the first layer
    private static final float MAX_TILT_X_DEGREES = 10F;
    private static final float MAX_TILT_Z_DEGREES = 10F;
    // Push toward the wall for vertical coins
    private static final double WALL_LEAN_OFFSET = 0.16D;

    private final ItemModelResolver itemModelResolver;

    public JarEntityRenderer(@NotNull BlockEntityRendererProvider.Context context) {
        this.itemModelResolver = context.itemModelResolver();
    }

    @Override
    public @NotNull JarRenderState createRenderState() {
        return new JarRenderState();
    }

    /**
     * @noinspection NullableProblems
     */
    @Override
    public void extractRenderState(@NotNull JarBlockEntity tipJarBlockEntity, @NotNull JarRenderState renderState, float partialTicks, @NotNull Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        BlockEntityRenderState.extractBase(tipJarBlockEntity, renderState, breakProgress);
        renderState.items.clear();

        Level level = tipJarBlockEntity.getLevel();
        if (level == null) return;

        RandomSource random = RandomSource.create(tipJarBlockEntity.getBlockPos().asLong());
        ItemStacksResourceHandler inventory = tipJarBlockEntity.getItems();

        int itemsPerLayer = 4; // ~2x2 per layer
        /** Paint Brush analogy: How tall each stroke is relative to the last. */
        double layerHeight = 0.03;

        // Get jar blockstate and facing
        BlockState state = tipJarBlockEntity.getBlockState();
        Direction facing = state.hasProperty(HorizontalDirectionalBlock.FACING)
                ? state.getValue(HorizontalDirectionalBlock.FACING)
                : Direction.NORTH;

        // Resolve the order of walls based on block facing
        List<Integer> wallOrder = getWallOrderForFacing(facing);

        int renderIndex = 0;

        // Collect all non-empty items to render dynamically
        for (int i = 0; i < inventory.size(); ++i) {
            ItemStack stack = ItemUtil.getStack(inventory, i);

            if (stack.isEmpty()) {
                continue;
            }

            int layer = renderIndex / itemsPerLayer;
            boolean applyTilt = renderIndex != 0;

            /** Paint Brush analogy: Light pressure variation for texture for your stroke. */
            double verticalJitter = (random.nextDouble() - 0.5) * 0.04; // ±0.02 blocks
            double offsetY = JAR_BOTTOM + layer * layerHeight + (renderIndex % itemsPerLayer) * ITEM_Z_FIGHT_OFFSET + verticalJitter;

            /** Paint Brush analogy: The first anchor stroke you place, followed by the rest. */
            // Default: center for first coin, random scatter for others
            double offsetX = (renderIndex == 0) ? X_CENTER : X_CENTER + (random.nextDouble() - 0.5) * SCATTER_RADIUS * 2;
            double offsetZ = (renderIndex == 0) ? Z_CENTER : Z_CENTER + (random.nextDouble() - 0.5) * SCATTER_RADIUS * 2;

            /** Paint Brush analogy: Direction of the stroke based on the layer. */
            // Determine if the current coin is vertical
            boolean isLeanLayer = layer % 2 == 1;

            float yRot = 0F;
            float tiltX = 0F;
            float tiltZ = 0F;

            if (isLeanLayer) {
                int coinIndexInLayer = renderIndex % itemsPerLayer; // always 0..3
                int wall = wallOrder.get(coinIndexInLayer % wallOrder.size());

                // tiny random variation to avoid z-fighting along the wall
                double wallJitter = (random.nextDouble() - 0.5) * ITEM_Z_FIGHT_OFFSET * 5;

                // Apply push toward wall with jitter
                switch (wall) {
                    case 0 -> offsetZ = Z_CENTER - WALL_LEAN_OFFSET + wallJitter; // north wall
                    case 1 -> offsetX = X_CENTER + WALL_LEAN_OFFSET + wallJitter; // east wall
                    case 2 -> offsetZ = Z_CENTER + WALL_LEAN_OFFSET + wallJitter; // south wall
                    case 3 -> offsetX = X_CENTER - WALL_LEAN_OFFSET + wallJitter; // west wall
                }

                // Vertical coins: stand them facing along the wall
                yRot = switch (wall) {
                    case 0 -> 0F;   // north wall
                    case 1 -> 90F;  // east wall
                    case 2 -> 0F;   // south wall
                    case 3 -> 90F;  // west wall
                    default -> 0F;
                };
            }

            if (!isLeanLayer) {
                // Random Y rotation for visual scatter for flat coins
                yRot = (float) (random.nextDouble() * 360.0);

                // Apply tilt only to coins not in bottom layer or in leanLayer
                if (renderIndex != 0) {
                    tiltX = (float) ((random.nextDouble() - 0.5) * MAX_TILT_X_DEGREES);
                    tiltZ = (float) ((random.nextDouble() - 0.5) * MAX_TILT_Z_DEGREES);
                }
            }

            ItemStackRenderState itemRenderState = new ItemStackRenderState();

            this.itemModelResolver.updateForTopItem(itemRenderState, stack, ItemDisplayContext.FIXED, level, null, random.nextInt());

            renderState.items.add(new RenderedJarItem(itemRenderState, offsetX, offsetY, offsetZ, yRot, isLeanLayer, tiltX, tiltZ, applyTilt));

            ++renderIndex;
        }

        renderState.itemLight = addLight(level, tipJarBlockEntity.getBlockPos());
    }

    @Override
    public void submit(@NotNull JarRenderState renderState, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, @NotNull CameraRenderState camera) {
        for (RenderedJarItem item : renderState.items) {
            poseStack.pushPose();

            // positioning of coins
            poseStack.translate(item.offsetX, item.offsetY, item.offsetZ);

            if (item.isLeanLayer) {
                // rotation of wall coins
                poseStack.rotateDegrees(Axis.YP, item.yRot);
                poseStack.rotateDegrees(Axis.XP, 0F);
                poseStack.rotateDegrees(Axis.ZP, 0F);
            }
            else {
                // Random Y rotation for visual scatter for flat coins
                poseStack.rotateDegrees(Axis.YP, item.yRot);

                // Lay flat X rotation for regular coins
                poseStack.rotateDegrees(Axis.XP, 90F);

                // Apply tilt only to coins not in bottom layer or in leanLayer
                if (item.applyTilt) {
                    poseStack.rotateDegrees(Axis.XP, item.tiltX);
                    poseStack.rotateDegrees(Axis.ZP, item.tiltZ);
                }
            }

            // Scale
            poseStack.scale(ITEM_SIZE, ITEM_SIZE, ITEM_SIZE);

            item.itemRenderState.submit(
                    poseStack,
                    submitNodeCollector,
                    renderState.itemLight,
                    OverlayTexture.NO_OVERLAY,
                    0
            );

            poseStack.popPose();
        }
    }

    private static int addLight(@NotNull Level level, BlockPos pos) {
        return LightCoordsUtil.getLightCoords(level, pos);
    }

    // Deterministic wall order based on jar facing
    private static @Unmodifiable List<Integer> getWallOrderForFacing(@NotNull Direction facing) {
        // 0=north,1=east,2=south,3=west
        return switch (facing) {
            case NORTH -> List.of(0, 1, 2, 3);
            case EAST -> List.of(1, 2, 3, 0);
            case SOUTH -> List.of(2, 3, 0, 1);
            case WEST -> List.of(3, 0, 1, 2);
            // still north
            default -> List.of(0, 1, 2, 3);
        };
    }

    public static class JarRenderState extends BlockEntityRenderState {
        public final List<RenderedJarItem> items = new ArrayList<>();
        public int itemLight;
    }

    /**
     * @noinspection ClassCanBeRecord
     */
    public static class RenderedJarItem {
        public final ItemStackRenderState itemRenderState;
        public final double offsetX;
        public final double offsetY;
        public final double offsetZ;
        public final float yRot;
        public final boolean isLeanLayer;
        public final float tiltX;
        public final float tiltZ;
        public final boolean applyTilt;

        public RenderedJarItem(ItemStackRenderState itemRenderState, double offsetX, double offsetY, double offsetZ, float yRot, boolean isLeanLayer, float tiltX, float tiltZ, boolean applyTilt) {
            this.itemRenderState = itemRenderState;
            this.offsetX = offsetX;
            this.offsetY = offsetY;
            this.offsetZ = offsetZ;
            this.yRot = yRot;
            this.isLeanLayer = isLeanLayer;
            this.tiltX = tiltX;
            this.tiltZ = tiltZ;
            this.applyTilt = applyTilt;
        }
    }
}