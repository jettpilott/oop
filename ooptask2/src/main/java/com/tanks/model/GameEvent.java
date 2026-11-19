
package com.tanks.model;

/**
 * Событие, произошедшее во время игры.
 */
public record GameEvent(
        int turn,
        String description
) {}
