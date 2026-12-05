package dev.leivur.cosmetics.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.leivur.cosmetics.client.gui.OptionsScreen;
import dev.leivur.ui.config.ModMenuSupport;
import net.fabricmc.loader.api.FabricLoader;

/** Only loaded when Mod Menu is installed. The options screen needs LeivurUI, so without it there is no config button. */
public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("leivurui")) return parent -> null;
        return ModMenuSupport.factory(OptionsScreen::create);
    }
}
