package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class AutoSoupModule extends Module {
    private final BooleanSetting enabled;
    private final BooleanSetting soupsOnly;
    private final SliderSetting<Float> healthThreshold;
    private final BooleanSetting eatWhenFull;
    private final DropdownSetting<EatMode> mode;

    public AutoSoupModule() {
        super("AutoSoup", "Automatically eats soup", Category.PLAYER, ModuleType.PLAYER);
        this.enabled = new BooleanSetting("Enabled", "Auto-soup toggle", true);
        this.soupsOnly = new BooleanSetting("Soups Only", "Only eat soup items", true);
        this.healthThreshold = new SliderSetting<Float>("Health %", "Eat when health below", 15.0F, 20.0F, 17.0F, 0.1F);
        this.eatWhenFull = new BooleanSetting("Eat When Full", "Eat even at full hunger", false);
        this.mode = new DropdownSetting<EatMode>("Mode", "Eat mode", new EatMode[]{EatMode.NORMAL, EatMode.QUICK}, 0);

        addSetting(enabled);
        addSetting(soupsOnly);
        addSetting(healthThreshold);
        addSetting(eatWhenFull);
        addSetting(mode);
    }

    public enum EatMode {
        NORMAL, QUICK
    }

    @Override
    public void onEnable() {
        // Auto-soup enabled
    }

    @Override
    public void onDisable() {
        // Stop auto-soup
    }

    @Override
    public void onUpdate() {
        if (!enabled.getValue() || mc.player == null || mc.world == null) return;

        // Check hunger and eat soup automatically
        // Would check inventory for soup items and consume them
        if (mc.player.getHungerManager().getFoodLevel() < healthThreshold.getValue()) {
            // Find soup in inventory and eat it
            for (int i = 0; i < mc.player.getInventory().size(); i++) {
                ItemStack stack = mc.player.getInventory().getStack(i);
                if (stack.isOf(Items.MUSHROOM_STEW) || stack.isOf(Items.BEETROOT_SOUP)) {
                    // Eat the soup
                    mc.player.eatFood(stack, net.minecraft.hand.Hand.MAIN_HAND);
                    break;
                }
            }
        }
    }
}