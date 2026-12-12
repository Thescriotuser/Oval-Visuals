package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;

public class AutoSprintModule extends Module {
    public AutoSprintModule() {
        super("AutoSprint", "Automatically sprints when moving", Category.MOVEMENT, ModuleType.MOVEMENT);
        // No additional settings needed for basic auto-sprint
    }

    @Override
    public void onEnable() {
        // Auto-sprint enabled - would set sprinting state
    }

    @Override
    public void onDisable() {
        // Disable auto-sprint
        if (mc.player != null) {
            mc.player.setSprinting(false);
        }
    }

    @Override
    public void onUpdate() {
        if (!isEnabled() || mc.player == null) return;

        // Auto-sprint logic: set sprinting when moving forward
        if (mc.player.isMoving()) {
            mc.player.setSprinting(true);
        }
    }
}