
package com.tanks.service;

import com.tanks.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TanksGameTest {

    private GameMap map;
    private LightTank first;
    private LightTank second;
    private GameState state;
    private TanksGame game;

    @BeforeEach
    void setUp() {
        map = new GameMap(10, 10);

        first = new LightTank("Tiger", new Position(1, 1));
        second = new LightTank("Panther", new Position(5, 1));

        state = new GameState(map, List.of(first, second));
        game = new TanksGame(state, 12345L);
    }

    @Test
    void shouldCreateGame() {
        assertNotNull(game);
        assertSame(state, game.getState());
    }

    @Test
    void shouldRejectNullGameState() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TanksGame(null, 123L)
        );
    }

    @Test
    void shouldMoveCurrentTank() {
        Position destination = new Position(2, 1);

        game.move(first, destination);

        assertEquals(destination, first.getPosition());
    }

    @Test
    void shouldRejectMoveToWall() {
        Position wall = new Position(2, 1);
        map.setTerrain(wall, Terrain.WALL);

        assertThrows(
                IllegalArgumentException.class,
                () -> game.move(first, wall)
        );
    }

    @Test
    void shouldRejectMoveOutsideMap() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.move(first, new Position(-1, 1))
        );
    }

    @Test
    void shouldRejectMoveToOccupiedCell() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.move(first, second.getPosition())
        );
    }

    @Test
    void shouldRejectMoveTooFar() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.move(first, new Position(5, 1))
        );
    }

    @Test
    void shouldRejectMoveToSamePosition() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.move(first, first.getPosition())
        );
    }

    @Test
    void shouldRejectMoveByWrongTank() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.move(second, new Position(6, 1))
        );
    }

    @Test
    void shouldRejectSecondMoveInSameTurn() {
        game.move(first, new Position(2, 1));

        assertThrows(
                IllegalStateException.class,
                () -> game.move(first, new Position(3, 1))
        );
    }

    @Test
    void shouldRecordMoveEvent() {
        game.move(first, new Position(2, 1));

        assertFalse(game.getJournal().isEmpty());
        assertTrue(
                game.getJournal().get(0).description().contains("moved")
        );
    }

    @Test
    void shouldCreateReplayStepAfterMove() {
        game.move(first, new Position(2, 1));

        assertEquals(1, game.getReplaySteps().size());
        assertEquals(2, game.getReplaySteps().get(0).tanks().size());
    }

    @Test
    void shouldRejectShotByWrongTank() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.shoot(second, first)
        );
    }

    @Test
    void shouldShootAndUseAmmo() {
        int initialAmmo = first.getAmmo();

        game.shoot(first, second);

        assertEquals(initialAmmo - 1, first.getAmmo());
    }

    @Test
    void shouldRejectShotThroughWall() {
        map.setTerrain(new Position(3, 1), Terrain.WALL);

        assertThrows(
                IllegalArgumentException.class,
                () -> game.shoot(first, second)
        );
    }

    @Test
    void shouldRejectShotAtSelf() {
        assertThrows(
                IllegalArgumentException.class,
                () -> game.shoot(first, first)
        );
    }

    @Test
    void shouldRejectSecondShotInSameTurn() {
        game.shoot(first, second);

        assertThrows(
                IllegalStateException.class,
                () -> game.shoot(first, second)
        );
    }

    @Test
    void shouldPassTurnToNextTank() {
        game.endTurn();

        assertSame(second, state.getCurrentTank());
    }

    @Test
    void shouldIncreaseTurnAfterAllTanksMove() {
        game.endTurn();
        game.endTurn();

        assertEquals(2, state.getCurrentTurn());
        assertSame(first, state.getCurrentTank());
    }

    @Test
    void shouldRejectActionsAfterGameFinished() {
        state.finish();

        assertThrows(
                IllegalStateException.class,
                () -> game.move(first, new Position(2, 1))
        );
    }

    @Test
    void shouldReturnUnmodifiableJournal() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> game.getJournal().clear()
        );
    }

    @Test
    void shouldReturnImmutableReplaySteps() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> game.getReplaySteps().clear()
        );
    }
}
