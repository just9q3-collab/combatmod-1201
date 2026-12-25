package com.example.combatmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public class CombatMod implements ClientModInitializer {
    public static boolean trigger = true;
    public static int delayMs = 500;
    public static int hitboxValue = 30;
    public static float hitbox() { return hitboxValue * 0.01f; }

    private static long lastHit = 0;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
            if (!trigger) return;

            long now = System.currentTimeMillis();
            if (now - lastHit < delayMs) return;

            if (mc.player.getMainHandStack().isEmpty()) return;

            if (mc.crosshairTarget instanceof EntityHitResult res
                    && res.getEntity() instanceof LivingEntity target && target.isAlive()) {
                mc.interactionManager.attackEntity(mc.player, target);
                mc.player.swingHand(Hand.MAIN_HAND);
                lastHit = now;
            }
        });
    }
}
