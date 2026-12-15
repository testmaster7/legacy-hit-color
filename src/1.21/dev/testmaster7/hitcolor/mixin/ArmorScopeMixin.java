package dev.testmaster7.hitcolor.mixin;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.testmaster7.hitcolor.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
@Mixin(net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer.class)
abstract class ArmorScopeMixin {
    @WrapMethod(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V")
    private void legacyhitcolor$armorScope(PoseStack stack, MultiBufferSource source, int light,
        net.minecraft.world.entity.LivingEntity state, float f0, float f1, float f2, float f3, float f4, float f5, Operation<Void> original) {
        boolean previous = HitOverlay.ARMOR.get();
        HitOverlay.ARMOR.set(state instanceof net.minecraft.world.entity.player.Player && (state.hurtTime>0 || state.deathTime>0) && Settings.INSTANCE.enabled && Settings.INSTANCE.target != Settings.Target.PLAYER);
        try {
            original.call(stack,source,light,state,f0,f1,f2,f3,f4,f5);
        } finally {
            HitOverlay.ARMOR.set(previous);
        }
    }
}
