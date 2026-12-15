
package com.tanks.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Хранит текущее состояние танкового боя.
 *
 * <p>Содержит игровую карту, список танков, информацию
 * об их действиях и данные о текущем ходе.
 * Управляет очередностью ходов и определяет победителя.</p>
 */
public class GameState {

    private final GameMap map;
    private final List<Tank> tanks;

    private final Map<Tank, TurnAction> actions =
            new HashMap<>();

    private boolean finished;
    private int currentTurn = 1;
    private int currentTankIndex = 0;

    /**
     * Создаёт начальное состояние игры.
     *
     * @param map игровая карта
     * @param tanks список танков, участвующих в бою
     * @throws IllegalArgumentException если карта или список
     *                                  не заданы, танков меньше двух,
     *                                  либо позиции танков некорректны
     */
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

    /**
     * Возвращает игровую карту.
     *
     * @return карта текущего боя
     */
    public GameMap getMap() {
        return map;
    }

    /**
     * Возвращает список участников боя.
     *
     * <p>Возвращаемый список нельзя изменять.</p>
     *
     * @return неизменяемый список танков
     */
    public List<Tank> getTanks() {
        return Collections.unmodifiableList(tanks);
    }

    /**
     * Проверяет, завершена ли игра.
     *
     * @return true, если бой завершён
     */
    public boolean isFinished() {
        return finished;
    }

    /**
     * Возвращает номер текущего игрового хода.
     *
     * @return номер хода
     */
    public int getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Возвращает танк, которому сейчас принадлежит ход.
     *
     * @return текущий активный танк
     * @throws IllegalStateException если игра уже завершена
     */
    public Tank getCurrentTank() {

        if (finished) {
            throw new IllegalStateException(
                    "Game is finished");
        }

        return tanks.get(currentTankIndex);
    }

    /**
     * Возвращает информацию о действиях текущего танка.
     *
     * @return действия текущего танка за ход
     * @throws IllegalStateException если игра завершена
     */
    public TurnAction getCurrentAction() {
        return actions.get(getCurrentTank());
    }

    /**
     * Проверяет, принадлежит ли ход указанному танку.
     *
     * @param tank проверяемый танк
     * @return true, если сейчас ход этого танка
     */
    public boolean isCurrentTank(Tank tank) {
        return !finished && getCurrentTank() == tank;
    }

    /**
     * Завершает текущий ход и передаёт управление
     * следующему живому танку.
     *
     * <p>При переходе к новому кругу увеличивается
     * номер игрового хода. Действия следующего танка
     * сбрасываются.</p>
     *
     * @throws IllegalStateException если игра завершена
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
     * Пропускает уничтоженные танки при создании состояния игры.
     *
     * <p>Метод используется внутри класса для определения
     * первого активного участника.</p>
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

    /**
     * Завершает игровой процесс.
     */
    public void finish() {
        finished = true;
    }

    /**
     * Определяет победителя текущего боя.
     *
     * <p>Победитель определяется только в том случае,
     * если в живых остался ровно один танк.</p>
     *
     * @return Optional с победителем или пустой Optional,
     *         если победитель пока не определён
     */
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
