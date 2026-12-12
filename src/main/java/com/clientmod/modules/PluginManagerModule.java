package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.TextInputSetting;

public class PluginManagerModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting autoLoad;
    private final TextInputSetting pluginDirectory;
    private final DropdownSetting<PluginStatus> status;

    public enum PluginStatus {
        ENABLED,
        DISABLED,
        LOADING,
        ERROR
    }

    public PluginManagerModule() {
        super("PluginManager", "Manages external plugins", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable plugin manager", true);
        this.autoLoad = new BooleanSetting("Auto Load", "Auto-load plugins", false);
        this.pluginDirectory = new TextInputSetting("Plugin Dir", "Plugins directory", "plugins");
        this.status = new DropdownSetting<PluginStatus>("Status", "Plugin status", PluginStatus.ENABLED, PluginStatus.values());

        addSetting(enabled);
        addSetting(autoLoad);
        addSetting(pluginDirectory);
        addSetting(status);
    }

    @Override
    public void onEnable() {
        // Initialize plugin manager
    }

    @Override
    public void onDisable() {
        // Stop plugin manager
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to manage plugins
    }
}