package com.klyzz1x.kaze.core;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.klyzz1x.kaze.modules.*;
import net.minecraft.client.MinecraftClient;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Реестр модулей: определения читаются из registry/modules.json (73 шт.),
 *  для реализованных подставляются рабочие классы, остальные — честные заготовки. */
public class ModuleManager {
    private static final Gson GSON = new Gson();
    public final List<Module> all = new ArrayList<>();
    private final Map<String, Module> byName = new HashMap<>();

    public void load() {
        Type type = new TypeToken<List<ModuleDef>>(){}.getType();
        List<ModuleDef> defs;
        try (InputStream is = ModuleManager.class.getResourceAsStream("/registry/modules.json")) {
            defs = GSON.fromJson(new InputStreamReader(is, StandardCharsets.UTF_8), type);
        } catch (Exception e) {
            throw new IllegalStateException("registry/modules.json not found", e);
        }
        for (ModuleDef def : defs) {
            Module m = real(def.name, def.description, Category.valueOf(def.category.toUpperCase()));
            if (m == null) m = new Module(def.name, def.description, Category.valueOf(def.category.toUpperCase()));
            m.enabled = def.enabled;
            m.bind = def.bind;
            all.add(m);
            byName.put(def.name, m);
        }
    }

    /** Рабочие реализации. Остальные 53 модуля — заготовки с честным isImplemented()==false. */
    private Module real(String name, String desc, Category cat) {
        return switch (name) {
            case "Fullbright" -> new FullbrightModule(desc);
            case "Auto Sprint" -> new AutoSprintModule(desc);
            case "Orbits" -> new OrbitModule(desc);
            case "Kill Effect: Sakura" -> new kill.KillEffectSakura(desc);
            case "Kill Effect: Lightning" -> new kill.KillEffectLightning(desc);
            case "Kill Effect: Ice" -> new kill.KillEffectIce(desc);
            case "Kill Effect: Tentacles" -> new kill.KillEffectTentacles(desc);
            case "Kill Effect: Void" -> new kill.KillEffectVoid(desc);
            case "Kill Effect: Fire" -> new kill.KillEffectFire(desc);
            case "Particle Reducer" -> new ParticleReducerModule(desc);
            default -> null;
        };
    }

    public Module get(String name) { return byName.get(name); }
    public List<Module> byCategory(Category c) {
        return all.stream().filter(m -> m.category == c).toList();
    }

    public void tick(MinecraftClient client) {
        for (Module m : all) if (m.enabled) m.tick(client);
    }

    public void setEnabled(String name, boolean on) {
        Module m = byName.get(name);
        if (m != null && m.enabled != on) m.toggle();
    }

    public static class ModuleDef {
        String name, description, category, bind;
        boolean enabled;
    }
}
