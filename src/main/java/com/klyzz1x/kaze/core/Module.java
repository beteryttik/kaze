package com.klyzz1x.kaze.core;

import net.minecraft.client.MinecraftClient;

/** Базовый класс модуля Kaze Client. Реальные модули наследуются отсюда. */
public class Module {
    public final String name;
    public final String description;
    public final Category category;
    public boolean enabled;
    public String bind = "";

    public Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public void onEnable() {}
    public void onDisable() {}
    /** Вызывается каждый клиентский тик, когда модуль включён. */
    public void tick(MinecraftClient client) {}

    public boolean toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
        return enabled;
    }

    /** true — у модуля есть реальная логика; false — заготовка (TODO). */
    public boolean isImplemented() { return false; }

    @Override public String toString() { return name; }
}
