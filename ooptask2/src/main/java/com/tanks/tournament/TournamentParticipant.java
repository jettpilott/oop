
package com.tanks.tournament;

public class TournamentParticipant {

    private final String name;

    private int wins;
    private int losses;
    private int draws;

    public TournamentParticipant(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Participant name cannot be empty"
            );
        }

        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getDraws() {
        return draws;
    }

    public int getPoints() {
        return wins * 3 + draws;
    }

    public void recordWin() {
        wins++;
    }

    public void recordLoss() {
        losses++;
    }

    public void recordDraw() {
        draws++;
    }

    @Override
    public String toString() {
        return name
                + " | Wins: " + wins
                + " | Losses: " + losses
                + " | Draws: " + draws
                + " | Points: " + getPoints();
    }
}
