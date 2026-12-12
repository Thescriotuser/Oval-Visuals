package com.clientmod.base;

import com.clientmod.client.module.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.SettingManager;
import com.clientmod.client.settings.settings.*;
import com.clientmod.client.util.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;

import java.util.*;

public class ModuleManager {
    private final MinecraftClient client;
    private final List<Module> modules = new ArrayList<>();
    private final List<Module> combatModules = new ArrayList<>();
    private final List<Module> movementModules = new ArrayList<>();
    private final List<Module> renderModules = new ArrayList<>();
    private final List<Module> playerModules = new ArrayList<>();
    private final List<Module> worldModules = new ArrayList<>();
    private final List<Module> miscModules = new ArrayList<>();

    public ModuleManager(MinecraftClient client) {
        this.client = client;
    }

    public void registerModule(Module module) {
        modules.add(module);
        switch (module.getCategory()) {
            case COMBAT -> combatModules.add(module);
            case MOVEMENT -> movementModules.add(module);
            case RENDER -> renderModules.add(module);
            case PLAYER -> playerModules.add(module);
            case WORLD -> worldModules.add(module);
            case MISCELLANEOUS -> miscModules.add(module);
        }
    }

    public void onUpdate() {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onUpdateModule();
            }
        }
    }

    public void onRender() {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onRenderModule();
            }
        }
    }

    public void onKeyPress(int keyCode) {
        for (Module module : modules) {
            KeybindSetting keybindSetting = (KeybindSetting) module.getSetting("keybind");
            if (keybindSetting != null && keybindSetting.isDown()) {
                module.toggle();
            }
        }
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getCombatModules() {
        return combatModules;
    }

    public List<Module> getMovementModules() {
        return movementModules;
    }

    public List<Module> getRenderModules() {
        return renderModules;
    }

    public List<Module> getPlayerModules() {
        return playerModules;
    }

    public List<Module> getWorldModules() {
        return worldModules;
    }

    public List<Module> getMiscModules() {
        return miscModules;
    }

    public Module getModule(String name) {
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }

    public boolean isAnyModuleEnabled() {
        for (Module module : modules) {
            if (module.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public void onModuleEnable(Module module) {
        RenderUtil.sendMessage("§a" + module.getName() + " §erenabled!");
    }

    public void onModuleDisable(Module module) {
        RenderUtil.sendMessage("§c" + module.getName() + " §edisabled!");
    }

    public Setting createBooleanSetting(String name, String description, boolean defaultValue) {
        return new BooleanSetting(name, description, defaultValue);
    }

    public Setting createSliderSetting(String name, String description, float min, float max, float defaultValue, float increment) {
        return new SliderSetting(name, description, min, max, defaultValue, increment);
    }

    public Setting createDropdownSetting(String name, String description, String[] options, int defaultIndex) {
        return new DropdownSetting(name, description, options, defaultIndex);
    }

    public Setting createColorSetting(String name, String description, int defaultColor) {
        return new ColorSetting(name, description, defaultColor);
    }

    public Setting createKeybindSetting(String name, String description, int defaultKey) {
        return new KeybindSetting(name, description, defaultKey);
    }

    public Setting createTextInputSetting(String name, String description, String defaultValue) {
        return new TextInputSetting(name, description, defaultValue);
    }
}