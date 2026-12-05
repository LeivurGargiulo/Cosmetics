package dev.leivur.cosmetics.client;

import dev.leivur.ui.dialog.ConfirmDialog;
import net.minecraft.client.Minecraft;

/** Only touched when LeivurUI is installed. */
final class Dialogs {
    private Dialogs() {
    }

    static void confirmReplace(Minecraft mc, Runnable onConfirm) {
        ConfirmDialog.open(mc.gui.screen(), "Replace hat?", "You are already wearing a hat. It goes back to your inventory.",
                "Replace", false, onConfirm);
    }
}
