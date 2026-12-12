package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;

public class AutoReconnectModule extends Module {
    private final BooleanSetting enabled;
    private final SliderSetting<Integer> retryDelay;
    private final BooleanSetting autoReconnect;

    public AutoReconnectModule() {
        super("AutoReconnect", "Automatically reconnects to server", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable auto-reconnect", true);
        this.retryDelay = new SliderSetting<Integer>("Retry Delay", "Delay before reconnect (ms)", 1000, 30000, 5000, 1000);
        this.autoReconnect = new BooleanSetting("Auto Reconnect", "Automatically reconnect on disconnect", true);

        addSetting(enabled);
        addSetting(retryDelay);
        addSetting(autoReconnect);
    }

    @Override
    public void onEnable() {
        // Initialize auto-reconnect
    }

    @Override
    public void onDisable() {
        // Stop auto-reconnect
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to handle auto-reconnect
    }
}