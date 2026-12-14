
package com.tanks.tournament;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class TournamentJsonStorageTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSaveTournament() throws IOException {
        Tournament tournament = createTournament();
        Path file = tempDir.resolve("tournament.json");

        new TournamentJsonStorage().save(tournament, file);

        assertTrue(Files.exists(file));
    }

    @Test
    void shouldLoadSavedTournament() throws IOException {
        Tournament tournament = createTournament();
        TournamentJsonStorage storage = new TournamentJsonStorage();
        Path file = tempDir.resolve("tournament.json");

        storage.save(tournament, file);
        Tournament loaded = storage.load(file);

        assertEquals(2, loaded.getParticipants().size());
        assertEquals(1, loaded.getResults().size());
    }

    @Test
    void shouldPreserveLeaderboardAfterLoading() throws IOException {
        Tournament tournament = createTournament();
        TournamentJsonStorage storage = new TournamentJsonStorage();
        Path file = tempDir.resolve("tournament.json");

        storage.save(tournament, file);
        Tournament loaded = storage.load(file);

        assertEquals(
                tournament.getLeaderboard().stream()
                        .map(p -> p.getName() + ":" + p.getPoints())
                        .toList(),
                loaded.getLeaderboard().stream()
                        .map(p -> p.getName() + ":" + p.getPoints())
                        .toList()
        );
    }

    @Test
    void shouldCreateParentDirectories() throws IOException {
        Tournament tournament = createTournament();
        Path file = tempDir.resolve("nested/folder/tournament.json");

        new TournamentJsonStorage().save(tournament, file);

        assertTrue(Files.exists(file));
    }

    @Test
    void shouldRejectNullTournament() {
        TournamentJsonStorage storage = new TournamentJsonStorage();

        assertThrows(
                IllegalArgumentException.class,
                () -> storage.save(null, tempDir.resolve("test.json"))
        );
    }

    @Test
    void shouldRejectNullSavePath() {
        TournamentJsonStorage storage = new TournamentJsonStorage();

        assertThrows(
                IllegalArgumentException.class,
                () -> storage.save(createTournament(), null)
        );
    }

    @Test
    void shouldRejectNullLoadPath() {
        TournamentJsonStorage storage = new TournamentJsonStorage();

        assertThrows(
                IllegalArgumentException.class,
                () -> storage.load(null)
        );
    }

    @Test
    void shouldRejectMissingFile() {
        TournamentJsonStorage storage = new TournamentJsonStorage();

        assertThrows(
                IOException.class,
                () -> storage.load(tempDir.resolve("missing.json"))
        );
    }

    private Tournament createTournament() {
        Tournament tournament = new Tournament();

        TournamentParticipant first =
                new TournamentParticipant("Aggressive");
        TournamentParticipant second =
                new TournamentParticipant("Defensive");

        tournament.addParticipant(first);
        tournament.addParticipant(second);
        tournament.recordResult(first, second, first);

        return tournament;
    }
}
