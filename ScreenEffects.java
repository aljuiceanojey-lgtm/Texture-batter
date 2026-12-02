package com.toolvision;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

import java.util.Objects;

public final class ScreenEffects {
    private static final Identifier BLUR = Identifier.of("toolvision", "blur");
    private static final Identifier DOUBLE = Identifier.of("toolvision", "double");
    private static final Identifier BOTH = Identifier.of("toolvision", "both");

    private static Identifier applied = null;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(ScreenEffects::tick);
    }

    private static void tick(MinecraftClient mc) {
        if (mc.world == null || mc.player == null) {
            applied = null; // vanilla clears effects when leaving a world
            return;
        }
        ToolVisionConfig c = ToolVisionConfig.get();
        Identifier want = null;
        if (c.enabled) {
            if (c.motionBlur && c.doubleScreen) want = BOTH;
            else if (c.motionBlur) want = BLUR;
            else if (c.doubleScreen) want = DOUBLE;
        }
        if (Objects.equals(want, applied)) return;
        try {
            if (want == null) mc.gameRenderer.clearPostProcessor();
            else mc.gameRenderer.setPostProcessor(want);
        } catch (Throwable t) {
            t.printStackTrace();
            c.motionBlur = false;
            c.doubleScreen = false;
            want = null;
        }
        applied = want;
    }
}
