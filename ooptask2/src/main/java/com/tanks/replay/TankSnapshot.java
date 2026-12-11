
package com.tanks.replay;

public record TankSnapshot(
        String name,
        String type,
        int x,
        int y,
        int armor,
        int ammo,
        boolean alive
) {
}
