package com.tanks;

import com.tanks.model.*;
import com.tanks.service.TanksGame;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        GameMap map = new GameMap(10, 10);

        map.setTerrain(new Position(4, 4), Terrain.WALL);
        map.setTerrain(new Position(4, 5), Terrain.WALL);
        map.setTerrain(new Position(2, 2), Terrain.COVER);

        Tank tiger = new HeavyTank("Tiger", new Position(1, 1));
        Tank scout = new LightTank("Scout", new Position(1, 5));

        GameState state = new GameState(map, List.of(tiger, scout));
        TanksGame game = new TanksGame(state, 12345);

        System.out.println("===== TANKS =====");
        System.out.println(tiger);
        System.out.println(scout);

        System.out.println("\nBattle started!");

        // Ход 1: Tiger
        if (!state.isFinished()) {
            System.out.println("\n--- TURN 1 ---");
            System.out.println("Current tank: " + state.getCurrentTank().getName());

            game.move(tiger, new Position(1, 2));
            game.shoot(tiger, scout);

            if (!state.isFinished()) {
                game.endTurn();
            }
        }

        // Ход 2: Scout
        if (!state.isFinished()) {
            System.out.println("\n--- TURN 2 ---");
            System.out.println("Current tank: " + state.getCurrentTank().getName());

            game.move(scout, new Position(1, 4));

            if (!state.isFinished()) {
                game.endTurn();
            }
        }

        // Ход 3: Tiger
        if (!state.isFinished()) {
            System.out.println("\n--- TURN 3 ---");
            System.out.println("Current tank: " + state.getCurrentTank().getName());

            game.shoot(tiger, scout);

            if (!state.isFinished()) {
                game.endTurn();
            }
        }

        System.out.println("\n===== EVENT LOG =====");

        for (GameEvent event : game.getJournal()) {
            System.out.println("Turn " + event.turn() + ": " + event.description());
        }

        System.out.println("\n===== RESULT =====");
        System.out.println(tiger);
        System.out.println(scout);

        if (state.getWinner().isPresent()) {
            System.out.println("Winner: " + state.getWinner().get().getName());
        } else {
            System.out.println("No winner yet");
        }
    }
}