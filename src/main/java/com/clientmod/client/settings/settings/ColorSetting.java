package com.clientmod.client.settings.settings;

import com.clientmod.client.settings.Setting;
import net.minecraft.util.ColorHelper;
import net.minecraft.text.Text;

public class ColorSetting implements Setting {
    private final String name;
    private final String description;
    private int value;

    public ColorSetting(String name, String description, int defaultColor) {
        this.name = name;
        this.description = description;
        this.value = defaultColor;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
        onChanged();
    }

    public int getRed() {
        return ColorHelper.red(value);
    }

    public int getGreen() {
        return ColorHelper.green(value);
    }

    public int getBlue() {
        return ColorHelper.blue(value);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(name + " §7#" + String.format("%06x", value).toUpperCase());
    }

    @Override
    public void onChanged() {
        // Notify listeners
    }

    @Override
    public void reset() {
        value = 0xFFFFFF;
    }
}