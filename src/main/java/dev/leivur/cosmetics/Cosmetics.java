package dev.leivur.cosmetics;

import dev.leivur.cosmetics.config.CosmeticsConfig;
import dev.leivur.cosmetics.hat.HatCommand;
import dev.leivur.cosmetics.particles.ParticleCommand;
import dev.leivur.cosmetics.particles.ParticleManager;
import dev.leivur.cosmetics.typing.TypingService;
import dev.leivur.cosmetics.net.CatalogPayload;
import dev.leivur.cosmetics.net.TypingStatePayload;
import dev.leivur.cosmetics.particles.CatalogService;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public class Cosmetics implements ModInitializer {
    public static final String ID = "cosmetics";
    public static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(ID);

    @Override
    public void onInitialize() {
        CosmeticsConfig.load();
        PayloadTypeRegistry.clientboundPlay().register(CatalogPayload.TYPE, CatalogPayload.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(TypingStatePayload.TYPE, TypingStatePayload.CODEC);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (CosmeticsConfig.get().particles) CatalogService.send(handler.getPlayer());
        });
        CosmeticsConfig cfg = CosmeticsConfig.get();
        if (cfg.particles) ServerLifecycleEvents.SERVER_STARTING.register(server -> ParticleManager.init());
        if (cfg.typing) TypingService.init();
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, environment) -> {
            if (cfg.hat) HatCommand.register(dispatcher);
            if (cfg.particles) ParticleCommand.register(dispatcher);
        });
    }
}
