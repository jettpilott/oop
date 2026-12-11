
package com.tanks.service;

import com.tanks.model.*;
import com.tanks.replay.ReplayStep;
import com.tanks.replay.TankSnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Управляет механикой танкового боя.
 * Не содержит консольного ввода и вывода.
 */
public class TanksGame {

    private final GameState state;
    private final Random random;

    private final List<GameEvent> journal =
            new ArrayList<>();

    private final List<ReplayStep> replaySteps =
            new ArrayList<>();

    public TanksGame(GameState state, long seed) {

        if (state == null) {
            throw new IllegalArgumentException(
                    "Game state cannot be null");
        }

        this.state = state;
        this.random = new Random(seed);
    }

    public GameState getState() {
        return state;
    }

    public List<GameEvent> getJournal() {
        return Collections.unmodifiableList(journal);
    }

    public List<ReplayStep> getReplaySteps() {
        return List.copyOf(replaySteps);
    }

    /**
     * Записывает событие и состояние всех танков.
     */
    private void addEvent(String description) {

        int turn = state.getCurrentTurn();

        journal.add(new GameEvent(turn, description));

        List<TankSnapshot> snapshots = state.getTanks()
                .stream()
                .map(tank -> new TankSnapshot(
                        tank.getName(),
                        tank.getType(),
                        tank.getPosition().x(),
                        tank.getPosition().y(),
                        tank.getArmor(),
                        tank.getAmmo(),
                        tank.isAlive()
                ))
                .toList();

        replaySteps.add(
                new ReplayStep(
                        turn,
                        description,
                        snapshots
                )
        );
    }

    private void validateGame() {

        if (state.isFinished()) {
            throw new IllegalStateException(
                    "Game is finished");
        }
    }

    private void validateCurrentTank(Tank tank) {

        if (tank == null
                || !state.isCurrentTank(tank)) {

            throw new IllegalArgumentException(
                    "It is not this tank's turn");
        }
    }

    /**
     * Перемещает текущий танк.
     */
    public void move(Tank tank, Position destination) {

        validateGame();
        validateCurrentTank(tank);

        if (!tank.isAlive()) {
            throw new IllegalArgumentException(
                    "Tank is destroyed");
        }

        TurnAction action = state.getCurrentAction();

        if (action.hasMoved()) {
            throw new IllegalStateException(
                    "Tank has already moved this turn");
        }

        if (destination == null
                || state.getMap().isBlocked(destination)) {

            throw new IllegalArgumentException(
                    "Invalid destination");
        }

        boolean occupied = state.getTanks().stream()
                .anyMatch(other ->
                        other != tank
                                && other.isAlive()
                                && other.getPosition()
                                .equals(destination));

        if (occupied) {
            throw new IllegalArgumentException(
                    "Cell is occupied");
        }

        int distance = tank.getPosition()
                .distanceTo(destination);

        if (distance == 0 || distance > tank.getSpeed()) {
            throw new IllegalArgumentException(
                    "Invalid movement distance");
        }

        Position oldPosition = tank.getPosition();

        tank.move(destination);
        action.markMoved();

        addEvent(tank.getName()
                + " moved from " + oldPosition
                + " to " + destination);
    }

    /**
     * Выполняет выстрел текущего танка.
     */
    public void shoot(Tank shooter, Tank target) {

        validateGame();
        validateCurrentTank(shooter);

        if (shooter == null || target == null
                || shooter == target
                || !shooter.isAlive()
                || !target.isAlive()
                || !state.getTanks().contains(target)) {

            throw new IllegalArgumentException(
                    "Invalid shooting target");
        }

        TurnAction action = state.getCurrentAction();

        if (action.hasShot()) {
            throw new IllegalStateException(
                    "Tank has already shot this turn");
        }

        if (shooter.getAmmo() <= 0) {
            throw new IllegalArgumentException(
                    "No ammunition");
        }

        if (!state.getMap().isLineClear(
                shooter.getPosition(),
                target.getPosition())) {

            throw new IllegalArgumentException(
                    "Line of fire is blocked");
        }

        shooter.useAmmo();
        action.markShot();

        DamageZone[] zones = DamageZone.values();

        DamageZone zone = zones[
                random.nextInt(zones.length)];

        int damage = (int) Math.round(
                shooter.getDamage()
                        * zone.getMultiplier());

        if (state.getMap().getTerrain(
                target.getPosition()) == Terrain.COVER) {

            damage /= 2;
        }

        target.takeDamage(damage);

        addEvent(shooter.getName()
                + " shot " + target.getName()
                + ". Zone: " + zone
                + ". Damage: " + damage);

        if (!target.isAlive()) {
            addEvent(target.getName() + " destroyed");
        }

        checkWinner();
    }

    /**
     * Завершает ход текущего танка.
     */
    public void endTurn() {

        validateGame();

        Tank current = state.getCurrentTank();

        addEvent(current.getName() + " ended the turn");

        state.nextTurn();

        if (!state.isFinished()) {
            addEvent("Now playing: "
                    + state.getCurrentTank().getName());
        }
    }

    private void checkWinner() {

        long alive = state.getTanks().stream()
                .filter(Tank::isAlive)
                .count();

        if (alive <= 1) {

            state.finish();

            if (alive == 1) {
                addEvent("Winner: "
                        + state.getWinner()
                        .orElseThrow()
                        .getName());
            } else {
                addEvent("Draw");
            }
        }
    }
}
