
package com.tanks.tournament;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TournamentTest {

    @Test
    void shouldAddParticipant() {
        Tournament tournament = new Tournament();
        TournamentParticipant p = new TournamentParticipant("Tiger");

        tournament.addParticipant(p);

        assertEquals(1, tournament.getParticipants().size());
    }

    @Test
    void shouldRejectNullParticipant() {
        Tournament tournament = new Tournament();

        assertThrows(
                IllegalArgumentException.class,
                () -> tournament.addParticipant(null)
        );
    }

    @Test
    void shouldRejectDuplicateParticipant() {
        Tournament tournament = new Tournament();

        tournament.addParticipant(new TournamentParticipant("Tiger"));

        assertThrows(
                IllegalArgumentException.class,
                () -> tournament.addParticipant(
                        new TournamentParticipant("Tiger")
                )
        );
    }

    @Test
    void shouldRejectDuplicateIgnoringCase() {
        Tournament tournament = new Tournament();

        tournament.addParticipant(new TournamentParticipant("Tiger"));

        assertThrows(
                IllegalArgumentException.class,
                () -> tournament.addParticipant(
                        new TournamentParticipant("tiger")
                )
        );
    }

    @Test
    void shouldRecordFirstPlayerWin() {
        Tournament tournament = new Tournament();

        TournamentParticipant first = new TournamentParticipant("Tiger");
        TournamentParticipant second = new TournamentParticipant("Panther");

        tournament.addParticipant(first);
        tournament.addParticipant(second);

        tournament.recordResult(first, second, first);

        assertEquals(1, first.getWins());
        assertEquals(1, second.getLosses());
    }

    @Test
    void shouldRecordSecondPlayerWin() {
        Tournament tournament = new Tournament();

        TournamentParticipant first = new TournamentParticipant("Tiger");
        TournamentParticipant second = new TournamentParticipant("Panther");

        tournament.addParticipant(first);
        tournament.addParticipant(second);

        tournament.recordResult(first, second, second);

        assertEquals(1, second.getWins());
        assertEquals(1, first.getLosses());
    }

    @Test
    void shouldRecordDraw() {
        Tournament tournament = new Tournament();

        TournamentParticipant first = new TournamentParticipant("Tiger");
        TournamentParticipant second = new TournamentParticipant("Panther");

        tournament.addParticipant(first);
        tournament.addParticipant(second);

        tournament.recordResult(first, second, null);

        assertEquals(1, first.getDraws());
        assertEquals(1, second.getDraws());
    }

    @Test
    void shouldAddMatchResult() {
        Tournament tournament = new Tournament();

        TournamentParticipant first = new TournamentParticipant("Tiger");
        TournamentParticipant second = new TournamentParticipant("Panther");

        tournament.addParticipant(first);
        tournament.addParticipant(second);

        tournament.recordResult(first, second, first);

        assertEquals(1, tournament.getResults().size());
    }

    @Test
    void shouldRejectNullFirstPlayer() {
        Tournament tournament = new Tournament();

        TournamentParticipant second = new TournamentParticipant("Panther");
        tournament.addParticipant(second);

        assertThrows(
                IllegalArgumentException.class,
                () -> tournament.recordResult(null, second, null)
        );
    }

    @Test
    void shouldRejectSamePlayerTwice() {
        Tournament tournament = new Tournament();

        TournamentParticipant p = new TournamentParticipant("Tiger");
        tournament.addParticipant(p);

        assertThrows(
                IllegalArgumentException.class,
                () -> tournament.recordResult(p, p, p)
        );
    }

    @Test
    void shouldRejectParticipantFromAnotherTournament() {
        Tournament tournament = new Tournament();

        TournamentParticipant first = new TournamentParticipant("Tiger");
        TournamentParticipant second = new TournamentParticipant("Panther");

        tournament.addParticipant(first);

        assertThrows(
                IllegalArgumentException.class,
                () -> tournament.recordResult(first, second, first)
        );
    }

    @Test
    void shouldSortLeaderboardByPoints() {
        Tournament tournament = new Tournament();

        TournamentParticipant tiger = new TournamentParticipant("Tiger");
        TournamentParticipant panther = new TournamentParticipant("Panther");
        TournamentParticipant leopard = new TournamentParticipant("Leopard");

        tournament.addParticipant(tiger);
        tournament.addParticipant(panther);
        tournament.addParticipant(leopard);

        tournament.recordResult(tiger, panther, tiger);
        tournament.recordResult(tiger, leopard, tiger);
        tournament.recordResult(panther, leopard, panther);

        List<TournamentParticipant> leaderboard =
                tournament.getLeaderboard();

        assertEquals("Tiger", leaderboard.get(0).getName());
        assertEquals("Panther", leaderboard.get(1).getName());
        assertEquals("Leopard", leaderboard.get(2).getName());
    }
}
