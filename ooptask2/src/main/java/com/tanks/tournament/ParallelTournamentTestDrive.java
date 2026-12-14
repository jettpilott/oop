
package com.tanks.tournament;

import java.util.List;

public class ParallelTournamentTestDrive {

    public static void main(String[] args) {

        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        int tournamentCount = 5;
        int threadCount = 3;
        long baseSeed = 1000L;

        System.out.println("Starting parallel tournaments...");

        List<Tournament> results = runner.runParallel(
                tournamentCount,
                threadCount,
                baseSeed
        );

        for (int i = 0; i < results.size(); i++) {
            System.out.println();
            System.out.println("========== TOURNAMENT "
                    + (i + 1) + " ==========");

            results.get(i).showLeaderboard();
            results.get(i).showResults();
        }

        System.out.println();
        System.out.println("All tournaments completed!");
    }
}
