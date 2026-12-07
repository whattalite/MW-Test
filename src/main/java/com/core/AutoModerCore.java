
package com.automoder.core;

import com.automoder.AutoModerClient;
import com.automoder.config.ConfigManager;

public class AutoModerCore {

    private final StateManager stateManager =
            new StateManager();

    private final ModuleManager moduleManager =
            new ModuleManager();

    private final ConfigManager configManager =
            new ConfigManager();

    public void initialize() {
        AutoModerClient.LOGGER.info(
                "Initializing AutoModer Core..."
        );

        stateManager.setState(
                StateManager.State.INITIALIZING
        );

        configManager.load();

        AutoModerClient.LOGGER.info(
                "Configuration loaded."
        );

        stateManager.setState(
                StateManager.State.UNAUTHENTICATED
        );

        AutoModerClient.LOGGER.info(
                "AutoModer Core ready."
        );
    }

    public StateManager getStateManager() {
        return stateManager;
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public void shutdown() {
        moduleManager.disableAll();

        stateManager.setState(
                StateManager.State.STOPPED
        );

        configManager.save();
    }
}
