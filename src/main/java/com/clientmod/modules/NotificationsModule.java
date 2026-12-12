package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.SliderSetting;

public class NotificationsModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting chatMessages;
    private final BooleanSetting systemEvents;
    private final DropdownSetting<NotificationType> type;

    public enum NotificationType {
        CHAT,
        SYSTEM,
        PVP,
        ITEM,
        ENTITY
    }

    public NotificationsModule() {
        super("Notifications", "Customizable game notifications", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable notifications", true);
        this.chatMessages = new BooleanSetting("Chat Messages", "Notify on chat messages", true);
        this.systemEvents = new BooleanSetting("System Events", "Notify on system events", true);
        this.type = new DropdownSetting<NotificationType>("Type", "Notification type", NotificationType.CHAT, NotificationType.values());

        addSetting(enabled);
        addSetting(chatMessages);
        addSetting(systemEvents);
        addSetting(type);
    }

    @Override
    public void onEnable() {
        // Initialize notifications
    }

    @Override
    public void onDisable() {
        // Stop notifications
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to handle notifications
    }
}