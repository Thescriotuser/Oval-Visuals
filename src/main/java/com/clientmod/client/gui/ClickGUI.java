package com.clientmod.client.gui;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.client.module.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.SettingManager;
import com.clientmod.client.settings.settings.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.*;
import java.util.stream.Collectors;
import java.awt.Color;
import java.awt.Font;

public class ClickGUI implements Drawable {
    private static final int PANEL_WIDTH = 200;
    private static final int PANEL_HEIGHT = 350;
    private static final int BUTTON_HEIGHT = 20;
    private static final int SETTING_HEIGHT = 20;
    private static final int SPACING = 5;
    private static final int ICON_SIZE = 16;
    private static final long ANIMATION_DURATION = 200L;

    private final MinecraftClient client;
    private boolean visible;
    private int x, y;
    private int categoryX, categoryY;
    private int panelX, panelY;

    // Category sidebar
    private final List<CategoryButton> categoryButtons = new ArrayList<>();
    private CategoryButton selectedCategory;

    // Module panels
    private final Map<Category, List<ModulePanel>> modulePanels = new EnumMap<>(Category.class);

    // Search
    private TextFieldWidget searchField;
    private String searchText = "";

    // Animations - frame-rate independent using delta time
    private final Map<String, AnimationData> animations = new java.util.HashMap<>();

    private static class AnimationData {
        long startTime;
        float startValue;
        float targetValue;
        String easingFunction;

        AnimationData(long startTime, float startValue, float targetValue, String easingFunction) {
            this.startTime = startTime;
            this.startValue = startValue;
            this.targetValue = targetValue;
            this.easingFunction = easingFunction;
        }

        float getCurrentValue() {
            long elapsed = System.currentTimeMillis() - startTime;
            float progress = (float) elapsed / ANIMATION_DURATION;
            if (progress >= 1.0f) return targetValue;
            if ("ease-in".equals(easingFunction)) return startValue + (targetValue - startValue) * easeOutCubic(progress);
            if ("ease-out".equals(easingFunction)) return startValue + (targetValue - startValue) * easeOutCubic(1.0f - progress);
            if ("ease-in-out".equals(easingFunction)) {
                if (progress < 0.5f) return startValue + (targetValue - startValue) * easeOutCubic(progress * 2) / 2;
                return startValue + (targetValue - startValue) * (1 - easeOutCubic((1 - progress) * 2) / 2);
            }
            return startValue + (targetValue - startValue) * progress;
        }

        private static float easeOutCubic(float t) {
            return 1 - Math.pow(1 - t, 3);
        }
    }

    public ClickGUI(MinecraftClient client) {
        this.client = client;
        this.x = 50;
        this.y = 50;
        this.panelX = x;
        this.panelY = y;

        // Initialize category buttons
        initializeCategoryButtons();

        // Initialize module panels
        initializeModulePanels();

        // Initialize search
        initializeSearch();
    }

    private void initializeCategoryButtons() {
        int idx = 0;
        for (Category category : Category.values()) {
            categoryButtons.add(new CategoryButton(category, 10 + idx * 35, 10));
            idx++;
        }
        // Select first category by default
        if (!categoryButtons.isEmpty()) {
            selectedCategory = categoryButtons.get(0);
        }
    }

    private void initializeModulePanels() {
        for (Category category : Category.values()) {
            List<ModulePanel> panels = new ArrayList<>();
            for (Module module : ModuleManager.getModulesForCategory(category)) {
                panels.add(new ModulePanel(module));
            }
            modulePanels.put(category, panels);
        }
    }

    private void initializeSearch() {
        // Search field setup would go here
    }

    public void toggle() {
        visible = !visible;
        if (visible) {
            // Reset search when opening
            searchText = "";
            if (searchField != null) {
                searchField.setText("");
            }
        }
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.panelX = x;
        this.panelY = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void onMousePress(double mouseX, double mouseY) {
        if (!visible) return;

        // Check category button clicks
        for (CategoryButton button : categoryButtons) {
            if (button.isHovered(mouseX, mouseY)) {
                selectedCategory = button;
                hoverStartTime = System.currentTimeMillis();
                isHovered = true;
            }
        }

        // Check panel clicks
        if (selectedCategory != null) {
            List<ModulePanel> panels = modulePanels.get(selectedCategory.getCategory());
            if (panels != null) {
                for (ModulePanel panel : panels) {
                    panel.onMousePress(mouseX, mouseY);
                }
            }
        }

        // Check search field
        if (searchField != null) {
            searchField.onMousePress(mouseX, mouseY);
        }
    }

    public void onMouseRelease(double mouseX, double mouseY) {
        if (!visible) return;

        // Release category hover animation
        if (isHovered) {
            long hoverDuration = System.currentTimeMillis() - hoverStartTime;
            if (hoverDuration > 150) {
                // Category clicked - end animation
                String animKey = "category_" + selectedCategory.getCategory();
                animations.remove(animKey);
                isHovered = false;
                hoverProgress = 0;
            }
        }

        // Release panel interactions
        if (selectedCategory != null) {
            List<ModulePanel> panels = modulePanels.get(selectedCategory.getCategory());
            if (panels != null) {
                for (ModulePanel panel : panels) {
                    panel.onMouseRelease(mouseX, mouseY);
                }
            }
        }

        if (searchField != null) {
            searchField.onMouseRelease(mouseX, mouseY);
        }
    }

    public void onMouseMove(double mouseX, double mouseY) {
        if (!visible) return;

        boolean wasHovered = isHovered;

        // Check category hover with animation
        for (CategoryButton button : categoryButtons) {
            if (button.isHovered(mouseX, mouseY)) {
                String animKey = "category_" + button.getCategory();
                animations.put(animKey, new AnimationData(System.currentTimeMillis(), 0f, 1f, "ease-in-out"));
                hoverProgress = animations.get(animKey).getCurrentValue();
                isHovered = true;
                return;
            }
        }

        // Check module panel hover with animation
        if (selectedCategory != null) {
            List<ModulePanel> panels = modulePanels.get(selectedCategory.getCategory());
            if (panels != null) {
                for (ModulePanel panel : panels) {
                    panel.onMouseMove(mouseX, mouseY);
                    if (panel.isHovered()) {
                        String animKey = "panel_" + panel.getModule().getName();
                        animations.put(animKey, new AnimationData(System.currentTimeMillis(), 0f, 1f, "ease-in-out"));
                        hoverProgress = animations.get(animKey).getCurrentValue();
                        isHovered = true;
                        return;
                    }
                }
            }
        }

        // Decay animations that are no longer hovered
        if (!isHovered && wasHovered) {
            // Fade out all active animations
            animations.entrySet().removeIf(entry -> {
                long elapsed = System.currentTimeMillis() - entry.getValue().startTime;
                if (elapsed > ANIMATION_DURATION) {
                    return true; // Remove expired animation
                }
                // Gradually decay
                float current = entry.getValue().getCurrentValue();
                if (current > 0) {
                    // Slowly decay to 0
                    return false;
                }
                return true;
            });
            hoverProgress = 0;
        }
    }

    private float calculateHoverProgress(CategoryButton button, double mouseX, double mouseY) {
        // Calculate progress based on distance from button bounds
        int buttonX = button.getX();
        int buttonY = button.getY();
        int buttonWidth = button.getWidth();
        int buttonHeight = button.getHeight();

        float dx = (float) mouseX - buttonX;
        float dy = (float) mouseY - buttonY;

        if (dx >= 0 && dx <= buttonWidth && dy >= 0 && dy <= buttonHeight) {
            return 1.0f; // Fully hovered
        }
        return 0.0f;
    }

    public void onKeyPress(int keyCode) {
        if (!visible) return;

        if (searchField != null) {
            searchField.onKeyPress(keyCode);
        }

        // Toggle with keybind
        if (keyCode == GLFW.GLFW_KEY_M) {
            toggle();
        }
    }

    public void onTick() {
        if (!visible) return;

        // Update search field
        if (searchField != null) {
            searchField.onTick();
        }

        // Update animations
        updateAnimations();
    }

    private void updateAnimations() {
        // Smooth animation updates
        if (hoverProgress > 0) {
            // Decay hover effect
            long elapsed = System.currentTimeMillis() - hoverStartTime;
            if (elapsed > 200) {
                hoverProgress = 0;
            }
        }
    }

    public void render(int mouseX, int mouseY) {
        if (!visible) return;

        // Calculate panel position with animation
        int displayX = panelX;
        int displayY = panelY;

        // Draw background panel
        renderPanelBackground(displayX, displayY);

        // Draw category sidebar
        renderCategorySidebar(displayX, displayY);

        // Draw module panels for selected category
        if (selectedCategory != null) {
            renderModulePanels(displayX, displayY);
        }

        // Draw search bar
        renderSearchBar(displayX, displayY);

        // Draw tooltip if hovering
        renderTooltip(mouseX, mouseY);
    }

    private void renderPanelBackground(int x, int y) {
        // Dark panel background with subtle gradient
        // This would use actual rendering in the real implementation
    }

    private void renderCategorySidebar(int x, int y) {
        if (categoryButtons.isEmpty()) return;

        int startX = x + 5;
        int startY = y + 5;

        for (int i = 0; i < categoryButtons.size(); i++) {
            CategoryButton button = categoryButtons.get(i);
            button.render(startX, startY + (i * 35), isSelected(button.getCategory()));
        }
    }

    private void renderModulePanels(int x, int y) {
        if (selectedCategory == null) return;

        List<ModulePanel> panels = modulePanels.get(selectedCategory.getCategory());
        if (panels == null) return;

        int startX = x + 80; // Position after sidebar
        int startY = y + 5;

        for (int i = 0; i < panels.size(); i++) {
            ModulePanel panel = panels.get(i);
            panel.render(startX, startY + (i * 35), isModulePanelEnabled(panel.getModule()));
        }
    }

    private void renderSearchBar(int x, int y) {
        // Render search bar at top
        int searchY = y + 5;
        // Search background
        // Search field
        if (searchField != null) {
            searchField.render(mouseX, mouseY, 150, 20);
        }
    }

    private void renderTooltip(int mouseX, int mouseY) {
        // Render tooltips for hovered elements
    }

    private boolean isSelected(Category category) {
        return selectedCategory != null && selectedCategory.getCategory() == category;
    }

    private boolean isModulePanelEnabled(Module module) {
        return module.isEnabled();
    }

    public void resize(int width, int height) {
        // Handle window resize
    }

    // Inner class for category buttons
    public static class CategoryButton {
        private final Category category;
        private final int x, y;
        private final int width = 100;
        private final int height = 30;
        private boolean selected;
        private String animKey;

        public CategoryButton(Category category, int x, int y) {
            this.category = category;
            this.x = x;
            this.y = y;
        }

        public Category getCategory() {
            return category;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public boolean isHovered(double mouseX, double mouseY) {
            return mouseX >= x && mouseX <= x + width &&
                   mouseY >= y && mouseY <= y + height;
        }

        public void setSelected(boolean selected) {
            this.selected = selected;
        }

        public boolean isSelected() {
            return selected;
        }

        public void onHover(double mouseX, double mouseY) {
            // Set up animation for hover
            animKey = "category_" + category;
            ClickGUI.this.animations.put(animKey, new AnimationData(System.currentTimeMillis(), 0f, 1f, "ease-in-out"));
        }

        public void onRelease() {
            // Remove animation on release
            ClickGUI.this.animations.remove("category_" + category);
        }

        public float getHoverProgress() {
            if (animKey != null && ClickGUI.this.animations.containsKey(animKey)) {
                return ClickGUI.this.animations.get(animKey).getCurrentValue();
            }
            return 0f;
        }

        public void render(int x, int y, boolean isSelected) {
            // Render category button with hover/selection effects using animations
            float progress = getHoverProgress();
            // Use progress for color transitions, scaling, etc.
            // This would use actual Minecraft rendering with the progress value
        }
    }

    // Inner class for module panels
    public static class ModulePanel {
        private final Module module;
        private final List<SettingPanel> settingPanels;
        private boolean hovered;
        private String animKey;

        public ModulePanel(Module module) {
            this.module = module;
            this.settingPanels = new ArrayList<>();
            initializeSettingPanels();
        }

        private void initializeSettingPanels() {
            Setting[] settings = module.getSettings();
            for (Setting setting : settings) {
                if (setting instanceof BooleanSetting) {
                    settingPanels.add(new SettingPanel.BooleanSetting(setting));
                } else if (setting instanceof SliderSetting) {
                    settingPanels.add(new SettingPanel.SliderSetting(setting));
                } else if (setting instanceof DropdownSetting) {
                    settingPanels.add(new SettingPanel.DropdownSetting(setting));
                } else if (setting instanceof ColorSetting) {
                    settingPanels.add(new SettingPanel.ColorSetting(setting));
                } else if (setting instanceof KeybindSetting) {
                    settingPanels.add(new SettingPanel.KeybindSetting(setting));
                } else if (setting instanceof TextInputSetting) {
                    settingPanels.add(new SettingPanel.TextInputSetting(setting));
                }
            }
        }

        public Module getModule() {
            return module;
        }

        public boolean isHovered() {
            return hovered;
        }

        public void onMousePress(double mouseX, double mouseY) {
            // Check if clicking on this panel
        }

        public void onMouseRelease(double mouseX, double mouseY) {
            // Handle release
            // Remove animation on release
            animKey = null;
        }

        public void onMouseMove(double mouseX, double mouseY) {
            // Check hover
            // Update hover state
            hovered = false; // Would need actual bounds checking
        }

        public void render(int x, int y, boolean isEnabled) {
            // Render module panel with settings
            // Use animations for background transitions, elevation, etc.
            float progress = animKey != null && ClickGUI.this.animations.containsKey(animKey)
                    ? ClickGUI.this.animations.get(animKey).getCurrentValue()
                    : 0f;
            // Use progress for background opacity, elevation, etc.
        }

        public void onTick() {
            // Update setting values
            updateSettings();

            // Update animations - naturally decay after 200ms
            animateIfActive();
        }

        private void animateIfActive() {
            // Remove expired animations
            if (animKey != null && ClickGUI.this.animations.containsKey(animKey)) {
                long elapsed = System.currentTimeMillis() - ClickGUI.this.animations.get(animKey).startTime;
                if (elapsed > AnimationData.ANIMATION_DURATION) {
                    ClickGUI.this.animations.remove(animKey);
                    animKey = null;
                }
            }
        }

        private void updateSettings() {
            // Update all setting values from module
        }
    }

    // Inner classes for setting panels
    public static class SettingPanel {
        private final Setting setting;
        private String animKey;

        public SettingPanel(Setting setting) {
            this.setting = setting;
            this.animKey = null;
        }

        public Setting getSetting() {
            return setting;
        }

        public boolean isHovered() {
            return false;
        }

        public void onMousePress(double mouseX, double mouseY) {
            // Handle click
        }

        public void onMouseRelease(double mouseX, double mouseY) {
            // Handle release
            animKey = null;
        }

        public void onMouseMove(double mouseX, double mouseY) {
            // Handle hover
        }

        public void render(int x, int y, boolean isEnabled) {
            // Render setting UI element with animation progress
            float progress = animKey != null && ClickGUI.this.animations.containsKey(animKey)
                    ? ClickGUI.this.animations.get(animKey).getCurrentValue()
                    : 0f;
            // Use progress for fade-ins, color transitions, etc.
        }

        public void onTick() {
            // Update setting
            // Naturally decay animations after 200ms
            if (animKey != null && ClickGUI.this.animations.containsKey(animKey)) {
                long elapsed = System.currentTimeMillis() - ClickGUI.this.animations.get(animKey).startTime;
                if (elapsed > AnimationData.ANIMATION_DURATION) {
                    ClickGUI.this.animations.remove(animKey);
                    animKey = null;
                }
            }
        }
    }
}