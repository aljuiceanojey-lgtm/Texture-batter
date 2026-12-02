package com.toolvision;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

public class ToolVisionClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ToolVisionConfig.load();
        ScreenEffects.init();
    }

    public static boolean isTool(ItemStack s) {
        return s.isIn(ItemTags.SWORDS) || s.isIn(ItemTags.AXES) || s.isIn(ItemTags.PICKAXES);
    }
}
