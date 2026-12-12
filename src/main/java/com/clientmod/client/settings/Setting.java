package com.clientmod.client.settings;

import net.minecraft.text.Text;

public interface Setting {
    String getName();
    Text getDisplayName();
    default Text getDescription() {
        return Text.literal("");
    }
    default boolean isTogglable() { return true; }
    default void onChanged() {}
    default void reset() {}
}