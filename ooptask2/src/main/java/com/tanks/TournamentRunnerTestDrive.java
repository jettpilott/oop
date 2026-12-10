
package com.tanks;

import com.tanks.tournament.Tournament;
import com.tanks.tournament.TournamentRunner;

public class TournamentRunnerTestDrive {

    public static void main(String[] args) {

        TournamentRunner runner = new TournamentRunner();

        // Seed обеспечивает воспроизводимость случайных событий.
        Tournament tournament = runner.runTournament(12345L);

        tournament.showResults();
        tournament.showLeaderboard();
    }
}
