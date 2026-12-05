package dev.leivur.cosmetics.client;

import net.minecraft.client.resources.language.I18n;
import dev.leivur.ui.dialog.ConfirmDialog;
import net.minecraft.client.Minecraft;

/** Only touched when LeivurUI is installed. */
final class Dialogs {
    private Dialogs() {
    }

    static void confirmReplace(Minecraft mc, Runnable onConfirm) {
        ConfirmDialog.open(mc.gui.screen(), I18n.get("cosmetics.ui.replace_hat"), I18n.get("cosmetics.ui.you_are_already_wearing_a_hat_it_goes_ba"),
                I18n.get("cosmetics.ui.replace"), false, onConfirm);
    }
}
