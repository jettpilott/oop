
package com.tanks.replay;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReplayJsonStorageTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSaveReplay() throws IOException {
        ReplayData replay = createReplay();
        Path file = tempDir.resolve("replay.json");

        new ReplayJsonStorage().save(replay, file);

        assertTrue(Files.exists(file));
    }

    @Test
    void shouldLoadSavedReplay() throws IOException {
        ReplayData replay = createReplay();
        ReplayJsonStorage storage = new ReplayJsonStorage();
        Path file = tempDir.resolve("replay.json");

        storage.save(replay, file);
        ReplayData loaded = storage.load(file);

        assertEquals(replay, loaded);
    }

    @Test
    void shouldPreserveReplaySeed() throws IOException {
        ReplayData replay = createReplay();
        ReplayJsonStorage storage = new ReplayJsonStorage();
        Path file = tempDir.resolve("replay.json");

        storage.save(replay, file);
        ReplayData loaded = storage.load(file);

        assertEquals(replay.seed(), loaded.seed());
    }

    @Test
    void shouldPreserveReplayEntries() throws IOException {
        ReplayData replay = createReplay();
        ReplayJsonStorage storage = new ReplayJsonStorage();
        Path file = tempDir.resolve("replay.json");

        storage.save(replay, file);
        ReplayData loaded = storage.load(file);

        assertEquals(replay.entries(), loaded.entries());
    }

    @Test
    void shouldPreserveReplaySteps() throws IOException {
        ReplayData replay = createReplay();
        ReplayJsonStorage storage = new ReplayJsonStorage();
        Path file = tempDir.resolve("replay.json");

        storage.save(replay, file);
        ReplayData loaded = storage.load(file);

        assertEquals(replay.steps(), loaded.steps());
    }

    @Test
    void shouldCreateParentDirectories() throws IOException {
        ReplayData replay = createReplay();
        Path file = tempDir.resolve("nested/folder/replay.json");

        new ReplayJsonStorage().save(replay, file);

        assertTrue(Files.exists(file));
    }

    @Test
    void shouldRejectNullReplay() {
        ReplayJsonStorage storage = new ReplayJsonStorage();

        assertThrows(
                IllegalArgumentException.class,
                () -> storage.save(null, tempDir.resolve("replay.json"))
        );
    }

    @Test
    void shouldRejectNullSavePath() {
        ReplayJsonStorage storage = new ReplayJsonStorage();

        assertThrows(
                IllegalArgumentException.class,
                () -> storage.save(createReplay(), null)
        );
    }

    @Test
    void shouldRejectNullLoadPath() {
        ReplayJsonStorage storage = new ReplayJsonStorage();

        assertThrows(
                IOException.class,
                () -> storage.load(null)
        );
    }

    @Test
    void shouldRejectMissingFile() {
        ReplayJsonStorage storage = new ReplayJsonStorage();

        assertThrows(
                IOException.class,
                () -> storage.load(tempDir.resolve("missing.json"))
        );
    }

    private ReplayData createReplay() {
        TankSnapshot tank = new TankSnapshot(
                "Tiger", "Heavy", 1, 1, 150, 10, true
        );

        ReplayStep step = new ReplayStep(
                1,
                "Tiger moved",
                List.of(tank)
        );

        ReplayEntry entry = new ReplayEntry(
                1,
                "Tiger moved"
        );

        return new ReplayData(
                12345L,
                List.of(entry),
                List.of(step)
        );
    }
}
