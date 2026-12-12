package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;

public class AutoShearModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting shearSheep;
    private final SliderSetting<Integer> range;

    public AutoShearModule() {
        super("AutoShear", "Automatically shears sheep for wool", Category.WORLD, ModuleType.WORLD);
        this.enabled = new BooleanSetting("Enabled", "Enable auto-shearing", true);
        this.shearSheep = new BooleanSetting("Shear Sheep", "Shear nearby sheep", true);
        this.range = new SliderSetting<Integer>("Range", "Shearing range", 6, 32, 6, 1);

        addSetting(enabled);
        addSetting(shearSheep);
        addSetting(range);
    }

    @Override
    public void onEnable() {
        // Initialize auto-shear
    }

    @Override
    public void onDisable() {
        // Stop auto-shear
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null || mc.world == null) return;
        // Logic to auto-shear sheep
    }
}