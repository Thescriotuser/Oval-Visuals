package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.TextInputSetting;

public class ServerInfoModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting showInfo;
    private final TextInputSetting serverName;
    private final DropdownSetting<InfoDisplay> display;

    public enum InfoDisplay {
        NONE,
        BASIC,
        DETAILED,
        FULL
    }

    public ServerInfoModule() {
        super("ServerInfo", "Displays server information", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable server info", true);
        this.showInfo = new BooleanSetting("Show Info", "Show server info in HUD", true);
        this.serverName = new TextInputSetting("Server Name", "Server name", "");
        this.display = new DropdownSetting<InfoDisplay>("Display", "Info display level", InfoDisplay.BASIC, InfoDisplay.values());

        addSetting(enabled);
        addSetting(showInfo);
        addSetting(serverName);
        addSetting(display);
    }

    @Override
    public void onEnable() {
        // Initialize server info
    }

    @Override
    public void onDisable() {
        // Stop server info
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to display server information
    }
}