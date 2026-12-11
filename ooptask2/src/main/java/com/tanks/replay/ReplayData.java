
package com.tanks.replay;

import java.util.List;

public record ReplayData(
        long seed,
        List<ReplayEntry> entries,
        List<ReplayStep> steps
) {
    public ReplayData {
        if (entries == null || steps == null) {
            throw new IllegalArgumentException(
                    "Replay data cannot be null"
            );
        }

        entries = List.copyOf(entries);
        steps = List.copyOf(steps);
    }
}
