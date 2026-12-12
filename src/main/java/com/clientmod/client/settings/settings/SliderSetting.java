package com.clientmod.client.settings.settings;

import com.clientmod.client.settings.Setting;
import net.minecraft.text.Text;

public class SliderSetting implements Setting {
    private final String name;
    private final String description;
    private final float min;
    private final float max;
    private float value;
    private final float increment;

    public SliderSetting(String name, String description, float min, float max, float defaultValue, float increment) {
        this.name = name;
        this.description = description;
        this.min = min;
        this.max = max;
        this.value = defaultValue;
        this.increment = increment;
    }

    public float getValue() {
        return value;
    }

    public void setValue(float value) {
        this.value = Math.max(min, Math.min(max, value));
        onChanged();
    }

    public float getIncrement() {
        return increment;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(name + " §7" + String.format("%.1f", value));
    }

    @Override
    public void onChanged() {
        // Notify listeners
    }

    @Override
    public void reset() {
        value = min;
    }
}