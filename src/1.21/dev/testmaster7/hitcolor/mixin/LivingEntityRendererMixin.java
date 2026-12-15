package dev.testmaster7.hitcolor.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.testmaster7.hitcolor.HitOverlay;
import dev.testmaster7.hitcolor.Settings;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
abstract class LivingEntityRendererMixin {
    private static final String SUBMIT = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
    private static final String RENDERER = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;";

    @ModifyExpressionValue(method = SUBMIT, at = @At(value = "INVOKE", target = RENDERER +
            "getOverlayCoords(Lnet/minecraft/world/entity/LivingEntity;F)I"))
    private int legacyhitcolor$damageOverlay(int overlay, @Local(argsOnly = true) LivingEntity state) {
        if (state instanceof net.minecraft.world.entity.player.Player && (state.hurtTime>0 || state.deathTime>0)
                && Settings.INSTANCE.enabled && Settings.INSTANCE.target != Settings.Target.ARMOR) {
            return HitOverlay.coordinates();
        }
        return overlay;
    }
}
