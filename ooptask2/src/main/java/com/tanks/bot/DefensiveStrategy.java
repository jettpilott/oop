package com.tanks.bot;

import com.tanks.model.GameState;
import com.tanks.model.Tank;
import com.tanks.service.TanksGame;

public class DefensiveStrategy implements BotStrategy {

    @Override
    public void makeMove(Tank self, GameState state, TanksGame game) {

        var enemy = BotSupport.findNearestEnemy(self, state);

        if (enemy.isEmpty()) {
            return;
        }

        Tank target = enemy.get();

        // Используем возможность выстрела.
        BotSupport.tryShoot(self, target, state, game);

        if (!state.isFinished()) {
            // Ищем свободное укрытие.
            BotSupport.moveToCover(self, state, game);
        }
    }
}