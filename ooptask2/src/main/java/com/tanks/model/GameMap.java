
package com.tanks.model;

public class GameMap {

    private final int width;
    private final int height;

    private final Terrain[][] field;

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

    public boolean isInside(Position position) {
        return position.x() >= 0
                && position.x() < width
                && position.y() >= 0
                && position.y() < height;
    }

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

    public Terrain getTerrain(Position position) {

        if (!isInside(position)) {
            throw new IllegalArgumentException(
                    "Position outside map");
        }

        return field[position.y()][position.x()];
    }

    public boolean isBlocked(Position position) {

        return !isInside(position)
                || getTerrain(position) == Terrain.WALL;
    }

    /**
     * Проверяет прямую горизонтальную
     * или вертикальную линию огня.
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

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
