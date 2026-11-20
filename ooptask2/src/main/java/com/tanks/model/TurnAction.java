
package com.tanks.model;

/**
 * Хранит информацию о действиях танка за один ход.
 */
public class TurnAction {

    private boolean moved;
    private boolean shot;

    public boolean hasMoved() {
        return moved;
    }

    public boolean hasShot() {
        return shot;
    }

    public void markMoved() {
        moved = true;
    }

    public void markShot() {
        shot = true;
    }

    public void reset() {
        moved = false;
        shot = false;
    }
}
