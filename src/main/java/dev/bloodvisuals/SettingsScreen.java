package dev.bloodvisuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

final class SettingsScreen extends Screen {
    private final BloodVisualsClient.Settings settings;

    SettingsScreen(BloodVisualsClient.Settings settings) {
        super(Text.literal("Blood Visuals"));
        this.settings = settings;
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int top = height / 2 - 62;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Effects: " + (settings.enabled ? "ON" : "OFF")),
                button -> {
                    settings.enabled = !settings.enabled;
                    button.setMessage(Text.literal("Effects: " + (settings.enabled ? "ON" : "OFF")));
                }).dimensions(cx - 100, top, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Particle count: " + settings.particleCount),
                button -> {
                    settings.particleCount = settings.particleCount >= 30 ? 4 : settings.particleCount + 2;
                    button.setMessage(Text.literal("Particle count: " + settings.particleCount));
                }).dimensions(cx - 100, top + 27, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Particle size: " + String.format("%.1f", settings.particleScale)),
                button -> {
                    settings.particleScale = settings.particleScale >= 2.0f ? 0.5f : settings.particleScale + 0.25f;
                    button.setMessage(Text.literal("Particle size: " + String.format("%.1f", settings.particleScale)));
                }).dimensions(cx - 100, top + 54, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(cx - 100, top + 81, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 91, 0xFFFF5555);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Right Shift opens this menu"), width / 2, height / 2 + 52, 0xFFAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
