package com.clientmod.client.settings.settings;

import com.clientmod.client.settings.Setting;
import net.minecraft.text.Text;

public class KeybindSetting implements Setting {
    private final String name;
    private final String description;
    private int keyCode;
    private final boolean defaultKey;

    public KeybindSetting(String name, String description, int defaultKey) {
        this.name = name;
        this.description = description;
        this.defaultKey = defaultKey;
        this.keyCode = defaultKey;
    }

    public int getKeyCode() {
        return keyCode;
    }

    public void setKeyCode(int keyCode) {
        this.keyCode = keyCode;
        onChanged();
    }

    public boolean isPressed() {
        return net.minecraft.client.option.KeyBinding.isKeyPressed(keyCode);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(name + " §7[" + getKeybindString() + "]");
    }

    @Override
    public void onChanged() {
        // Notify listeners
    }

    @Override
    public void reset() {
        keyCode = defaultKey;
    }

    private String getKeybindString() {
        if (keyCode == 0) return "NONE";
        return KeyBinding.getKeyText(keyCode);
    }
}