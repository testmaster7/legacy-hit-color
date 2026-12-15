package dev.testmaster7.hitcolor.mixin;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.testmaster7.hitcolor.HitOverlay;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
@Mixin(net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer.class)
abstract class EquipmentLayerRendererMixin {
    private static final String DRAW = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/ResourceLocation;)V";
    @WrapOperation(method = DRAW, at = @At(value="INVOKE",target="Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType legacyhitcolor$armorType(ResourceLocation tex, Operation<RenderType> original) {
        return HitOverlay.ARMOR.get() ? RenderType.entityCutoutNoCull(tex) : original.call(tex);
    }

    @ModifyArg(method = DRAW, at = @At(value="INVOKE",target="Lnet/minecraft/client/model/Model;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"), index=3)
    private int legacyhitcolor$armorOverlay(int overlay) {
        return HitOverlay.ARMOR.get() ? HitOverlay.coordinates() : overlay;
    }
}
