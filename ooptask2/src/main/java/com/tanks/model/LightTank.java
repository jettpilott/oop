
package com.tanks.model;

/**
 * Класс лёгкого танка.
 *
 * <p>Лёгкий танк отличается высокой скоростью передвижения
 * и большим запасом боеприпасов, но имеет меньшую броню
 * и наносит меньше урона по сравнению с тяжёлым танком.</p>
 */
public class LightTank extends Tank {

    /**
     * Создаёт лёгкий танк с заданным именем и позицией.
     *
     * <p>Начальные характеристики:
     * броня — 80, боеприпасы — 15, скорость — 3.</p>
     *
     * @param name имя танка
     * @param position начальная позиция на карте
     */
    public LightTank(String name, Position position) {
        super(name, position, 80, 15, 3);
    }

    /**
     * Возвращает урон лёгкого танка.
     *
     * @return урон, равный 30
     */
    @Override
    public int getDamage() {
        return 30;
    }

    /**
     * Возвращает тип техники.
     *
     * @return строка "Light"
     */
    @Override
    public String getType() {
        return "Light";
    }
}
