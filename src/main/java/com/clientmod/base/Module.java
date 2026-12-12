package com.clientmod.base;

import com.clientmod.client.module.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.ColorSetting;
import com.clientmod.client.settings.settings.KeybindSetting;
import com.clientmod.client.settings.settings.TextInputSetting;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;

public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private final ModuleType type;

    private boolean enabled;
    private long lastToggleTime;

    private final Setting[] settings;
    private final int maxSettings;

    public Module(String name, String description, Category category, ModuleType type) {
        this(name, description, category, type, 10);
    }

    public Module(String name, String description, Category category, ModuleType type, int maxSettings) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.type = type;
        this.maxSettings = maxSettings;
        this.settings = new Setting[maxSettings];
        this.enabled = false;
        this.lastToggleTime = 0;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public ModuleType getType() {
        return type;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (enabled) {
            onEnable();
            this.lastToggleTime = System.currentTimeMillis();
        } else {
            onDisable();
        }
    }

    public abstract void onEnable();
    public abstract void onDisable();
    public abstract void onUpdate();
    public abstract void onRender();

    public void toggle() {
        setEnabled(!enabled);
    }

    public Setting[] getSettings() {
        return settings;
    }

    public Setting getSetting(String name) {
        for (Setting setting : settings) {
            if (setting.getName().equals(name)) {
                return setting;
            }
        }
        return null;
    }

    public void onUpdateModule() {
        if (isEnabled()) {
            onUpdate();
        }
    }

    public void onRenderModule() {
        if (isEnabled()) {
            onRender();
        }
    }

    public Text getDisplayName() {
        return Text.literal(isEnabled() ? "§a" + name : "§c" + name);
    }

    public Text getDescriptionText() {
        return Text.literal(description);
    }

    public boolean hasSetting(String name) {
        return getSetting(name) != null;
    }

    public void addSetting(Setting setting) {
        for (int i = 0; i < settings.length; i++) {
            if (settings[i] == null) {
                settings[i] = setting;
                return;
            }
        }
    }

    public void removeSetting(String name) {
        for (int i = 0; i < settings.length; i++) {
            if (settings[i] != null && settings[i].getName().equals(name)) {
                settings[i] = null;
                return;
            }
        }
    }

    public long getToggleTime() {
        return lastToggleTime;
    }

    public boolean wasJustToggled() {
        long now = System.currentTimeMillis();
        if (enabled && lastToggleTime > 0 && now - lastToggleTime < 2000) {
            return true;
        }
        return false;
    }
}