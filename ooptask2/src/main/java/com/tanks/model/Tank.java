
package com.tanks.model;

/**
 * Базовый абстрактный класс танка.
 *
 * <p>Хранит общие характеристики всех типов танков:
 * имя, позицию, броню, боезапас, скорость и состояние.
 * Конкретные виды танков определяют собственный урон
 * и тип техники.</p>
 */
public abstract class Tank {

    protected final String name;
    protected Position position;

    protected int armor;
    protected int ammo;
    protected final int speed;

    protected boolean alive = true;

    /**
     * Создаёт танк с заданными характеристиками.
     *
     * @param name название танка
     * @param position начальная позиция
     * @param armor количество брони
     * @param ammo количество боеприпасов
     * @param speed скорость передвижения
     * @throws IllegalArgumentException если параметры некорректны
     */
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

    /**
     * Возвращает базовый урон, наносимый танком.
     *
     * @return значение урона
     */
    public abstract int getDamage();

    /**
     * Возвращает тип танка.
     *
     * @return название типа техники
     */
    public abstract String getType();

    /**
     * Возвращает имя танка.
     *
     * @return имя танка
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает текущую позицию танка.
     *
     * @return координаты танка
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Возвращает текущее количество брони.
     *
     * @return оставшееся количество брони
     */
    public int getArmor() {
        return armor;
    }

    /**
     * Возвращает оставшееся количество боеприпасов.
     *
     * @return количество боеприпасов
     */
    public int getAmmo() {
        return ammo;
    }

    /**
     * Возвращает скорость передвижения танка.
     *
     * @return скорость танка
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Проверяет, остался ли танк в бою.
     *
     * @return true, если танк жив
     */
    public boolean isAlive() {
        return alive;
    }

    /**
     * Изменяет позицию танка.
     *
     * @param destination новая позиция
     */
    public void move(Position destination) {
        this.position = destination;
    }

    /**
     * Расходует один боеприпас.
     *
     * @throws IllegalStateException если боеприпасов не осталось
     */
    public void useAmmo() {
        if (ammo <= 0) {
            throw new IllegalStateException(
                    "No ammunition");
        }

        ammo--;
    }

    /**
     * Применяет полученный урон к броне танка.
     *
     * <p>Количество брони не может стать отрицательным.
     * Если броня достигает нуля, танк считается уничтоженным.</p>
     *
     * @param damage величина полученного урона
     * @throws IllegalArgumentException если урон отрицательный
     */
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

    /**
     * Возвращает текстовое представление танка
     * с его основными характеристиками.
     *
     * @return строка с информацией о танке
     */
    @Override
    public String toString() {
        return name + " (" + getType() + ")"
                + " | Armor: " + armor
                + " | Ammo: " + ammo
                + " | Position: " + position;
    }
}
