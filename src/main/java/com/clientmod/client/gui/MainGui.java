package com.clientmod.client.gui;

import com.clientmod.modules.*;
import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import com.clientmod.client.settings.settings.ColorSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class MainGui extends Screen {
    private static final int WIDTH = 300;
    private static final int HEIGHT = 400;
    private final MinecraftClient mc;

    private final BooleanSetting motionBlurEnabled;
    private final SliderSetting<GuiMotionBlurModule.BlurType> blurType;
    private final SliderSetting<Float> blurStrength;
    private final BooleanSetting clickEffectEnabled;
    private final SliderSetting<GuiMotionBlurModule.ClickEffectType> clickEffect;
    private final ColorSetting clickColor;

    private final List<Module> modules;
    private int selectedModule;
    private boolean dragging;
    private int dragStartY;

    private int windowX;
    private int windowY;
    private int dragX;
    private int dragY;

    private static final Identifier MOD_ID = new Identifier("clientmod");

    public MainGui(MinecraftClient mc) {
        super(new Text("ClientMod v2"));
        this.mc = mc;

        // Initialize settings from GUI motion blur module
        this.motionBlurEnabled = new BooleanSetting("Motion Blur", "Enable GUI motion blur", true);
        this.blurType = new SliderSetting<>("Blur Type", "Type of blur", GuiMotionBlurModule.BlurType.MOTION,
            new String[]{"Motion", "Gaussian", "Custom"}, 0);
        this.blurStrength = new SliderSetting<Float>("Blur Strength", "Motion blur intensity", 1.0F, 5.0F, 1.0F, 0.1F);
        this.clickEffectEnabled = new BooleanSetting("Click Effect", "Enable clean clicking effect", true);
        this.clickEffect = new SliderSetting<>("Click Effect", "Click effect type", GuiMotionBlurModule.ClickEffectType.RIPPLE,
            new String[]{"None", "Ripple", "Sparkle", "Particle", "Glow"}, 0);
        this.clickColor = new ColorSetting("Click Color", "Click effect color", 0xFFFFFF);

        // Initialize modules list
        this.modules = new ArrayList<>();
        this.modules.add(new WingsModule());
        this.modules.add(new HaloModule());
        this.modules.add(new GlassModule());
        this.modules.add(new RainModule());
        this.modules.add(new JumpTilesModule());
        this.modules.add(new ChinaHatModule());
        this.modules.add(new KillEffectsModule());
        this.modules.add(new HandAppearanceModule());
        this.modules.add(new BlockHighlightModule());
        this.modules.add(new BlockPlacePopModule());
        this.modules.add(new GlowEnchantModule());
        this.modules.add(new HitEffectsModule());
        this.modules.add(new AnimatedTypingModule());
        this.modules.add(new KeyboardSoundsModule());
        this.modules.add(new ViewModelModule());
        this.modules.add(new AspectRatioModule());
        this.modules.add(new WindModule());

        this.selectedModule = 0;
        this.dragging = false;

        // Set initial window position
        this.windowX = (mc.getWindow().getScaledWidth() - WIDTH) / 2;
        this.windowY = (mc.getWindow().getScaledHeight() - HEIGHT) / 2;
    }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        // Render background with motion blur effect
        if (motionBlurEnabled.getValue()) {
            renderMotionBlurBackground(mouseX, mouseY, delta);
        } else {
            renderDefaultBackground(mouseX, mouseY);
        }

        // Render title bar
        renderTitleBar(mouseX, mouseY);

        // Render modules list
        renderModulesList(mouseX, mouseY);

        // Render footer/description
        renderFooter(mouseX, mouseY);
    }

    private void renderMotionBlurBackground(int mouseX, int mouseY, float delta) {
        // Implement motion blur background effect
        // Would use shader or partial tick rendering
        // blurStrength controls intensity 1-5x
    }

    private void renderDefaultBackground(int mouseX, int mouseY) {
        // Render simple background
        // Dark semi-transparent overlay
    }

    private void renderTitleBar(int mouseX, int mouseY) {
        // Render draggable title bar
        // With clean clicking effect
    }

    private void renderModulesList(int mouseX, int mouseY) {
        // Render scrollable list of modules
        int y = windowY + 30;
        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            boolean isEnabled = module.isEnabled();

            // Render module button
            // With clean clicking effect
            // Highlight selected module
        }
    }

    private void renderFooter(int mouseX, int mouseY) {
        // Render footer with version info
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Handle mouse clicks with clean clicking effect
        // Check if title bar was clicked (drag)
        // Check if module buttons were clicked
        // Apply click effect based on settings
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_RSHIFT) {
            toggle();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    public void toggle() {
        setVisible(!isVisible());
    }

    public void setVisible(boolean visible) {
        if (visible) {
            mc.setScreen(this);
        } else {
            mc.setScreen(null);
        }
    }

    @Override
    public void close() {
        mc.setScreen(null);
    }

    // Getters for settings
    public BooleanSetting getMotionBlurEnabled() { return motionBlurEnabled; }
    public SliderSetting<GuiMotionBlurModule.BlurType> getBlurType() { return blurType; }
    public SliderSetting<Float> getBlurStrength() { return blurStrength; }
    public BooleanSetting getClickEffectEnabled() { return clickEffectEnabled; }
    public SliderSetting<GuiMotionBlurModule.ClickEffectType> getClickEffect() { return clickEffect; }
    public ColorSetting getClickColor() { return clickColor; }
}