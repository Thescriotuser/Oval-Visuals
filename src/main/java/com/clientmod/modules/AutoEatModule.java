package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Food;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class AutoEatModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting onlyHungry;
    private final BooleanSetting onlyNutritious;
    private final BooleanSetting excludeBadFood;
    private final SliderSetting<Float> healthThreshold;
    private final BooleanSetting sprintCancel;
    private final DropdownSetting<Mode> mode;

    public AutoEatModule() {
        super("AutoEat", "Automatically eats food", Category.PLAYER, ModuleType.PLAYER);
        this.enabled = new BooleanSetting("Enabled", "Auto-eat toggle", true);
        this.onlyHungry = new BooleanSetting("Only Hungry", "Only eat when hunger is low", true);
        this.onlyNutritious = new BooleanSetting("Only Nutritious", "Only eat nutritious food", false);
        this.excludeBadFood = new BooleanSetting("Exclude Bad", "Exclude poisonous food", true);
        this.healthThreshold = new SliderSetting<Float>("Health %", "Minimum health to eat", 18.0F, 20.0F, 18.0F, 0.1F);
        this.sprintCancel = new BooleanSetting("Cancel Sprint", "Cancel sprinting when eating", true);
        this.mode = new DropdownSetting<>("Mode", "Eat mode", new String[]{"Normal", "Health", "Saturation"}, 0);

        addSetting(enabled);
        addSetting(onlyHungry);
        addSetting(onlyNutritious);
        addSetting(excludeBadFood);
        addSetting(healthThreshold);
        addSetting(sprintCancel);
        addSetting(mode);
    }

    @Override
    public void onEnable() {
        // Auto-eat enabled
    }

    @Override
    public void onDisable() {
        // Stop auto-eating
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null || mc.world == null) return;

        // Check if player is hungry
        if (!onlyHungry.getValue() || mc.player.getHungerManager().getFoodLevel() < 20) {
            // Find best food to eat
            ItemStack bestFood = findBestFood();

            if (bestFood != null) {
                // Eat the food
                if (mc.player.eatFood(bestFood, Hand.MAIN_HAND)) {
                    // Food eaten successfully
                }
            }
        }
    }

    private ItemStack findBestFood() {
        // Iterate through inventory to find food
        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) continue;

            Food food = Food.getFoodType(stack);
            if (food == null) continue;

            // Check if we should exclude bad food
            if (excludeBadFood.getValue() && food.isBad()) continue;

            // Check health threshold
            if (mc.player.getHealth() > healthThreshold.getValue()) {
                // Has enough health, might still eat for saturation
                if (mode.getSelectedOption().equals("Health")) {
                    return stack;
                }
            } else {
                // Low health, eat any food
                return stack;
            }
        }
        return null;
    }
}