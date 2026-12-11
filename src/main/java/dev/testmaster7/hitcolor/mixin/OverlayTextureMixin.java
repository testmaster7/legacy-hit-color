package dev.testmaster7.hitcolor.mixin;

import dev.testmaster7.hitcolor.HitOverlay;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(OverlayTexture.class)
abstract class OverlayTextureMixin implements HitOverlay {
    // Minecraft's shader uses alpha as the fraction of the original color to retain.
    @Unique private static final int VANILLA_BASE_WEIGHT = 178 << 24;

    @Shadow @Final private DynamicTexture texture;
    @Unique private int legacyhitcolor$cachedRgb = -1;

    @Override
    public void legacyhitcolor$updatePixel(int rgb) {
        if (rgb == legacyhitcolor$cachedRgb) return;
        texture.getPixels().setPixel(0, ROW, VANILLA_BASE_WEIGHT | rgb);
        texture.upload();
        legacyhitcolor$cachedRgb = rgb;
    }
}
