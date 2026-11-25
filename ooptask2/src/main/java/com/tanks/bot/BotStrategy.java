package com.tanks.bot;

import com.tanks.model.GameState;
import com.tanks.model.Tank;
import com.tanks.service.TanksGame;

public interface BotStrategy {

    void makeMove(Tank self, GameState state, TanksGame game);
}