package com.toolvision;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class ToolVisionConfig {
    public boolean enabled = true;
    public boolean hideHand = true;
    public boolean flatItems = true;
    public boolean slowSwing = true;
    public int slowFactor = 7;          // 1..10
    public boolean motionBlur = true;
    public boolean doubleScreen = true;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("toolvision.json");
    private static ToolVisionConfig instance;

    public static ToolVisionConfig get() {
        if (instance == null) load();
        return instance;
    }

    public static void load() {
        try {
            if (Files.exists(PATH)) {
                instance = GSON.fromJson(Files.readString(PATH), ToolVisionConfig.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (instance == null) instance = new ToolVisionConfig();
    }

    public static void save() {
        try {
            Files.writeString(PATH, GSON.toJson(get()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
