
package com.tanks.service;

import com.tanks.model.*;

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

    private void addEvent(String description) {
        journal.add(new GameEvent(
                state.getCurrentTurn(), description));
    }

    /**
     * Перемещает танк на указанную позицию.
     */
    public void move(
            Tank tank,
            Position destination) {

        validateGame();

        if (!state.getTanks().contains(tank)
                || !tank.isAlive()) {
            throw new IllegalArgumentException(
                    "Invalid tank");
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
                                && other.getPosition().equals(destination));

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

        addEvent(tank.getName()
                + " moved from " + oldPosition
                + " to " + destination);
    }

    /**
     * Выполняет выстрел по противнику.
     */
    public void shoot(Tank shooter, Tank target) {

        validateGame();

        if (shooter == null || target == null
                || shooter == target
                || !shooter.isAlive()
                || !target.isAlive()
                || !state.getTanks().contains(shooter)
                || !state.getTanks().contains(target)) {

            throw new IllegalArgumentException(
                    "Invalid shooting target");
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

        DamageZone[] zones = DamageZone.values();

        DamageZone zone = zones[
                random.nextInt(zones.length)];

        int damage = (int) Math.round(
                shooter.getDamage()
                        * zone.getMultiplier());

        if (state.getMap().getTerrain(
                target.getPosition()) == Terrain.COVER) {

            damage = damage / 2;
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

    private void validateGame() {

        if (state.isFinished()) {
            throw new IllegalStateException(
                    "Game is finished");
        }
    }
}
