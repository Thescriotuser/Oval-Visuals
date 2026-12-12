package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.TextInputSetting;

public class EnemiesModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting showNotifications;
    private final TextInputSetter enemyName;
    private final DropdownSetting<EnemyAction> action;

    public enum EnemyAction {
        NEVER,
        ALWAYS,
        IN_GAME
    }

    public EnemiesModule() {
        super("Enemies", "Manages enemies list and interactions", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable enemies module", true);
        this.showNotifications = new BooleanSetting("Show Notifications", "Show enemy notifications", true);
        this.enemyName = new TextInputSetting("Enemy Name", "Enemy name to manage", "");
        this.action = new DropdownSetting<EnemyAction>("Action", "Enemy action", EnemyAction.NEVER, EnemyAction.values());

        addSetting(enabled);
        addSetting(showNotifications);
        addSetting(enemyName);
        addSetting(action);
    }

    @Override
    public void onEnable() {
        // Initialize enemies module
    }

    @Override
    public void onDisable() {
        // Stop enemies module
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to manage enemies interactions
    }
}