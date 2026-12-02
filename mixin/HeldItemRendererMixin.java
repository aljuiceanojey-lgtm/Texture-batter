package com.toolvision.mixin;

import com.toolvision.ToolVisionClient;
import com.toolvision.ToolVisionConfig;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    @Unique private boolean toolvision$pushed = false;

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
    private void toolvision$head(AbstractClientPlayerEntity player, float tickProgress, float pitch,
                                 Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                 MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                 CallbackInfo ci) {
        ToolVisionConfig c = ToolVisionConfig.get();
        toolvision$pushed = false;
        if (!c.enabled) return;

        // hide the bare hand
        if (c.hideHand && item.isEmpty()) {
            ci.cancel();
            return;
        }

        // flatten tools toward the screen -> looks 2D
        if (c.flatItems && ToolVisionClient.isTool(item)) {
            matrices.push();
            matrices.multiplyPositionMatrix(new Matrix4f().scale(1f, 1f, 0.01f));
            toolvision$pushed = true;
        }
    }

    @Inject(method = "renderFirstPersonItem", at = @At("RETURN"))
    private void toolvision$return(AbstractClientPlayerEntity player, float tickProgress, float pitch,
                                   Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                   MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                   CallbackInfo ci) {
        if (toolvision$pushed) {
            matrices.pop();
            toolvision$pushed = false;
        }
    }
}
