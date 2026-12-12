package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.SliderSetting;

public class BetterChatModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting compact;
    private final DropdownSetting<ChatStyle> style;
    private final SliderSetting<Integer> fontSize;

    public enum ChatStyle {
        DEFAULT,
        COMPACT,
        MODERN,
        ELEMENTS
    }

    public BetterChatModule() {
        super("BetterChat", "Improves chat appearance and functionality", Category.MISCELLANEOUS, ModuleType.MISCELLANEOUS);
        this.enabled = new BooleanSetting("Enabled", "Enable better chat", true);
        this.compact = new BooleanSetting("Compact", "Compact chat mode", false);
        this.style = new DropdownSetting<ChatStyle>("Style", "Chat style", ChatStyle.DEFAULT, ChatStyle.values());
        this.fontSize = new SliderSetting<Integer>("Font Size", "Chat font size", 14, 24, 16, 1);

        addSetting(enabled);
        addSetting(compact);
        addSetting(style);
        addSetting(fontSize);
    }

    @Override
    public void onEnable() {
        // Initialize better chat
    }

    @Override
    public void onDisable() {
        // Stop better chat
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue()) return;
        // Logic to enhance chat appearance
    }
}