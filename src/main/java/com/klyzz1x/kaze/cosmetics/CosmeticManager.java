package com.klyzz1x.kaze.cosmetics;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 34 косметики из registry/cosmetics.json. Рендер моделей — следующий этап. */
public class CosmeticManager {
    private static final Gson GSON = new Gson();
    public final List<Cosmetic> all = new ArrayList<>();

    public void load() {
        Type type = new TypeToken<List<Cosmetic>>(){}.getType();
        try (InputStream is = CosmeticManager.class.getResourceAsStream("/registry/cosmetics.json")) {
            List<Cosmetic> list = GSON.fromJson(new InputStreamReader(is, StandardCharsets.UTF_8), type);
            all.clear();
            all.addAll(list);
        } catch (Exception e) {
            throw new IllegalStateException("registry/cosmetics.json not found", e);
        }
    }

    public Map<String, Object> toJson() {
        Map<String, Object> map = new LinkedHashMap<>();
        for (Cosmetic c : all) map.put(c.name, c.equipped);
        return map;
    }

    public void fromJson(Map<String, Object> map) {
        for (Cosmetic c : all) {
            Boolean v = (Boolean) map.get(c.name);
            if (v != null) c.equipped = v;
        }
    }
}
