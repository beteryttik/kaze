package com.klyzz1x.kaze.hud;

import com.klyzz1x.kaze.hud.elements.*;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

import java.util.*;

public class HudManager {
    public final List<HudElement> elements = new ArrayList<>();

    public HudManager() {
        register(new FpsHud());
        register(new CpsHud());
        register(new ComboHud());
        register(new TotemHud());
        register(new CoordsHud());
        register(new PingHud());
        register(new DamageHud());
        HudRenderCallback.EVENT.register((ctx, delta) -> render(MinecraftClient.getInstance(), ctx, delta));
    }

    private void register(HudElement e) { elements.add(e); }
    public HudElement get(String name) { return elements.stream().filter(e -> e.name.equals(name)).findFirst().orElse(null); }

    public void tick(MinecraftClient client) {
        for (HudElement e : elements) if (e.enabled) e.tick(client);
    }

    private void render(MinecraftClient client, DrawContext ctx, float delta) {
        if (client.options.debugHudVisible && client.player != null
                && elements.stream().anyMatch(e -> e.name.equals("Better F3") && e.enabled)) {
            return; // свой F3 заменяет ванильный, когда включён
        }
        for (HudElement e : elements) if (e.enabled) e.render(ctx, client, delta);
    }

    public void tick(HudElement e) {} // hook для элементов с логикой

    public Map<String, Object> toJson() {
        Map<String, Object> map = new LinkedHashMap<>();
        for (HudElement e : elements) map.put(e.name, Map.of("x", e.x, "y", e.y, "enabled", e.enabled));
        return map;
    }
    public void fromJson(Map<String, Object> map) {
        for (Map.Entry<String, Object> en : map.entrySet()) {
            HudElement e = get(en.getKey());
            if (e == null) continue;
            Map<String, Object> d = (Map<String, Object>) en.getValue();
            e.x = ((Number) d.getOrDefault("x", 4)).intValue();
            e.y = ((Number) d.getOrDefault("y", 4)).intValue();
            e.enabled = (Boolean) d.getOrDefault("enabled", false);
        }
    }
}
