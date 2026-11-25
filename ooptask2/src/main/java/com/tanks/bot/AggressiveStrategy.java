package com.tanks.bot;

import com.tanks.model.GameState;
import com.tanks.model.Tank;
import com.tanks.service.TanksGame;

public class AggressiveStrategy implements BotStrategy {

    @Override
    public void makeMove(Tank self, GameState state, TanksGame game) {

        var enemy = BotSupport.findNearestEnemy(self, state);

        if (enemy.isEmpty()) {
            return;
        }

        Tank target = enemy.get();

        // Сначала пытаемся выстрелить.
        BotSupport.tryShoot(self, target, state, game);

        // Затем стараемся приблизиться.
        if (!state.isFinished()) {
            BotSupport.moveToward(self, target, state, game);
        }
    }
}