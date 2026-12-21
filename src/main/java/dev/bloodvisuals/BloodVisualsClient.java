package dev.bloodvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public final class BloodVisualsClient implements ClientModInitializer {
    private static final Settings SETTINGS = new Settings();
    private static KeyBinding menuKey;
    private static boolean wasAttackDown;
    private static int indicatorTicks;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bloodvisuals.open_settings",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.bloodvisuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new SettingsScreen(SETTINGS));
                }
            }

            if (indicatorTicks > 0) indicatorTicks--;
            if (client.player == null || client.world == null || client.currentScreen != null) {
                wasAttackDown = false;
                return;
            }

            boolean attackDown = GLFW.glfwGetMouseButton(
                    client.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT
            ) == GLFW.GLFW_PRESS;

            if (SETTINGS.enabled && attackDown && !wasAttackDown) {
                if (client.crosshairTarget instanceof EntityHitResult hit) {
                    Entity target = hit.getEntity();
                    spawnRedParticles(client, target);
                    indicatorTicks = 8;
                }
            }
            wasAttackDown = attackDown;
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!SETTINGS.enabled || client.player == null || indicatorTicks <= 0) return;
            int x = client.getWindow().getScaledWidth() / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 12;
            drawContext.drawText(client.textRenderer, "✦ HIT", x - 10, y, 0xFFFF4444, true);
        });
    }

    private static void spawnRedParticles(MinecraftClient client, Entity target) {
        if (client.world == null) return;
        Vec3d pos = target.getPos();
        float scale = SETTINGS.particleScale;
        DustParticleEffect redDust = new DustParticleEffect(new Vector3f(0.95f, 0.05f, 0.08f), scale);
        for (int i = 0; i < SETTINGS.particleCount; i++) {
            double ox = (client.world.random.nextDouble() - 0.5) * target.getWidth();
            double oy = client.world.random.nextDouble() * target.getHeight();
            double oz = (client.world.random.nextDouble() - 0.5) * target.getWidth();
            client.world.addParticle(redDust,
                    pos.x + ox, pos.y + oy, pos.z + oz,
                    (client.world.random.nextDouble() - 0.5) * 0.08,
                    0.04 + client.world.random.nextDouble() * 0.06,
                    (client.world.random.nextDouble() - 0.5) * 0.08);
        }
    }

    static final class Settings {
        boolean enabled = true;
        int particleCount = 12;
        float particleScale = 1.0f;
    }
}
