
package com.tanks.model;

/**
 * Класс тяжёлого танка.
 *
 * <p>Тяжёлый танк обладает повышенной бронёй и высоким уроном,
 * но имеет небольшую скорость передвижения.</p>
 */
public class HeavyTank extends Tank {

    /**
     * Создаёт тяжёлый танк с заданным именем и позицией.
     *
     * <p>Начальные характеристики:
     * броня — 150, боеприпасы — 10, скорость — 1.</p>
     *
     * @param name имя танка
     * @param position начальная позиция на карте
     */
    public HeavyTank(String name, Position position) {
        super(name, position, 150, 10, 1);
    }

    /**
     * Возвращает урон тяжёлого танка.
     *
     * @return урон, равный 60
     */
    @Override
    public int getDamage() {
        return 60;
    }

    /**
     * Возвращает тип техники.
     *
     * @return строка "Heavy"
     */
    @Override
    public String getType() {
        return "Heavy";
    }
}
