
package com.tanks;

import com.tanks.tournament.Tournament;
import com.tanks.tournament.TournamentJsonStorage;
import com.tanks.tournament.TournamentRunner;
import com.tanks.tournament.TournamentVerifier;

import java.io.IOException;
import java.nio.file.Path;

public class TournamentRunnerTestDrive {

    public static void main(String[] args) {

        TournamentRunner runner = new TournamentRunner();

        TournamentJsonStorage storage =
                new TournamentJsonStorage();

        TournamentVerifier verifier =
                new TournamentVerifier();

        Path file = Path.of("tournament.json");

        try {
            // 1. Проводим турнир.
            Tournament original =
                    runner.runTournament(12345L);

            System.out.println("\n===== ORIGINAL TOURNAMENT =====");
            original.showResults();
            original.showLeaderboard();

            // 2. Сохраняем турнир.
            storage.save(original, file);

            System.out.println(
                    "\nTournament saved: "
                            + file.toAbsolutePath()
            );

            // 3. Загружаем турнир.
            Tournament loaded = storage.load(file);

            System.out.println("\n===== LOADED TOURNAMENT =====");
            loaded.showResults();
            loaded.showLeaderboard();

            // 4. Проверяем совпадение данных.
            boolean valid = verifier.verify(original, loaded);

            System.out.println("\n===== VERIFICATION =====");

            if (valid) {
                System.out.println(
                        "SUCCESS: Original and loaded tournaments match!"
                );
            } else {
                System.out.println(
                        "ERROR: Tournament data does not match!"
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "File error: " + e.getMessage()
            );

        }
    }
}
