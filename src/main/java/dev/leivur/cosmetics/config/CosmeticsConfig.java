package dev.leivur.cosmetics.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.leivur.cosmetics.Cosmetics;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** config/cosmetics.json: one toggle per module plus module options. */
public final class CosmeticsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static CosmeticsConfig instance = new CosmeticsConfig();

    public boolean hat = true;
    public boolean particles = true;
    public boolean typing = true;

    /** Item ids nobody may wear with /hat (e.g. "minecraft:tnt"), unless they have cosmetics.hat.prevent.bypass. */
    public List<String> hatBlockedItems = new ArrayList<>();

    public static CosmeticsConfig get() {
        return instance;
    }

    public static Path dir() {
        return FabricLoader.getInstance().getConfigDir().resolve("cosmetics");
    }

    public static void load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("cosmetics.json");
        try {
            if (Files.exists(file)) {
                CosmeticsConfig read = GSON.fromJson(Files.readString(file), CosmeticsConfig.class);
                if (read != null) instance = read;
            }
            Files.createDirectories(file.getParent());
            Files.writeString(file, GSON.toJson(instance));
        } catch (IOException | RuntimeException e) {
            Cosmetics.LOGGER.error("Could not read {}, using defaults", file, e);
        }
        if (instance.hatBlockedItems == null) instance.hatBlockedItems = new ArrayList<>();
    }
}
