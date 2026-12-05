package dev.leivur.cosmetics;

import dev.leivur.cosmetics.config.CosmeticsConfig;
import dev.leivur.cosmetics.hat.HatCommand;
import dev.leivur.cosmetics.particles.ParticleCommand;
import dev.leivur.cosmetics.particles.ParticleManager;
import dev.leivur.cosmetics.typing.TypingService;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public class Cosmetics implements ModInitializer {
    public static final String ID = "cosmetics";
    public static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(ID);

    @Override
    public void onInitialize() {
        CosmeticsConfig.load();
        CosmeticsConfig cfg = CosmeticsConfig.get();
        if (cfg.particles) ServerLifecycleEvents.SERVER_STARTING.register(server -> ParticleManager.init());
        if (cfg.typing) TypingService.init();
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, environment) -> {
            if (cfg.hat) HatCommand.register(dispatcher);
            if (cfg.particles) ParticleCommand.register(dispatcher);
        });
    }
}
