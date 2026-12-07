
package com.automoder.core;

public class StateManager {

    public enum State {
        INITIALIZING,
        UNAUTHENTICATED,
        AUTHENTICATING,
        ACTIVE,
        OFFLINE,
        BLOCKED,
        MAINTENANCE,
        STOPPED
    }

    private State currentState = State.INITIALIZING;

    public State getState() {
        return currentState;
    }

    public boolean isActive() {
        return currentState == State.ACTIVE;
    }

    public boolean isBlocked() {
        return currentState == State.BLOCKED;
    }

    public void setState(State newState) {
        if (newState == null) {
            throw new IllegalArgumentException(
                    "State cannot be null"
            );
        }

        if (currentState == State.STOPPED) {
            return;
        }

        currentState = newState;
    }

    public boolean canPerformActions() {
        return currentState == State.ACTIVE;
    }
}
