package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.TextInputSetting;

public class FriendsModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting showNotifications;
    private final TextInputSetting friendName;
    private final DropdownSetting<FriendAction> action;

    public enum FriendAction {
        NEVER,
        ALWAYS,
        IN_GAME
    }

    public FriendsModule() {
        super("Friends", "Manages friends list and interactions", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable friends module", true);
        this.showNotifications = new BooleanSetting("Show Notifications", "Show friend notifications", true);
        this.friendName = new TextInputSetting("Friend Name", "Friend name to manage", "");
        this.action = new DropdownSetting<FriendAction>("Action", "Friend action", FriendAction.NEVER, FriendAction.values());

        addSetting(enabled);
        addSetting(showNotifications);
        addSetting(friendName);
        addSetting(action);
    }

    @Override
    public void onEnable() {
        // Initialize friends module
    }

    @Override
    public void onDisable() {
        // Stop friends module
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to manage friends interactions
    }
}