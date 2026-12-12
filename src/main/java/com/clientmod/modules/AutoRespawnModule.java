package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;

public class AutoRespawnModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanType respawnType;
    private final BooleanSetting useBed;

    public AutoRespawnModule() {
        super("AutoRespawn", "Automatically respawns when dying", Category.MISC, ModuleType.MISC);
        this.enabled = new BooleanSetting("Enabled", "Auto-respawn toggle", true);
        this.respawnType = new BooleanType("Respawn Type", "Respawn method", BooleanType.Bed, new String[]{"Bed", "Random", "Safe Spot"});
        this.useBed = new BooleanSetting("Use Bed", "Respawn at bed if possible", true);

        addSetting(enabled);
        addSetting(respawnType);
        addSetting(useBed);
    }

    @Override
    public void onEnable() {
        // Auto-respawn enabled
    }

    @Override
    public void onDisable() {
        // Stop auto-respawn
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null) return;

        // Check if player just died
        // If so, automatically respawn
        // Would check for bed location, safe spots, etc.
    }
}