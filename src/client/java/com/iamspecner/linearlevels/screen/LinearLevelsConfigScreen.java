package com.iamspecner.linearlevels.screen;

import com.iamspecner.linearlevels.LinearLevelsConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class LinearLevelsConfigScreen {

    public static Screen create(Screen parent) {

        LinearLevelsConfig config = LinearLevelsConfig.get();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("Linear Levels Config"));

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        // Toggle
        builder.getOrCreateCategory(Component.literal("General"))
                .addEntry(entryBuilder.startBooleanToggle(
                                        Component.literal("Mod Enabled"),
                                        config.modEnabled
                                )
                                .setDefaultValue(true)
                                .setSaveConsumer(newValue -> config.modEnabled = newValue)
                                .build()
                );

        // XP slider
        builder.getOrCreateCategory(Component.literal("Progression"))
                .addEntry(entryBuilder.startIntField(
                                        Component.literal("XP Per Level"),
                                        config.xpPerLevel
                                )
                                .setMin(1)
                                .setMax(Integer.MAX_VALUE)
                                .setSaveConsumer(newValue -> config.xpPerLevel = newValue)
                                .build()
                );

        builder.setSavingRunnable(() -> {
            // optional save hook
        });

        return builder.build();
    }
}