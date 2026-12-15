
package com.tanks.model;

/**
 * Игровая карта, представляющая собой двумерное поле.
 *
 * <p>Карта хранит тип поверхности каждой клетки.
 * Стены блокируют перемещение и линию огня,
 * а укрытия не препятствуют прохождению выстрела.</p>
 */
public class GameMap {

    private final int width;
    private final int height;

    private final Terrain[][] field;

    /**
     * Создаёт игровую карту заданного размера.
     *
     * @param width ширина карты
     * @param height высота карты
     * @throws IllegalArgumentException если ширина или высота не положительны
     */
    public GameMap(int width, int height) {

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Invalid map size");
        }

        this.width = width;
        this.height = height;

        field = new Terrain[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                field[y][x] = Terrain.EMPTY;
            }
        }
    }

    /**
     * Проверяет, находится ли позиция внутри границ карты.
     *
     * @param position проверяемая позиция
     * @return true, если позиция находится внутри карты
     */
    public boolean isInside(Position position) {
        return position.x() >= 0
                && position.x() < width
                && position.y() >= 0
                && position.y() < height;
    }

    /**
     * Устанавливает тип поверхности в указанной клетке.
     *
     * @param position координаты клетки
     * @param terrain тип поверхности
     * @throws IllegalArgumentException если позиция вне карты
     *                                   или тип поверхности равен null
     */
    public void setTerrain(
            Position position,
            Terrain terrain) {

        if (!isInside(position)) {
            throw new IllegalArgumentException(
                    "Position outside map");
        }

        if (terrain == null) {
            throw new IllegalArgumentException(
                    "Terrain cannot be null");
        }

        field[position.y()][position.x()] = terrain;
    }

    /**
     * Возвращает тип поверхности в указанной клетке.
     *
     * @param position координаты клетки
     * @return тип поверхности
     * @throws IllegalArgumentException если позиция вне карты
     */
    public Terrain getTerrain(Position position) {

        if (!isInside(position)) {
            throw new IllegalArgumentException(
                    "Position outside map");
        }

        return field[position.y()][position.x()];
    }

    /**
     * Проверяет, заблокирована ли указанная позиция.
     *
     * <p>Позиция считается заблокированной, если она находится
     * за пределами карты или содержит стену.</p>
     *
     * @param position проверяемая позиция
     * @return true, если позиция заблокирована
     */
    public boolean isBlocked(Position position) {

        return !isInside(position)
                || getTerrain(position) == Terrain.WALL;
    }

    /**
     * Проверяет прямую горизонтальную или вертикальную линию огня.
     *
     * <p>Выстрел невозможен, если позиции находятся вне карты,
     * совпадают, расположены не на одной горизонтали или вертикали,
     * либо между ними находится препятствие.</p>
     *
     * @param from начальная позиция
     * @param to конечная позиция
     * @return true, если линия огня свободна
     */
    public boolean isLineClear(
            Position from,
            Position to) {

        if (!isInside(from) || !isInside(to)) {
            return false;
        }

        if (from.equals(to)) {
            return false;
        }

        if (from.x() != to.x()
                && from.y() != to.y()) {
            return false;
        }

        int dx = Integer.compare(to.x(), from.x());
        int dy = Integer.compare(to.y(), from.y());

        int x = from.x() + dx;
        int y = from.y() + dy;

        while (x != to.x() || y != to.y()) {

            if (isBlocked(new Position(x, y))) {
                return false;
            }

            x += dx;
            y += dy;
        }

        return true;
    }

    /**
     * Возвращает ширину карты.
     *
     * @return ширина карты в клетках
     */
    public int getWidth() {
        return width;
    }

    /**
     * Возвращает высоту карты.
     *
     * @return высота карты в клетках
     */
    public int getHeight() {
        return height;
    }
}
