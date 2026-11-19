
package com.tanks;

import com.tanks.model.*;
import com.tanks.service.TanksGame;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        GameMap map = new GameMap(10, 10);

        map.setTerrain(
                new Position(4, 4), Terrain.WALL);

        map.setTerrain(
                new Position(4, 5), Terrain.WALL);

        map.setTerrain(
                new Position(2, 2), Terrain.COVER);

        Tank tiger = new HeavyTank(
                "Tiger", new Position(1, 1));

        Tank scout = new LightTank(
                "Scout", new Position(1, 5));

        GameState state = new GameState(
                map, List.of(tiger, scout));

        TanksGame game = new TanksGame(state, 12345);

        System.out.println("===== TANKS =====");

        System.out.println(tiger);
        System.out.println(scout);

        System.out.println("\nBattle started!");

        game.move(tiger, new Position(1, 2));
        game.shoot(tiger, scout);

        System.out.println("\n===== EVENT LOG =====");

        for (GameEvent event : game.getJournal()) {
            System.out.println(
                    "Turn " + event.turn()
                            + ": " + event.description());
        }

        System.out.println("\n===== RESULT =====");

        System.out.println(tiger);
        System.out.println(scout);

        state.getWinner().ifPresentOrElse(
                winner -> System.out.println(
                        "Winner: " + winner.getName()),
                () -> System.out.println(
                        "No winner yet"));
    }
}
