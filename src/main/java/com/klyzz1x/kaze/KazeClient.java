package com.klyzz1x.kaze;

import com.klyzz1x.kaze.core.ConfigManager;
import com.klyzz1x.kaze.core.ModuleManager;
import com.klyzz1x.kaze.cosmetics.CosmeticManager;
import com.klyzz1x.kaze.hud.HudManager;
import com.klyzz1x.kaze.ui.KazeScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KazeClient implements ClientModInitializer {
    public static final String MOD_ID = "kaze";
    public static ModuleManager modules;
    public static HudManager hud;
    public static ConfigManager config;
    public static CosmeticManager cosmetics;
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        hud = new HudManager();
        cosmetics = new CosmeticManager();
        config = new ConfigManager(modules, hud, cosmetics);
        modules.load();
        hud.load();
        cosmetics.load();
        config.load();

        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.kaze.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.kaze"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                client.setScreen(new KazeScreen());
            }
            modules.tick(client);
            hud.tick(client);
        });
    }

    public static KeyBinding menuKey() { return menuKey; }
}
