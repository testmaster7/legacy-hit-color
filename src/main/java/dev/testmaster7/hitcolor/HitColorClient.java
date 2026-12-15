package dev.testmaster7.hitcolor;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;

public final class HitColorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Settings.INSTANCE.load();
        KeyMapping menu = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.legacyhitcolor.menu", InputConstants.Type.KEYBOARD, InputConstants.KEY_U,
                KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.consumeClick()) {
                if (client.gui.screen() == null && client.player != null) {
                    client.gui.setScreen(new HitColorScreen());
                }
            }
        });
    }
}
