
package com.tanks.tournament;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParallelTournamentRunnerTest {

    @Test
    void shouldRunOneTournament() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        List<Tournament> results =
                runner.runParallel(1, 1, 100L);

        assertEquals(1, results.size());
    }

    @Test
    void shouldRunSeveralTournaments() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        List<Tournament> results =
                runner.runParallel(5, 3, 100L);

        assertEquals(5, results.size());
    }

    @Test
    void shouldReturnThreeParticipantsInEveryTournament() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        List<Tournament> results =
                runner.runParallel(3, 2, 200L);

        for (Tournament tournament : results) {
            assertEquals(3, tournament.getParticipants().size());
        }
    }

    @Test
    void shouldReturnThreeMatchesInEveryTournament() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        List<Tournament> results =
                runner.runParallel(3, 2, 300L);

        for (Tournament tournament : results) {
            assertEquals(3, tournament.getResults().size());
        }
    }

    @Test
    void shouldRejectZeroTournamentCount() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        assertThrows(
                IllegalArgumentException.class,
                () -> runner.runParallel(0, 2, 100L)
        );
    }

    @Test
    void shouldRejectNegativeTournamentCount() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        assertThrows(
                IllegalArgumentException.class,
                () -> runner.runParallel(-1, 2, 100L)
        );
    }

    @Test
    void shouldRejectZeroThreadCount() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        assertThrows(
                IllegalArgumentException.class,
                () -> runner.runParallel(3, 0, 100L)
        );
    }

    @Test
    void shouldRejectNegativeThreadCount() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        assertThrows(
                IllegalArgumentException.class,
                () -> runner.runParallel(3, -1, 100L)
        );
    }

    @Test
    void shouldReturnIndependentTournamentResults() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        List<Tournament> results =
                runner.runParallel(2, 2, 500L);

        assertNotSame(results.get(0), results.get(1));
    }

    @Test
    void shouldReturnImmutableResultsList() {
        ParallelTournamentRunner runner =
                new ParallelTournamentRunner();

        List<Tournament> results =
                runner.runParallel(2, 2, 600L);

        assertThrows(
                UnsupportedOperationException.class,
                () -> results.add(new Tournament())
        );
    }
}
