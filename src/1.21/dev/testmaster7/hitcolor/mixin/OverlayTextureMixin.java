package dev.testmaster7.hitcolor.mixin;

import dev.testmaster7.hitcolor.HitOverlay;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(OverlayTexture.class)
abstract class OverlayTextureMixin implements HitOverlay {
    @Shadow @Final private DynamicTexture texture;

    @Override
    public void legacyhitcolor$updatePixel(int argb) {
        argb = (argb & 0xff00ff00) | ((argb & 255) << 16) | ((argb >>> 16) & 255);
        var pixels = texture.getPixels();
        if (argb == pixels.getPixelRGBA(0, ROW)) return;
        pixels.setPixelRGBA(0, ROW, argb);
        texture.upload();
    }
}
