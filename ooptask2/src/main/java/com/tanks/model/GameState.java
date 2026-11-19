
package com.tanks.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class GameState {

    private final GameMap map;
    private final List<Tank> tanks;

    private boolean finished;
    private int currentTurn = 1;

    public GameState(
            GameMap map,
            List<Tank> tanks) {

        if (map == null || tanks == null
                || tanks.size() < 2) {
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

    public void nextTurn() {
        if (!finished) {
            currentTurn++;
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
