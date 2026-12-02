package com.toolvision.mixin;

import com.toolvision.ToolVisionClient;
import com.toolvision.ToolVisionConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "getHandSwingDuration", at = @At("RETURN"), cancellable = true)
    private void toolvision$slowSwing(CallbackInfoReturnable<Integer> cir) {
        ToolVisionConfig c = ToolVisionConfig.get();
        if (!c.enabled || !c.slowSwing) return;

        LivingEntity self = (LivingEntity) (Object) this;
        if (self != MinecraftClient.getInstance().player) return; // only my own swing

        if (ToolVisionClient.isTool(self.getMainHandStack())) {
            cir.setReturnValue(cir.getReturnValue() * c.slowFactor);
        }
    }
}
