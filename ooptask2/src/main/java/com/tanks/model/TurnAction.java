
package com.tanks.model;

/**
 * Хранит информацию о действиях танка за один игровой ход.
 *
 * <p>Позволяет отслеживать, перемещался ли танк и производил ли выстрел.
 * После завершения хода состояние можно сбросить.</p>
 */
public class TurnAction {

    private boolean moved;
    private boolean shot;

    /**
     * Проверяет, перемещался ли танк в текущем ходу.
     *
     * @return true, если танк перемещался
     */
    public boolean hasMoved() {
        return moved;
    }

    /**
     * Проверяет, стрелял ли танк в текущем ходу.
     *
     * @return true, если танк стрелял
     */
    public boolean hasShot() {
        return shot;
    }

    /**
     * Отмечает, что танк переместился.
     */
    public void markMoved() {
        moved = true;
    }

    /**
     * Отмечает, что танк произвёл выстрел.
     */
    public void markShot() {
        shot = true;
    }

    /**
     * Сбрасывает информацию о действиях для нового хода.
     */
    public void reset() {
        moved = false;
        shot = false;
    }
}
