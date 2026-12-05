package dev.leivur.cosmetics.typing.client;

import dev.leivur.cosmetics.typing.TypingPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.gui.screens.ChatScreen;

/** Tells the server when this player is typing in chat. Optional: the server works without this jar on clients. */
public class TypingClient implements ClientModInitializer {
    private static long lastSent;

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (!(screen instanceof ChatScreen)) return;
            ScreenKeyboardEvents.afterKeyPress(screen).register((s, event) -> {
                long now = System.currentTimeMillis();
                if (now - lastSent >= 2000 && ClientPlayNetworking.canSend(TypingPayload.TYPE)) {
                    lastSent = now;
                    ClientPlayNetworking.send(new TypingPayload(true));
                }
            });
            ScreenEvents.remove(screen).register(s -> {
                lastSent = 0;
                if (ClientPlayNetworking.canSend(TypingPayload.TYPE)) ClientPlayNetworking.send(new TypingPayload(false));
            });
        });
    }
}
