package com.tanks.replay;

import java.util.List;

public class ReplayRecorder {

    public ReplayData capture(
            long seed,
            List<ReplayStep> steps
    ) {

        if (steps == null) {
            throw new IllegalArgumentException(
                    "Steps cannot be null"
            );
        }

        return new ReplayData(
                seed,
                List.of(),
                steps
        );
    }
}