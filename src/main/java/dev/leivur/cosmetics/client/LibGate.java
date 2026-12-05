package dev.leivur.cosmetics.client;

import dev.leivur.cosmetics.client.gui.CosmeticsScreen;
import net.minecraft.client.Minecraft;

/** Only touched when LeivurUI is installed: keeps the screen class (and the lib) out of the main client class. */
final class LibGate {
    private LibGate() {
    }

    static void openCosmetics(Minecraft mc) {
        mc.setScreenAndShow(new CosmeticsScreen(null));
    }
}
