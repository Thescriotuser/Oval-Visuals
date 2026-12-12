package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import net.minecraft.util.Util;
import net.minecraft.world.LightType;
import net.minecraft.client.world.ClientWorld;

public class FullbrightModule extends Module {
    private final BooleanSetting allLight;

    public FullbrightModule() {
        super("Fullbright", "Automatically lights up dark areas", Category.RENDER, ModuleType.RENDER);
        this.allLight = new BooleanSetting("All Light", "Apply to all light types", true);
        addSetting(allLight);
    }

    @Override
    public void onEnable() {
        // Fullbright enables instantly
    }

    @Override
    public void onDisable() {
        // Reset when disabled - handled by cleanup
    }

    @Override
    public void onUpdate() {
        if (!isEnabled()) return;

        ClientWorld world = mc.world;
        if (world == null) return;

        // Update light brightness for all chunks
        if (allLight.getValue()) {
            // Set daytime brightness everywhere
            world.setRainLevel(1000);
            world.setThunderLevel(1000);
        }
    }
}