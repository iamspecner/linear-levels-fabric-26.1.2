package com.iamspecner.linearlevels;

import com.iamspecner.linearlevels.screen.LinearLevelsConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class ModMenuIntegration
        implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return LinearLevelsConfigScreen::create;
    }
}