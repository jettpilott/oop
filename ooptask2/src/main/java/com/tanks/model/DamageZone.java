
package com.tanks.model;

public enum DamageZone {

    FRONT(0.5),
    SIDE(1.0),
    REAR(1.5),
    TRACKS(0.3);

    private final double multiplier;

    DamageZone(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }
}
