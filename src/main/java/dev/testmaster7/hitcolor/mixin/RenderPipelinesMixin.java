package dev.testmaster7.hitcolor.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(RenderPipelines.class)
abstract class RenderPipelinesMixin {
    @WrapOperation(method = "<clinit>",
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "stringValue=pipeline/armor_cutout_no_cull"),
                    to = @At(value = "CONSTANT", args = "stringValue=pipeline/entity_solid")),
            at = @At(value = "INVOKE",
                    target = "Lcom/mojang/renderpearl/api/pipeline/RenderPipeline$Builder;withShaderDefine(Ljava/lang/String;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline$Builder;"),
            require = 6)
    private static RenderPipeline.Builder legacyhitcolor$enableArmorOverlay(
            RenderPipeline.Builder builder, String define, Operation<RenderPipeline.Builder> original) {
        return define.equals("NO_OVERLAY") ? builder.withBindGroupLayout(net.minecraft.client.renderer.BindGroupLayouts.SAMPLER1) : original.call(builder, define);
    }
}
