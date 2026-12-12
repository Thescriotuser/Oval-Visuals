package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;

public class NameProtectModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting protectName;
    private final SliderSetting<Integer> protectRange;

    public NameProtectModule() {
        super("NameProtect", "Protects your name from being changed or copied", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable name protection", true);
        this.protectName = new BooleanSetting("Protect Name", "Prevent name changes", true);
        this.protectRange = new SliderSetting<Integer>("Range", "Protection range", 6, 32, 6, 1);

        addSetting(enabled);
        addSetting(protectName);
        addSetting(protectRange);
    }

    @Override
    public void onEnable() {
        // Initialize name protection
    }

    @Override
    public void onDisable() {
        // Stop name protection
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to protect player name
    }
}