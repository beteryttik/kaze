package com.klyzz1x.kaze.core;

import com.klyzz1x.kaze.cosmetics.CosmeticManager;
import com.klyzz1x.kaze.hud.HudManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.*;
import java.util.LinkedHashMap;
import java.util.Map;

/** Сохранение состояния модулей и HUD в config/kaze/client.json. */
public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path DIR = FabricLoader.getInstance().getConfigDir().resolve("kaze");
    private final ModuleManager modules;
    private final HudManager hud;
    private final CosmeticManager cosmetics;

    public ConfigManager(ModuleManager modules, HudManager hud, CosmeticManager cosmetics) {
        this.modules = modules; this.hud = hud; this.cosmetics = cosmetics;
    }

    public void load() {
        Path f = DIR.resolve("client.json");
        if (!Files.exists(f)) return;
        try {
            Map<String, Object> root = GSON.fromJson(Files.readString(f), Map.class);
            if (root == null) return;
            Map<String, Boolean> states = (Map<String, Boolean>) root.getOrDefault("modules", new LinkedHashMap<>());
            Map<String, String> binds = (Map<String, String>) root.getOrDefault("binds", new LinkedHashMap<>());
            for (Module m : modules.all) {
                Boolean on = states.get(m.name);
                if (on != null && on && !m.enabled) m.toggle();
                String b = binds.get(m.name);
                if (b != null) m.bind = b;
            }
            hud.fromJson((Map<String, Object>) root.getOrDefault("hud", new LinkedHashMap<>()));
            cosmetics.fromJson((Map<String, Object>) root.getOrDefault("cosmetics", new LinkedHashMap<>()));
        } catch (Exception ignored) {}
    }

    public void save() {
        try {
            Files.createDirectories(DIR);
            Map<String, Object> root = new LinkedHashMap<>();
            Map<String, Boolean> states = new LinkedHashMap<>();
            Map<String, String> binds = new LinkedHashMap<>();
            for (Module m : modules.all) { states.put(m.name, m.enabled); binds.put(m.name, m.bind); }
            root.put("modules", states);
            root.put("binds", binds);
            root.put("hud", hud.toJson());
            root.put("cosmetics", cosmetics.toJson());
            Files.writeString(DIR.resolve("client.json"), GSON.toJson(root));
        } catch (IOException ignored) {}
    }
}
