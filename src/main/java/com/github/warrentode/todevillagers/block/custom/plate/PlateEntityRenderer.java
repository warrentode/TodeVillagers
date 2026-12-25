package com.github.warrentode.todevillagers.block.custom.plate;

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
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class PlateEntityRenderer implements BlockEntityRenderer<@NotNull PlateBlockEntity, PlateEntityRenderer.@NotNull PlateRenderState> {
    private final ItemModelResolver itemModelResolver;

    public PlateEntityRenderer(@NotNull BlockEntityRendererProvider.Context context) {
        this.itemModelResolver = context.itemModelResolver();
    }

    @Override
    public @NotNull PlateRenderState createRenderState() {
        return new PlateRenderState();
    }

    /**
     * @noinspection NullableProblems
     */
    @Override
    public void extractRenderState(@NotNull PlateBlockEntity plateBlockEntity, @NotNull PlateRenderState renderState, float partialTicks, @NotNull Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        BlockEntityRenderState.extractBase(plateBlockEntity, renderState, breakProgress);

        renderState.itemRenderState.clear();
        renderState.direction = plateBlockEntity.getBlockState().getValue(PlateBlock.FACING);

        NonNullList<ItemStack> inventory = plateBlockEntity.getItems();
        Level level = plateBlockEntity.getLevel();
        int i = (int) plateBlockEntity.getBlockPos().asLong();

        for (ItemStack plateStack : inventory) {
            if (!plateStack.isEmpty() && level != null) {
                this.itemModelResolver.updateForTopItem(
                        renderState.itemRenderState,
                        plateStack,
                        ItemDisplayContext.FIXED,
                        level,
                        null,
                        i
                );
            }
        }
    }

    @Override
    public void submit(@NotNull PlateRenderState renderState, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, @NotNull CameraRenderState camera) {
        if (!renderState.itemRenderState.isEmpty()) {
            poseStack.pushPose();
            poseStack.translate(0.5D, 0.06F, 0.5D);
            float f = renderState.direction.getClockWise().getClockWise().toYRot();
            poseStack.rotateDegrees(Axis.YP, -f);
            poseStack.rotateDegrees(Axis.XP, 90.0F);
            poseStack.translate(0.0D, 0.0D, 0.0D);
            poseStack.scale(0.5F, 0.5F, 0.5F);

            renderState.itemRenderState.submit(
                    poseStack,
                    submitNodeCollector,
                    renderState.lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    0
            );

            poseStack.popPose();
        }
    }

    public static class PlateRenderState extends BlockEntityRenderState {
        public Direction direction = Direction.NORTH;
        public final ItemStackRenderState itemRenderState = new ItemStackRenderState();
    }
}