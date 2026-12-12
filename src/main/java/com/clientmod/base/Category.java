package com.clientmod.base;

import net.minecraft.util.Identifier;

public enum Category {
    COMBAT("Combat", new Identifier("clientmod", "icons/combat.png")),
    MOVEMENT("Movement", new Identifier("clientmod", "icons/movement.png")),
    PLAYER("Player", new Identifier("clientmod", "icons/player.png")),
    RENDER("Render", new Identifier("clientmod", "icons/render.png")),
    WORLD("World", new Identifier("clientmod", "icons/world.png")),
    MISCELLANEOUS("Miscellaneous", new Identifier("clientmod", "icons/misc.png"));

    private final String displayName;
    private final Identifier icon;

    Category(String displayName, Identifier icon) {
        this.displayName = displayName;
        this.icon = icon;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Identifier getIcon() {
        return icon;
    }
}