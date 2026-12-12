package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.ColorSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.Matrix4f;

public class ChinaHatModule extends Module {
    private final BooleanSetting enabled;
    private final SliderSetting<Float> hatHeight;
    private final SliderSetting<Float> brimWidth;
    private final SliderSetting<Float> opacity;
    private final ColorSetting color;
    private final BooleanSetting followRotation;

    public ChinaHatModule() {
        super("ChinaHat", "Customizable china hat", Category.RENDER, ModuleType.RENDER);
        this.enabled = new BooleanSetting("Enabled", "Enable china hat", true);
        this.hatHeight = new SliderSet<Float>("Height", "Hat height", 2.0F, 8.0F, 3.0F, 0.1F);
        this.brimWidth = new SliderSet<Float>("Brim Width", "Brim width", 3.0F, 10.0F, 5.0F, 0.1F);
        this.opacity = new SliderSet<Float>("Opacity", "Hat opacity", 0.3F, 1.0F, 0.5F, 0.01F);
        this.color = new ColorSet("Color", "Hat color", 0xFF0000);
        this.followRotation = new BooleanSet("Follow Rotation", "Hat follows player rotation", true);

        addSetting(enabled);
        addSetting(hatHeight);
        addSetting(brimWidth);
        addSetting(opacity);
        addSetting(color);
        addSetting(followRotation);
    }

    @Override
    public void onEnable() {
        // China hat enabled
    }

    @Override
    public void onDisable() {
        // China hat disabled
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null) return;
    }

    @Override
    public void onRender() {
        if (!enabled.getValue()) return;

        // Render customizable china hat on player's head
        // Would use custom model rendering
    }
}