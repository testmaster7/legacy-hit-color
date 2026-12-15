package dev.testmaster7.hitcolor;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class HitColorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Settings.INSTANCE.load();
        KeyMapping menu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.legacyhitcolor.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_U,
                KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.consumeClick()) {
                if (client.screen == null && client.player != null) {
                    client.setScreen(new HitColorScreen());
                }
            }
        });
    }
}
