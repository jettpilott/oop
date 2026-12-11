
package com.tanks.replay;

import java.util.List;

public record ReplayStep(
        int turn,
        String description,
        List<TankSnapshot> tanks
) {
    public ReplayStep {
        if (turn < 1) {
            throw new IllegalArgumentException(
                    "Turn must be positive"
            );
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Description cannot be empty"
            );
        }

        if (tanks == null) {
            throw new IllegalArgumentException(
                    "Tank snapshots cannot be null"
            );
        }

        tanks = List.copyOf(tanks);
    }
}
