package com.tanks.bot;

import com.tanks.model.GameState;
import com.tanks.model.Tank;
import com.tanks.service.TanksGame;

public class Bot {

    private final Tank tank;
    private BotStrategy strategy;

    public Bot(Tank tank, BotStrategy strategy) {
        if (tank == null || strategy == null) {
            throw new IllegalArgumentException(
                    "Tank and strategy cannot be null"
            );
        }

        this.tank = tank;
        this.strategy = strategy;
    }

    public Tank getTank() {
        return tank;
    }

    public BotStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(BotStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Strategy cannot be null"
            );
        }

        this.strategy = strategy;
    }

    public void takeTurn(GameState state, TanksGame game) {
        if (state.isFinished() || !tank.isAlive()) {
            return;
        }

        if (!state.isCurrentTank(tank)) {
            throw new IllegalStateException(
                    "It is not this bot's turn"
            );
        }

        strategy.makeMove(tank, state, game);

        if (!state.isFinished()) {
            game.endTurn();
        }
    }
}