package net.morimori0317.mus.fabric.integration;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screens.Screen;
import net.morimori0317.mus.ClothMUSConfig;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("cloth-config")) return null;
        return (ConfigScreenFactory<Screen>) ClothMUSConfig::createConfigScreen;
    }
}
