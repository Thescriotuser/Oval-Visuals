package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.SliderSetting;

public class DiscordRPCModule extends Module {
    private final BooleanSetting enabled;
    private final DropdownSetting<PresenceMode> presenceMode;
    private final SliderSetting<Integer> detailsLength;
    private final BooleanSetting showGame;

    public enum PresenceMode {
        NONE,
        CUSTOM,
        PLAYING,
        LISTENING,
        WATCHING
    }

    public DiscordRPCModule() {
        super("DiscordRPC", "Presence integration with Discord", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable Discord RPC", true);
        this.presenceMode = new DropdownSetting<PresenceMode>("Mode", "RPC mode", PresenceMode.CUSTOM, PresenceMode.values());
        this.detailsLength = new SliderSetting<Integer>("Details Length", "Custom details length", 128, 256, 128, 64);
        this.showGame = new BooleanSetting("Show Game", "Show game title", true);

        addSetting(enabled);
        addSetting(presenceMode);
        addSetting(detailsLength);
        addSetting(showGame);
    }

    @Override
    public void onEnable() {
        // Initialize Discord RPC
    }

    @Override
    public void onDisable() {
        // Shut down Discord RPC
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to update Discord presence
    }
}