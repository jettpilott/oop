package com.tanks.replay;

public class ReplayPlayer {

    private final ReplayData replay;
    private int currentStep = 0;

    public ReplayPlayer(ReplayData replay) {
        if (replay == null) {
            throw new IllegalArgumentException("Replay cannot be null");
        }
        this.replay = replay;
    }

    public boolean hasNext() {
        return currentStep < replay.steps().size() - 1;
    }

    public boolean hasPrevious() {
        return currentStep > 0;
    }

    public ReplayStep next() {
        if (hasNext()) {
            currentStep++;
        }
        return current();
    }

    public ReplayStep previous() {
        if (hasPrevious()) {
            currentStep--;
        }
        return current();
    }

    public ReplayStep current() {
        if (replay.steps().isEmpty()) {
            return null;
        }
        return replay.steps().get(currentStep);
    }

    public int getCurrentStep() {
        return currentStep;
    }

    public int getTotalSteps() {
        return replay.steps().size();
    }
}