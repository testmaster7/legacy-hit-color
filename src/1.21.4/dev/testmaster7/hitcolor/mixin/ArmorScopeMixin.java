package dev.testmaster7.hitcolor.mixin;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.testmaster7.hitcolor.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
@Mixin(net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer.class)
abstract class ArmorScopeMixin {
    @WrapMethod(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V")
    private void legacyhitcolor$armorScope(PoseStack stack, MultiBufferSource source, int light,
        net.minecraft.client.renderer.entity.state.HumanoidRenderState state, float f0, float f1, Operation<Void> original) {
        boolean previous = HitOverlay.ARMOR.get();
        HitOverlay.ARMOR.set(state instanceof net.minecraft.client.renderer.entity.state.PlayerRenderState && state.hasRedOverlay && Settings.INSTANCE.enabled && Settings.INSTANCE.target != Settings.Target.PLAYER);
        try {
            original.call(stack,source,light,state,f0,f1);
        } finally {
            HitOverlay.ARMOR.set(previous);
        }
    }
}
