
package com.automoder.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private static final Path CONFIG_PATH =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve("automoder-client.json");

    private JsonObject config;

    public void load() {
        try {
            if (Files.exists(CONFIG_PATH)) {
                String content = Files.readString(CONFIG_PATH);

                config = GSON.fromJson(
                        content,
                        JsonObject.class
                );
            }

            if (config == null) {
                config = createDefaultConfig();
                save();
            }

        } catch (Exception exception) {
            config = createDefaultConfig();

            save();

            System.err.println(
                    "[AutoModer] Failed to load config: "
                            + exception.getMessage()
            );
        }
    }

    private JsonObject createDefaultConfig() {
        JsonObject root = new JsonObject();

        JsonObject gui = new JsonObject();
        gui.addProperty("opacity", 0.75);
        gui.addProperty("scale", 0.80);
        gui.addProperty("theme", "blue");
        gui.addProperty("backgroundBlur", true);
        gui.addProperty("soundEnabled", true);

        JsonObject window = new JsonObject();
        window.addProperty("x", -1);
        window.addProperty("y", -1);

        gui.add("window", window);
        root.add("gui", gui);

        root.addProperty("language", "ru");

        return root;
    }

    public void save() {
        try {
            Files.createDirectories(
                    CONFIG_PATH.getParent()
            );

            Files.writeString(
                    CONFIG_PATH,
                    GSON.toJson(config)
            );

        } catch (IOException exception) {
            System.err.println(
                    "[AutoModer] Failed to save config: "
                            + exception.getMessage()
            );
        }
    }

    public JsonObject getConfig() {
        return config;
    }
}
