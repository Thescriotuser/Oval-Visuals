package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;

public class AutoAcceptModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting acceptInvites;
    private final DropdownSetting<AcceptMode> mode;

    public enum AcceptMode {
        MANUAL,
        AUTO,
        INVITE_ONLY
    }

    public AutoAcceptModule() {
        super("AutoAccept", "Automatically accepts game invites and prompts", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable auto-accept", true);
        this.acceptInvites = new BooleanSetting("Accept Invites", "Auto-accept invites", true);
        this.mode = new DropdownSetting<AcceptMode>("Mode", "Accept mode", AcceptMode.AUTO, AcceptMode.values());

        addSetting(enabled);
        addSetting(acceptInvites);
        addSetting(mode);
    }

    @Override
    public void onEnable() {
        // Initialize auto-accept
    }

    @Override
    public void onDisable() {
        // Stop auto-accept
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to auto-accept invites and prompts
    }
}