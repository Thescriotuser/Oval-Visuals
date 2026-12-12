package com.clientmod.client.settings.settings;

import com.clientmod.client.settings.Setting;
import net.minecraft.text.Text;

public class TextInputSetting implements Setting {
    private final String name;
    private final String description;
    private String value;

    public TextInputSetting(String name, String description, String defaultValue) {
        this.name = name;
        this.description = description;
        this.value = defaultValue;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
        onChanged();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(name + " §7" + value);
    }

    @Override
    public void onChanged() {
        // Notify listeners
    }

    @Override
    public void reset() {
        value = "";
    }
}