
package com.tanks;

import com.tanks.tournament.Tournament;
import com.tanks.tournament.TournamentJsonStorage;
import com.tanks.tournament.TournamentRunner;

import java.io.IOException;
import java.nio.file.Path;

public class TournamentRunnerTestDrive {

    public static void main(String[] args) {

        TournamentRunner runner = new TournamentRunner();

        TournamentJsonStorage storage =
                new TournamentJsonStorage();

        Path file = Path.of("tournament.json");

        try {
            // Проводим турнир.
            Tournament tournament =
                    runner.runTournament(12345L);

            tournament.showResults();
            tournament.showLeaderboard();

            // Сохраняем результаты.
            storage.save(tournament, file);

            System.out.println(
                    "\nTournament saved to: "
                            + file.toAbsolutePath()
            );

            // Загружаем результаты из JSON.
            Tournament loadedTournament =
                    storage.load(file);

            System.out.println(
                    "\n===== LOADED TOURNAMENT ====="
            );

            loadedTournament.showResults();
            loadedTournament.showLeaderboard();

        } catch (IOException e) {
            System.out.println(
                    "File error: " + e.getMessage()
            );
        }
    }
}
