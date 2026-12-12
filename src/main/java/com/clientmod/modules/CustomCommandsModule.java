package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.TextInputSetting;

public class CustomCommandsModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting autoExecute;
    private final TextInputSetting commandPrefix;
    private final DropdownSetting<CommandType> commandType;

    public enum CommandType {
        CHAT,
        CONSOLE,
        BOTH
    }

    public CustomCommandsModule() {
        super("CustomCommands", "Custom command execution", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable custom commands", true);
        this.autoExecute = new BooleanSetting("Auto Execute", "Auto-execute commands", false);
        this.commandPrefix = new TextInputSetting("Command Prefix", "Command prefix", "/");
        this.commandType = new DropdownSetting<CommandType>("Type", "Command type", CommandType.CHAT, CommandType.values());

        addSetting(enabled);
        addSetting(autoExecute);
        addSetting(commandPrefix);
        addSetting(commandType);
    }

    @Override
    public void onEnable() {
        // Initialize custom commands
    }

    @Override
    public void onDisable() {
        // Stop custom commands
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to execute custom commands
    }
}