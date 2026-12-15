
package com.tanks.model;

/**
 * Координаты объекта на игровом поле.
 *
 * @param x координата по горизонтали
 * @param y координата по вертикали
 */
public record Position(int x, int y) {

    /**
     * Вычисляет манхэттенское расстояние между двумя клетками.
     *
     * @param other другая позиция
     * @return сумма абсолютных разностей координат
     */
    public int distanceTo(Position other) {
        return Math.abs(x - other.x)
                + Math.abs(y - other.y);
    }
}
