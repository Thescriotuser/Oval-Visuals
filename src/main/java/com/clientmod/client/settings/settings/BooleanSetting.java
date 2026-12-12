package com.clientmod.client.settings.settings;

import com.clientmod.client.settings.Setting;
import net.minecraft.text.Text;

public class BooleanSetting implements Setting {
    private final String name;
    private final String description;
    private boolean value;

    public BooleanSetting(String name, String description, boolean defaultValue) {
        this.name = name;
        this.description = description;
        this.value = defaultValue;
    }

    public boolean getValue() {
        return value;
    }

    public void setValue(boolean value) {
        this.value = value;
        onChanged();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(name + " " + (value ? "§a§lON" : "§c§lOFF"));
    }

    @Override
    public void onChanged() {
        // Notify listeners
    }

    public boolean toggle() {
        setValue(!value);
        return value;
    }
}