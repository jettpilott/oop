
package com.tanks.tournament;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TournamentParticipantTest {

    @Test
    void shouldCreateParticipant() {
        TournamentParticipant p = new TournamentParticipant("Tiger");
        assertEquals("Tiger", p.getName());
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TournamentParticipant(null)
        );
    }

    @Test
    void shouldRejectEmptyName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TournamentParticipant("")
        );
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TournamentParticipant("   ")
        );
    }

    @Test
    void shouldStartWithZeroStatistics() {
        TournamentParticipant p = new TournamentParticipant("Tiger");

        assertEquals(0, p.getWins());
        assertEquals(0, p.getLosses());
        assertEquals(0, p.getDraws());
        assertEquals(0, p.getPoints());
    }

    @Test
    void shouldRecordWin() {
        TournamentParticipant p = new TournamentParticipant("Tiger");

        p.recordWin();

        assertEquals(1, p.getWins());
        assertEquals(3, p.getPoints());
    }

    @Test
    void shouldRecordLoss() {
        TournamentParticipant p = new TournamentParticipant("Tiger");

        p.recordLoss();

        assertEquals(1, p.getLosses());
        assertEquals(0, p.getPoints());
    }

    @Test
    void shouldCalculatePointsCorrectly() {
        TournamentParticipant p = new TournamentParticipant("Tiger");

        p.recordWin();
        p.recordWin();
        p.recordDraw();
        p.recordLoss();

        assertEquals(2, p.getWins());
        assertEquals(1, p.getLosses());
        assertEquals(1, p.getDraws());
        assertEquals(7, p.getPoints());
    }
}
