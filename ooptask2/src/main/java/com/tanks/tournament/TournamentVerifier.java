
package com.tanks.tournament;

import java.util.List;

public class TournamentVerifier {

    public boolean verify(
            Tournament original,
            Tournament loaded
    ) {

        if (original == null || loaded == null) {
            return false;
        }

        // Проверяем количество участников.
        List<TournamentParticipant> originalPlayers =
                original.getLeaderboard();

        List<TournamentParticipant> loadedPlayers =
                loaded.getLeaderboard();

        if (originalPlayers.size() != loadedPlayers.size()) {
            return false;
        }

        // Проверяем статистику каждого участника.
        for (int i = 0; i < originalPlayers.size(); i++) {

            TournamentParticipant first = originalPlayers.get(i);
            TournamentParticipant second = loadedPlayers.get(i);

            if (!first.getName().equals(second.getName())) {
                return false;
            }

            if (first.getWins() != second.getWins()) {
                return false;
            }

            if (first.getLosses() != second.getLosses()) {
                return false;
            }

            if (first.getDraws() != second.getDraws()) {
                return false;
            }

            if (first.getPoints() != second.getPoints()) {
                return false;
            }
        }

        // Проверяем количество матчей.
        if (original.getResults().size()
                != loaded.getResults().size()) {
            return false;
        }

        // Проверяем сами результаты матчей.
        for (int i = 0; i < original.getResults().size(); i++) {

            TournamentMatchResult first =
                    original.getResults().get(i);

            TournamentMatchResult second =
                    loaded.getResults().get(i);

            if (!first.equals(second)) {
                return false;
            }
        }

        return true;
    }
}
