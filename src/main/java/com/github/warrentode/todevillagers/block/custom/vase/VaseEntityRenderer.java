package com.github.warrentode.todevillagers.block.custom.vase;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class VaseEntityRenderer implements BlockEntityRenderer<@NotNull VaseBlockEntity, VaseEntityRenderer.@NotNull VaseRenderState> {
    private final BlockModelResolver blockModelResolver;
    private final BlockDisplayContext blockDisplayContext = BlockDisplayContext.create();

    public VaseEntityRenderer(@NotNull BlockEntityRendererProvider.Context context) {
        this.blockModelResolver = context.blockModelResolver();
    }

    @Override
    public @NotNull VaseRenderState createRenderState() {
        return new VaseRenderState();
    }

    /**
     * @noinspection NullableProblems
     */
    @Override
    public void extractRenderState(@NotNull VaseBlockEntity vaseBlockEntity, @NotNull VaseRenderState renderState, float partialTicks, @NotNull Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        BlockEntityRenderState.extractBase(vaseBlockEntity, renderState, breakProgress);
        renderState.plants.clear();

        NonNullList<ItemStack> inventory = vaseBlockEntity.getItems();

        for (ItemStack itemStack : inventory) {
            if (!itemStack.isEmpty() && itemStack.getItem() instanceof BlockItem blockItem) {
                BlockState plantState = blockItem.getBlock().defaultBlockState();

                if (plantState.getBlock() instanceof DoublePlantBlock) {
                    BlockState lowerHalf = plantState.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER);
                    BlockState upperHalf = plantState.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER);

                    BlockModelRenderState lowerModel = new BlockModelRenderState();
                    BlockModelRenderState upperModel = new BlockModelRenderState();

                    this.blockModelResolver.update(lowerModel, lowerHalf, this.blockDisplayContext);
                    this.blockModelResolver.update(upperModel, upperHalf, this.blockDisplayContext);

                    renderState.plants.add(new PlantRenderState(lowerModel, upperModel));
                }
                else {
                    BlockModelRenderState plantModel = new BlockModelRenderState();

                    this.blockModelResolver.update(plantModel, plantState, this.blockDisplayContext);

                    renderState.plants.add(new PlantRenderState(plantModel, null));
                }
            }
        }
    }

    @Override
    public void submit(@NotNull VaseRenderState renderState, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, @NotNull CameraRenderState camera) {
        for (PlantRenderState plant : renderState.plants) {
            poseStack.pushPose();
            // Center on top of the vase
            poseStack.translate(0.25D, 0.4D, 0.25D);
            poseStack.scale(0.5F, 0.5F, 0.5F);

            plant.lowerHalf.submit(poseStack, submitNodeCollector, renderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);

            if (plant.upperHalf != null) {
                // Center on top of the lower half
                poseStack.translate(0.0D, 1.0D, 0.0D);
                plant.upperHalf.submit(poseStack, submitNodeCollector, renderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            }

            poseStack.popPose();
        }
    }

    public static class VaseRenderState extends BlockEntityRenderState {
        public final List<PlantRenderState> plants = new ArrayList<>();
    }

    /**
     * @noinspection ClassCanBeRecord
     */
    public static class PlantRenderState {
        public final BlockModelRenderState lowerHalf;
        @Nullable
        public final BlockModelRenderState upperHalf;

        public PlantRenderState(BlockModelRenderState lowerHalf, @Nullable BlockModelRenderState upperHalf) {
            this.lowerHalf = lowerHalf;
            this.upperHalf = upperHalf;
        }
    }
}