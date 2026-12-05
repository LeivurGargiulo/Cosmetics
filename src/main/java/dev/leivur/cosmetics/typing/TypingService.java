package dev.leivur.cosmetics.typing;

import dev.leivur.cosmetics.config.CosmeticsConfig;
import me.lucko.fabric.api.permissions.v0.Permissions;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.PlayerTeam;

import java.util.EnumSet;
import java.util.UUID;

/**
 * Shows a "typing" marker next to a player's name in the tab list and above their head, for every client
 * (vanilla included). Only players with the client jar can trigger it: vanilla never reports chat typing.
 * The nametag is changed with per-client team packets; the real server scoreboard is never touched.
 */
public final class TypingService {
    public static final Component MARK = Component.literal(" ✎");
    private static final TypingTimeouts STATE = new TypingTimeouts(6000);

    private TypingService() {
    }

    public static void init() {
        PayloadTypeRegistry.serverboundPlay().register(TypingPayload.TYPE, TypingPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(TypingPayload.TYPE, (payload, ctx) -> ctx.server().execute(() -> {
            ServerPlayer p = ctx.player();
            if (!CosmeticsConfig.get().typing || !Permissions.check(p, "cosmetics.typing.show", true)) return;
            if (STATE.set(p.getUUID(), payload.typing(), System.currentTimeMillis())) refresh(p);
        }));
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> STATE.set(handler.getPlayer().getUUID(), false, 0));
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (UUID id : STATE.expire(System.currentTimeMillis())) {
                ServerPlayer p = server.getPlayerList().getPlayer(id);
                if (p != null) refresh(p);
            }
        });
    }

    public static boolean isTyping(UUID id) {
        return STATE.isTyping(id);
    }

    private static void refresh(ServerPlayer p) {
        MinecraftServer server = p.level().getServer();
        boolean typing = STATE.isTyping(p.getUUID());
        server.getPlayerList().broadcastAll(new ClientboundPlayerInfoUpdatePacket(
                EnumSet.of(ClientboundPlayerInfoUpdatePacket.Action.UPDATE_DISPLAY_NAME), java.util.List.of(p)));

        PlayerTeam real = p.getTeam() instanceof PlayerTeam t ? t : null;
        String entry = p.getScoreboardName();
        if (typing) {
            PlayerTeam shown = new PlayerTeam(server.getScoreboard(), real != null ? real.getName() : tempName(p));
            if (real != null) copy(real, shown);
            shown.setPlayerSuffix(real != null ? real.getPlayerSuffix().copy().append(MARK) : MARK);
            server.getPlayerList().broadcastAll(ClientboundSetPlayerTeamPacket.createAddOrModifyPacket(shown, real == null));
            if (real == null) {
                server.getPlayerList().broadcastAll(ClientboundSetPlayerTeamPacket.createPlayerPacket(
                        shown, entry, ClientboundSetPlayerTeamPacket.Action.ADD));
            }
        } else if (real != null) {
            server.getPlayerList().broadcastAll(ClientboundSetPlayerTeamPacket.createAddOrModifyPacket(real, false));
        } else {
            PlayerTeam temp = new PlayerTeam(server.getScoreboard(), tempName(p));
            server.getPlayerList().broadcastAll(ClientboundSetPlayerTeamPacket.createRemovePacket(temp));
        }
    }

    private static String tempName(ServerPlayer p) {
        return "ct_" + p.getUUID().toString().substring(0, 8);
    }

    private static void copy(PlayerTeam from, PlayerTeam to) {
        to.setDisplayName(from.getDisplayName());
        to.setPlayerPrefix(from.getPlayerPrefix());
        to.setColor(from.getColor());
        to.setAllowFriendlyFire(from.isAllowFriendlyFire());
        to.setSeeFriendlyInvisibles(from.canSeeFriendlyInvisibles());
        to.setNameTagVisibility(from.getNameTagVisibility());
        to.setDeathMessageVisibility(from.getDeathMessageVisibility());
        to.setCollisionRule(from.getCollisionRule());
    }
}
