package com.toolvision;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class ConfigScreen extends Screen {
    private final Screen parent;

    public ConfigScreen(Screen parent) {
        super(Text.literal("ToolVision Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        ToolVisionConfig c = ToolVisionConfig.get();
        int x = width / 2 - 100;
        int y = 40;

        addToggle(x, y,       "Mod enabled",   () -> c.enabled,      v -> c.enabled = v);
        addToggle(x, y + 24,  "Hide hand",     () -> c.hideHand,     v -> c.hideHand = v);
        addToggle(x, y + 48,  "Flat 2D tools", () -> c.flatItems,    v -> c.flatItems = v);
        addToggle(x, y + 72,  "Slow swing",    () -> c.slowSwing,    v -> c.slowSwing = v);

        addDrawableChild(new SliderWidget(x, y + 96, 200, 20,
                Text.literal("Swing slowdown: " + c.slowFactor + "x"), (c.slowFactor - 1) / 9.0) {
            @Override
            protected void updateMessage() {
                setMessage(Text.literal("Swing slowdown: " + (1 + (int) Math.round(value * 9)) + "x"));
            }

            @Override
            protected void applyValue() {
                c.slowFactor = 1 + (int) Math.round(value * 9);
            }
        });

        addToggle(x, y + 120, "Motion blur",   () -> c.motionBlur,   v -> c.motionBlur = v);
        addToggle(x, y + 144, "Double screen", () -> c.doubleScreen, v -> c.doubleScreen = v);

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(x, y + 176, 200, 20).build());
    }

    private void addToggle(int x, int y, String name, BooleanSupplier get, Consumer<Boolean> set) {
        addDrawableChild(ButtonWidget.builder(label(name, get.getAsBoolean()), b -> {
            set.accept(!get.getAsBoolean());
            b.setMessage(label(name, get.getAsBoolean()));
        }).dimensions(x, y, 200, 20).build());
    }

    private Text label(String name, boolean on) {
        return Text.literal(name + ": " + (on ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 15, 0xFFFFFFFF);
    }

    @Override
    public void removed() {
        ToolVisionConfig.save();
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }
}
