
package com.automoder.core;

import com.automoder.modules.AutoModerModule;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ModuleManager {

    private final Map<String, AutoModerModule> modules =
            new LinkedHashMap<>();

    public void register(AutoModerModule module) {
        if (module == null) {
            throw new IllegalArgumentException(
                    "Module cannot be null"
            );
        }

        String id = module.getId();

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "Module ID cannot be empty"
            );
        }

        if (modules.containsKey(id)) {
            throw new IllegalStateException(
                    "Module already registered: " + id
            );
        }

        modules.put(id, module);
    }

    public void enable(String id) {
        AutoModerModule module = modules.get(id);

        if (module != null && !module.isEnabled()) {
            module.onEnable();
        }
    }

    public void disable(String id) {
        AutoModerModule module = modules.get(id);

        if (module != null && module.isEnabled()) {
            module.onDisable();
        }
    }

    public void disableAll() {
        modules.values().forEach(module -> {
            if (module.isEnabled()) {
                module.onDisable();
            }
        });
    }

    public AutoModerModule getModule(String id) {
        return modules.get(id);
    }

    public Collection<AutoModerModule> getModules() {
        return Collections.unmodifiableCollection(
                modules.values()
        );
    }
}
