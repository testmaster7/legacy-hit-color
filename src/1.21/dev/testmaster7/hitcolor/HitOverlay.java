package dev.testmaster7.hitcolor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.OverlayTexture;

public interface HitOverlay {
    // Vanilla uses row 3 for red damage and row 10 for white flashes.
    int ROW = 2;
    ThreadLocal<Boolean> ARMOR = ThreadLocal.withInitial(() -> false);

    void legacyhitcolor$updatePixel(int argb);

    static int coordinates() {
        HitOverlay overlay = (HitOverlay) Minecraft.getInstance().gameRenderer.overlayTexture();
        // The shader interprets alpha as the weight of the original texture.
        int baseWeight = ((100 - Settings.INSTANCE.opacity()) * 255 + 50) / 100;
        overlay.legacyhitcolor$updatePixel((baseWeight << 24) | Settings.INSTANCE.rgb());
        return OverlayTexture.pack(0, ROW);
    }
}
