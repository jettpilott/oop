
package com.tanks.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class GameState {

    private final GameMap map;
    private final List<Tank> tanks;

    private final Map<Tank, TurnAction> actions =
            new HashMap<>();

    private boolean finished;
    private int currentTurn = 1;
    private int currentTankIndex = 0;

    public GameState(GameMap map, List<Tank> tanks) {

        if (map == null || tanks == null || tanks.size() < 2) {
            throw new IllegalArgumentException(
                    "Invalid game configuration");
        }

        this.map = map;
        this.tanks = new ArrayList<>(tanks);

        for (Tank tank : this.tanks) {

            if (tank == null
                    || !map.isInside(tank.getPosition())
                    || map.isBlocked(tank.getPosition())) {

                throw new IllegalArgumentException(
                        "Invalid tank position");
            }

            actions.put(tank, new TurnAction());
        }

        for (int i = 0; i < this.tanks.size(); i++) {
            for (int j = i + 1; j < this.tanks.size(); j++) {

                if (this.tanks.get(i).getPosition()
                        .equals(this.tanks.get(j).getPosition())) {

                    throw new IllegalArgumentException(
                            "Two tanks cannot occupy one cell");
                }
            }
        }

        skipDestroyedTanks();
    }

    public GameMap getMap() {
        return map;
    }

    public List<Tank> getTanks() {
        return Collections.unmodifiableList(tanks);
    }

    public boolean isFinished() {
        return finished;
    }

    public int getCurrentTurn() {
        return currentTurn;
    }

    public Tank getCurrentTank() {

        if (finished) {
            throw new IllegalStateException(
                    "Game is finished");
        }

        return tanks.get(currentTankIndex);
    }

    public TurnAction getCurrentAction() {
        return actions.get(getCurrentTank());
    }

    public boolean isCurrentTank(Tank tank) {
        return !finished && getCurrentTank() == tank;
    }

    /**
     * Завершает ход и передаёт управление
     * следующему живому танку.
     */
    public void nextTurn() {

        if (finished) {
            throw new IllegalStateException(
                    "Game is finished");
        }

        int oldIndex = currentTankIndex;

        do {
            currentTankIndex =
                    (currentTankIndex + 1) % tanks.size();

            if (currentTankIndex == 0) {
                currentTurn++;
            }

            if (tanks.get(currentTankIndex).isAlive()) {
                actions.get(tanks.get(currentTankIndex)).reset();
                return;
            }

        } while (currentTankIndex != oldIndex);

        finish();
    }

    /**
     * Пропускает уничтоженные танки при старте игры.
     */
    private void skipDestroyedTanks() {

        int checked = 0;

        while (checked < tanks.size()
                && !tanks.get(currentTankIndex).isAlive()) {

            currentTankIndex =
                    (currentTankIndex + 1) % tanks.size();

            checked++;
        }
    }

    public void finish() {
        finished = true;
    }

    public Optional<Tank> getWinner() {

        List<Tank> alive = tanks.stream()
                .filter(Tank::isAlive)
                .toList();

        if (alive.size() == 1) {
            return Optional.of(alive.get(0));
        }

        return Optional.empty();
    }
}
