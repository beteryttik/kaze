package com.klyzz1x.kaze.core;

public enum Category {
    HUD("HUD"), COMBAT("Combat"), VISUALS("Visuals"),
    UTILITY("Utility"), MOVEMENT("Movement"), OTHER("Other");

    public final String label;
    Category(String label) { this.label = label; }
}
