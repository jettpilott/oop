
package com.tanks.tournament;

import java.util.List;

public record TournamentData(
        List<String> participants,
        List<TournamentMatchResult> results
) {
}
