
package com.tanks.model;

/**
 * Координаты объекта на игровом поле.
 */
public record Position(int x, int y) {

    /**
     * Вычисляет расстояние между двумя клетками.
     */
    public int distanceTo(Position other) {
        return Math.abs(x - other.x)
                + Math.abs(y - other.y);
    }
}
