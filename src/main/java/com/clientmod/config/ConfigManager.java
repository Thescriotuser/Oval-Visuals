package com.clientmod.config;

import com.clientmod.base.Module;
import com.clientmod.client.settings.SettingManager;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.SettingManager;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.Identifier;
import org.apache.commons.codec.binary.Base64;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class ConfigManager {
    private static final String CONFIG_DIR = "clientmod";
    private static final String EXTENSION = ".cfg";

    private final Path configDirectory;
    private final MinecraftClient client;

    public ConfigManager(MinecraftClient client) {
        this.client = client;
        this.configDirectory = getConfigDirectory();
        createDirectoryIfNotExists();
    }

    private Path getConfigDirectory() {
        // Get the mod's config directory
        // In a real implementation, this would use the mod's config folder
        return client != null ? client.getTopLevelDataPath().resolve(CONFIG_DIR) : Paths.get("config/" + CONFIG_DIR);
    }

    private void createDirectoryIfNotExists() {
        if (configDirectory.toFile() != null) {
            configDirectory.toFile().mkdirs();
        }
    }

    // Save a configuration for a specific module
    public void saveConfig(Module module, String configName) {
        SettingManager manager = module instanceof Module ? ((Module) module).getSettingManager() : null;
        if (manager == null) return;

        Path configFile = configDirectory.resolve(module.getName() + "_" + configName + EXTENSION);
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(configFile))) {
            // Serialize settings
            NbtCompound compound = manager.serialize();
            oos.writeObject(compound);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load a configuration for a specific module
    public void loadConfig(Module module, String configName) {
        Path configFile = configDirectory.resolve(module.getName() + "_" + configName + EXTENSION);
        if (!Files.exists(configFile)) return;

        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(configFile))) {
            try {
                NbtCompound compound = (NbtCompound) ois.readObject();
                SettingManager manager = module instanceof Module ? ((Module) module).getSettingManager() : null;
                if (manager != null) {
                    SettingManager.deserialize(module, compound);
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save all modules' configurations
    public void saveAllConfigs() {
        if (ModuleManager.getModules() == null) return;

        for (Module module : ModuleManager.getModules()) {
            saveConfig(module, "default");
        }
    }

    // Load all modules' configurations
    public void loadAllConfigs() {
        if (ModuleManager.getModules() == null) return;

        for (Module module : ModuleManager.getModules()) {
            loadConfig(module, "default");
        }
    }

    // Create a new configuration
    public void createConfig(Module module, String configName) {
        Path configFile = configDirectory.resolve(module.getName() + "_" + configName + EXTENSION);
        try {
            if (Files.exists(configFile)) {
                Files.delete(configFile);
            }
            // Create empty config file
            Files.createFile(configFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Delete a configuration
    public void deleteConfig(Module module, String configName) {
        Path configFile = configDirectory.resolve(module.getName() + "_" + configName + EXTENSION);
        try {
            if (Files.exists(configFile)) {
                Files.delete(configFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // List all configurations for a module
    public List<String> listConfigs(Module module) {
        List<String> configs = new ArrayList<>();
        if (!Files.exists(configDirectory)) return configs;

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(configDirectory, module.getName() + "_*" + EXTENSION)) {
            for (Path path : stream) {
                String fileName = path.getFileName().toString();
                // Remove module name and extension
                String configName = fileName.replace(module.getName() + "_", "").replace(EXTENSION, "");
                configs.add(configName);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return configs;
    }

    // Export configuration as string (base64)
    public String exportConfig(Module module, String configName) {
        Path configFile = configDirectory.resolve(module.getName() + "_" + configName + EXTENSION);
        if (!Files.exists(configFile)) return "";

        try {
            byte[] data = Files.readAllBytes(configFile);
            return Base64.encodeBase64String(data);
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    // Import configuration from base64 string
    public void importConfig(Module module, String configName, String base64Data) {
        Path configFile = configDirectory.resolve(module.getName() + "_" + configName + EXTENSION);
        try {
            byte[] data = Base64.decodeBase64(base64Data);
            Files.write(configFile, data);

            // Deserialize the settings
            NbtCompound compound = NbtCompound.fromJsonString(new String(data, java.nio.charset.StandardCharsets.UTF_8));
            SettingManager manager = module instanceof Module ? ((Module) module).getSettingManager() : null;
            if (manager != null) {
                SettingManager.deserialize(module, compound);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}