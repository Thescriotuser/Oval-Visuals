package com.clientmod.client.settings;

import com.clientmod.base.Module;
import com.clientmod.client.settings.settings.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.Identifier;
import org.apache.commons.codec.binary.Base64;

import java.util.*;
import java.util.stream.Collectors;

public class SettingManager {
    private final Module module;
    private final Map<String, Setting> settings = new LinkedHashMap<>();

    public SettingManager(Module module) {
        this.module = module;
        loadSettings();
    }

    private void loadSettings() {
        Setting[] moduleSettings = module.getSettings();
        for (Setting setting : moduleSettings) {
            settings.put(setting.getName(), setting);
        }
    }

    public Setting getSetting(String name) {
        return settings.get(name);
    }

    public Setting[] getSettings() {
        return settings.values().toArray(new Setting[0]);
    }

    public void setBoolean(String name, boolean value) {
        Setting setting = getSetting(name);
        if (setting instanceof BooleanSetting) {
            ((BooleanSetting) setting).setValue(value);
        }
    }

    public boolean getBoolean(String name) {
        Setting setting = getSetting(name);
        if (setting instanceof BooleanSetting) {
            return ((BooleanSetting) setting).getValue();
        }
        return false;
    }

    public void setSlider(String name, float value) {
        Setting setting = getSetting(name);
        if (setting instanceof SliderSetting) {
            ((SliderSetting) setting).setValue(value);
        }
    }

    public float getSlider(String name) {
        Setting setting = getSetting(name);
        if (setting instanceof SliderSetting) {
            return ((SliderSetting) setting).getValue();
        }
        return 0;
    }

    public void setDropdown(String name, String value) {
        Setting setting = getSetting(name);
        if (setting instanceof DropdownSetting) {
            ((DropdownSetting) setting).setSelectedOption(value);
        }
    }

    public String getDropdown(String name) {
        Setting setting = getSetting(name);
        if (setting instanceof DropdownSetting) {
            return ((DropdownSetting) setting).getSelectedOption();
        }
        return "";
    }

    public void setColor(String name, int color) {
        Setting setting = getSetting(name);
        if (setting instanceof ColorSetting) {
            ((ColorSetting) setting).setValue(color);
        }
    }

    public int getColor(String name) {
        Setting setting = getSetting(name);
        if (setting instanceof ColorSetting) {
            return ((ColorSetting) setting).getValue();
        }
        return 0xFFFFFF;
    }

    public void setKeybind(String name, int keyCode) {
        Setting setting = getSetting(name);
        if (setting instanceof KeybindSetting) {
            ((KeybindSetting) setting).setKeyCode(keyCode);
        }
    }

    public int getKeybind(String name) {
        Setting setting = getSetting(name);
        if (setting instanceof KeybindSetting) {
            return ((KeybindSetting) setting).getKeyCode();
        }
        return 0;
    }

    public void setTextInput(String name, String value) {
        Setting setting = getSetting(name);
        if (setting instanceof TextInputSetting) {
            ((TextInputSetting) setting).setValue(value);
        }
    }

    public String getTextInput(String name) {
        Setting setting = getSetting(name);
        if (setting instanceof TextInputSetting) {
            return ((TextInputSetting) setting).getValue();
        }
        return "";
    }

    public NbtCompound serialize() {
        NbtCompound compound = new NbtCompound();
        for (Map.Entry<String, Setting> entry : settings.entrySet()) {
            String name = entry.getKey();
            Setting setting = entry.getValue();
            if (setting instanceof BooleanSetting) {
                compound.putBoolean(name, ((BooleanSetting) setting).getValue());
            } else if (setting instanceof SliderSetting) {
                compound.putFloat(name, ((SliderSetting) setting).getValue());
            } else if (setting instanceof DropdownSetting) {
                // Store selected index
                compound.putInt(name, ((DropdownSetting) setting).getSelectedIndex());
            } else if (setting instanceof ColorSetting) {
                compound.putInt(name, ((ColorSetting) setting).getValue());
            } else if (setting instanceof KeybindSetting) {
                compound.putInt(name, ((KeybindSetting) setting).getKeyCode());
            } else if (setting instanceof TextInputSetting) {
                compound.putString(name, ((TextInputSetting) setting).getValue());
            }
        }
        return compound;
    }

    public static SettingManager deserialize(Module module, NbtCompound compound) {
        SettingManager manager = new SettingManager(module);
        for (String key : compound.getKeys()) {
            if (key.contains(":")) continue; // Skip metadata

            Setting setting = manager.getSetting(key);
            if (setting == null) continue;

            if (setting instanceof BooleanSetting) {
                ((BooleanSetting) setting).setValue(compound.getBoolean(key));
            } else if (setting instanceof SliderSetting) {
                ((SliderSetting) setting).setValue(compound.getFloat(key));
            } else if (setting instanceof DropdownSetting) {
                ((DropdownSetting) setting).setSelectedIndex(compound.getInt(key));
            } else if (setting instanceof ColorSetting) {
                ((ColorSetting) setting).setValue(compound.getInt(key));
            } else if (setting instanceof KeybindSetting) {
                ((KeybindSetting) setting).setKeyCode(compound.getInt(key));
            } else if (setting instanceof TextInputSetting) {
                ((TextInputSetting) setting).setValue(compound.getString(key));
            }
        }
        return manager;
    }

    public static String serializeToBase64(SettingManager manager) {
        NbtCompound compound = manager.serialize();
        return Base64.encodeBase64String(compound.toJsonString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public static SettingManager deserializeFromBase64(Module module, String base64) {
        try {
            byte[] data = Base64.decodeBase64(base64);
            NbtCompound compound = NbtCompound.fromJsonString(new String(data, java.nio.charset.StandardCharsets.UTF_8));
            return SettingManager.deserialize(module, compound);
        } catch (Exception e) {
            e.printStackTrace();
            return new SettingManager(module);
        }
    }
}