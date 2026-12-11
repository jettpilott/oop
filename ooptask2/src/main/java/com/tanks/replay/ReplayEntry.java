
package com.tanks.replay;

public record ReplayEntry(
        int turn,
        String description
) {
    public ReplayEntry {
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
    }
}
