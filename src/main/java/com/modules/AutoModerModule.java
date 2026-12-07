
package com.automoder.modules;

public interface AutoModerModule {

    String getId();

    String getName();

    void onEnable();

    void onDisable();

    boolean isEnabled();
}
