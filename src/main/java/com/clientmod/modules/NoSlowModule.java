package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;

public class NoSlowModule extends Module {
    private final BooleanSetting enabled;

    public NoSlowModule() {
        super("NoSlow", "Prevents slowdown from attacks/hits", Category.MOVEMENT, ModuleType.MOVEMENT);
        this.enabled = new BooleanSetting("Enabled", "Disable slowdown effect", true);

        addSetting(enabled);
    }

    @Override
    public void onEnable() {
        // NoSlow enabled
    }

    @Override
    public void onDisable() {
        // Re-enable slowdown
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null) return;

        // Cancel sprint slowdown and attack slowdown
        // Would modify movement and attribute modifiers
    }
}