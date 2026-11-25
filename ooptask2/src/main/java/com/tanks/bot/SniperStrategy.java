package com.tanks.bot;

import com.tanks.model.GameState;
import com.tanks.model.Tank;
import com.tanks.service.TanksGame;

public class SniperStrategy implements BotStrategy {

    @Override
    public void makeMove(Tank self, GameState state, TanksGame game) {

        var enemy = BotSupport.findNearestEnemy(self, state);

        if (enemy.isEmpty()) {
            return;
        }

        Tank target = enemy.get();

        // Снайпер стреляет, если цель находится
        // на одной горизонтали или вертикали
        // и линия огня свободна.
        BotSupport.tryShoot(self, target, state, game);
    }
}