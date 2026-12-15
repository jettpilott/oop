
package com.tanks.model;

/**
 * Событие, произошедшее во время танкового боя.
 *
 * @param turn номер игрового хода, в котором произошло событие
 * @param description текстовое описание события
 */
public record GameEvent(
        int turn,
        String description
) {}
