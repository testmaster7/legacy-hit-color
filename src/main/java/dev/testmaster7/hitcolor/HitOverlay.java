package dev.testmaster7.hitcolor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.OverlayTexture;

public interface HitOverlay {
    // Vanilla uses row 3 for red damage and row 10 for white flashes.
    int ROW = 2;

    void legacyhitcolor$updatePixel(int rgb);

    static int coordinates() {
        HitOverlay overlay = (HitOverlay) Minecraft.getInstance().gameRenderer.overlayTexture();
        overlay.legacyhitcolor$updatePixel(Settings.INSTANCE.rgb());
        return OverlayTexture.pack(0, ROW);
    }
}
