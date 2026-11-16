
package com.tanks.model;

/**
 * Базовый класс танка.
 */
public abstract class Tank {

    protected final String name;
    protected Position position;

    protected int armor;
    protected int ammo;
    protected final int speed;

    protected boolean alive = true;

    public Tank(
            String name,
            Position position,
            int armor,
            int ammo,
            int speed) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Tank name cannot be empty");
        }

        if (position == null || armor <= 0
                || ammo < 0 || speed <= 0) {
            throw new IllegalArgumentException(
                    "Invalid tank parameters");
        }

        this.name = name;
        this.position = position;
        this.armor = armor;
        this.ammo = ammo;
        this.speed = speed;
    }

    public abstract int getDamage();

    public abstract String getType();

    public String getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public int getArmor() {
        return armor;
    }

    public int getAmmo() {
        return ammo;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isAlive() {
        return alive;
    }

    public void move(Position destination) {
        this.position = destination;
    }

    public void useAmmo() {
        if (ammo <= 0) {
            throw new IllegalStateException(
                    "No ammunition");
        }

        ammo--;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException(
                    "Damage cannot be negative");
        }

        armor = Math.max(0, armor - damage);

        if (armor == 0) {
            alive = false;
        }
    }

    @Override
    public String toString() {
        return name + " (" + getType() + ")"
                + " | Armor: " + armor
                + " | Ammo: " + ammo
                + " | Position: " + position;
    }
}
