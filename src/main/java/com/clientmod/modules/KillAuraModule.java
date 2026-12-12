package com.clientmod.modules;

import com.clientmod.base.Module;
import com.clientmod.base.Category;
import com.clientmod.base.ModuleType;
import com.clientmod.client.settings.Setting;
import com.clientmod.client.settings.settings.BooleanSetting;
import com.clientmod.client.settings.settings.SliderSetting;
import com.clientmod.client.settings.settings.DropdownSetting;
import net.minecraft.entity LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.MinecraftClient;

public class KillAuraModule extends Module {
    private final BooleanSetting targetPlayers;
    private final BooleanSetting targetMobs;
    private final BooleanTarget targetType;
    private final SliderRange range;
    private final SliderSetting<Float> rangeSlider;
    private final BooleanSetting swingArm;
    private final BooleanSetting triggerOnly;
    private final DropdownSetting<Mode> mode;

    public KillAuraModule() {
        super("KillAura", "Automatically attacks nearby entities", Category.COMBAT, ModuleType.COMBAT);
        this.targetPlayers = new BooleanSetting("Target Players", "Attack other players", true);
        this.targetMobs = new BooleanSetting("Target Mobs", "Attack monsters and mobs", true);
        this.rangeSlider = new SliderSetting<Float>("Range", "Attack range", 3.0F, 6.0F, 4.0F, 0.1F);
        this.mode = new DropdownSetting<>("Mode", "Attack mode", new String[]{"Normal", "Scaffold", "Aura"}, 0);
        this.swingArm = new BooleanSetting("Swing Arm", "Swing main hand when attacking", true);
        this.triggerOnly = new BooleanSetting("Trigger Only", "Only attack when right clicking", false);

        addSetting(targetPlayers);
        addSetting(targetMobs);
        addSetting(rangeSlider);
        addSetting(mode);
        addSetting(swingArm);
        addSetting(triggerOnly);
    }

    @Override
    public void onEnable() {
        // KillAura enabled
    }

    @Override
    public void onDisable() {
        // Reset target tracking
    }

    @Override
    public void onUpdate() {
        if (!isEnabled() || mc.world == null || mc.player == null) return;

        // Find nearest valid target
        LivingEntity closestTarget = null;
        float closestRange = rangeSlider.getValue();

        for (LivingEntity entity : mc.world.getEntitiesByClass(LivingEntity.class, mc.player.getBoundingBox().expand(rangeSlider.getValue()), e -> true)) {
            if (entity == mc.player) continue;

            // Check if target type matches
            boolean isPlayer = entity instanceof PlayerEntity;
            if ((targetPlayers.getValue() && isPlayer) || (targetMobs.getValue() && !isPlayer)) {
                float distance = mc.player.squaredDistanceTo(entity);
                if (distance < closestRange) {
                    closestRange = distance;
                    closestTarget = entity;
                }
            }
        }

        // Attack target if found
        if (closestTarget != null) {
            // Simple attack logic - would need more sophisticated logic for real use
            if (mc.player.getAbilities().creativeMode || !triggerOnly.getValue()) {
                // Attack entity
                mc.player.attackEntity(closestTarget, 3.0F);
                if (swingArm.getValue()) {
                    mc.player.swingHand();
                }
            }
        }
    }
}