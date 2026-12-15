
package com.tanks.model;

/**
 * Зоны попадания с различными коэффициентами урона.
 *
 * <p>Коэффициент используется при расчёте повреждений,
 * наносимых танку.</p>
 */
public enum DamageZone {

    /** Лобовая зона с уменьшенным уроном. */
    FRONT(0.5),

    /** Боковая зона с обычным уроном. */
    SIDE(1.0),

    /** Задняя зона с повышенным уроном. */
    REAR(1.5),

    /** Зона гусениц с минимальным уроном. */
    TRACKS(0.3);

    private final double multiplier;

    /**
     * Создаёт зону попадания.
     *
     * @param multiplier коэффициент получаемого урона
     */
    DamageZone(double multiplier) {
        this.multiplier = multiplier;
    }

    /**
     * Возвращает коэффициент урона.
     *
     * @return коэффициент повреждения
     */
    public double getMultiplier() {
        return multiplier;
    }
}
