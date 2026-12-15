package dev.testmaster7.hitcolor.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.testmaster7.hitcolor.HitOverlay;
import dev.testmaster7.hitcolor.Settings;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
abstract class LivingEntityRendererMixin {
    private static final String SUBMIT = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V";
    private static final String RENDERER = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;";

    @ModifyExpressionValue(method = SUBMIT, at = @At(value = "INVOKE", target = RENDERER +
            "getOverlayCoords(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)I"))
    private int legacyhitcolor$damageOverlay(int overlay, @Local(argsOnly = true) LivingEntityRenderState state) {
        if (state instanceof AvatarRenderState && state.hasRedOverlay
                && Settings.INSTANCE.enabled && Settings.INSTANCE.target != Settings.Target.ARMOR) {
            return HitOverlay.coordinates();
        }
        return overlay;
    }
}
