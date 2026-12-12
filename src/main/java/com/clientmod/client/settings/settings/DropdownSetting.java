package com.clientmod.client.settings.settings;

import com.clientmod.client.settings.Setting;
import net.minecraft.text.Text;

public class DropdownSetting implements Setting {
    private final String name;
    private final String description;
    private final String[] options;
    private int selectedIndex;

    public DropdownSetting(String name, String description, String[] options, int defaultIndex) {
        this.name = name;
        this.description = description;
        this.options = options;
        this.selectedIndex = Math.max(0, Math.min(options.length - 1, defaultIndex));
    }

    public String getSelectedOption() {
        return options[selectedIndex];
    }

    public void setSelectedOption(String option) {
        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(option)) {
                selectedIndex = i;
                onChanged();
                return;
            }
        }
        selectedIndex = 0;
        onChanged();
    }

    public int getSelectedIndex() {
        return selectedIndex;
    }

    public void nextOption() {
        selectedIndex = (selectedIndex + 1) % options.length;
        onChanged();
    }

    public void prevOption() {
        selectedIndex = (selectedIndex - 1 + options.length) % options.length;
        onChanged();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(name + " §7" + options[selectedIndex]);
    }

    @Override
    public void onChanged() {
        // Notify listeners
    }

    @Override
    public void reset() {
        selectedIndex = 0;
    }
}