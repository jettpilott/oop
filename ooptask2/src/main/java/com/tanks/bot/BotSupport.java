package com.tanks.bot;

import com.tanks.model.*;
import com.tanks.service.TanksGame;

import java.util.Comparator;
import java.util.Optional;

public final class BotSupport {

    private BotSupport() {
    }

    public static Optional<Tank> findNearestEnemy(
            Tank self,
            GameState state
    ) {
        return state.getTanks().stream()
                .filter(t -> t != self)
                .filter(Tank::isAlive)
                .min(Comparator.comparingInt(
                        t -> self.getPosition()
                                .distanceTo(t.getPosition())
                ));
    }

    public static boolean canShoot(Tank self, Tank target,
                                   GameState state) {
        if (self.getAmmo() <= 0 || !target.isAlive()) {
            return false;
        }

        Position from = self.getPosition();
        Position to = target.getPosition();

        boolean aligned = from.x() == to.x()
                || from.y() == to.y();

        return aligned
                && !from.equals(to)
                && state.getMap().isLineClear(from, to);
    }

    public static void tryShoot(
            Tank self,
            Tank target,
            GameState state,
            TanksGame game
    ) {
        if (canShoot(self, target, state)) {
            game.shoot(self, target);
        }
    }

    public static void moveToward(
            Tank self,
            Tank target,
            GameState state,
            TanksGame game
    ) {
        Position current = self.getPosition();
        Position enemy = target.getPosition();

        Position bestPosition = null;
        int bestDistance = current.distanceTo(enemy);

        GameMap map = state.getMap();

        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                Position candidate = new Position(x, y);

                int distance = current.distanceTo(candidate);

                if (distance == 0 || distance > self.getSpeed()) {
                    continue;
                }

                if (map.isBlocked(candidate)) {
                    continue;
                }

                boolean occupied = state.getTanks().stream()
                        .anyMatch(t -> t != self
                                && t.isAlive()
                                && t.getPosition().equals(candidate));

                if (occupied) {
                    continue;
                }

                int enemyDistance = candidate.distanceTo(enemy);

                if (enemyDistance < bestDistance) {
                    bestDistance = enemyDistance;
                    bestPosition = candidate;
                }
            }
        }

        if (bestPosition != null) {
            game.move(self, bestPosition);
        }
    }

    public static void moveToCover(
            Tank self,
            GameState state,
            TanksGame game
    ) {
        Position current = self.getPosition();
        GameMap map = state.getMap();

        Position bestPosition = null;
        int bestDistance = Integer.MAX_VALUE;

        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                Position candidate = new Position(x, y);

                if (map.getTerrain(candidate) != Terrain.COVER) {
                    continue;
                }

                int distance = current.distanceTo(candidate);

                if (distance == 0 || distance > self.getSpeed()) {
                    continue;
                }

                boolean occupied = state.getTanks().stream()
                        .anyMatch(t -> t != self
                                && t.isAlive()
                                && t.getPosition().equals(candidate));

                if (!occupied && distance < bestDistance) {
                    bestDistance = distance;
                    bestPosition = candidate;
                }
            }
        }

        if (bestPosition != null) {
            game.move(self, bestPosition);
        }
    }
}