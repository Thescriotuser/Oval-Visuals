package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import net.minecraft.util.Hand;
import net.minecraft.client.MinecraftClient;

public class ReachModule extends Module {
    private final BooleanSetting enabled;
    private final SliderSetting<Float> reach;
    private final BooleanSetting legitMode;
    private final BooleanSetting reachPlayers;
    private final DropdownSetting<ReachMode> mode;

    public ReachModule() {
        super("Reach", "Extend reach for attacking", Category.COMBAT, ModuleType.COMBAT);
        this.enabled = new BooleanSetting("Enabled", "Enable reach hack", true);
        this.reach = new SliderSetting<Float>("Reach", "Reach distance", 4.0F, 8.0F, 6.0F, 0.1F);
        this.legitMode = new BooleanSetting("Legit Mode", "Legitantic reach", true);
        this.reachPlayers = new BooleanSetting("Reach Players", "Extend reach to players", true);
        this.mode = new DropdownSetting<ReachMode>("Mode", "Reach mode", new ReachMode[]{ReachMode.NORMAL, ReachMode.COMBAT}, 0);

        addSetting(enabled);
        addSetting(reach);
        addSetting(legitMode);
        addSetting(reachPlayers);
        addSetting(mode);
    }

    public enum ReachMode {
        NORMAL, COMBAT
    }

    @Override
    public void onEnable() {
        // Reach enabled
    }

    @Override
    public void onDisable() {
        // Reset reach
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null) return;

        // Extend reach for attacking
        // Would modify the reach distance used for attacks
    }
}