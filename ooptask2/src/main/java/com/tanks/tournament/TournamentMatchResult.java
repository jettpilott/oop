
package com.tanks.tournament;

public record TournamentMatchResult(
        String firstPlayer,
        String secondPlayer,
        String winner,
        boolean draw
) {
}
