package dev.leivur.cosmetics.typing.client;

import dev.leivur.cosmetics.mixin.ChatScreenAccessor;
import dev.leivur.cosmetics.typing.TypingPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;

/**
 * Tells the server whether this player is typing a chat message (non-empty text that is not a /command).
 * Optional: the server works without this jar on clients, those players just never show the marker.
 */
public class TypingClient implements ClientModInitializer {
    private static final long HEARTBEAT_MS = 2000;
    private static boolean sentTyping;
    private static long lastSent;

    /** Pure rule, unit tested: typing means non-blank text that is not a command. */
    public static boolean isTyping(String text) {
        return text != null && !text.isBlank() && !text.startsWith("/");
    }

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(TypingClient::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> sentTyping = false);
    }

    private static void tick(Minecraft mc) {
        boolean typing = mc.gui.screen() instanceof ChatScreen chat
                && isTyping(((ChatScreenAccessor) chat).cosmetics$input().getValue());
        long now = System.currentTimeMillis();
        if (typing && (!sentTyping || now - lastSent >= HEARTBEAT_MS)) {
            send(true, now);
        } else if (!typing && sentTyping) {
            send(false, now);
        }
    }

    private static void send(boolean typing, long now) {
        if (mcConnected()) {
            ClientPlayNetworking.send(new TypingPayload(typing));
            lastSent = now;
        }
        sentTyping = typing;
    }

    private static boolean mcConnected() {
        return ClientPlayNetworking.canSend(TypingPayload.TYPE);
    }
}
