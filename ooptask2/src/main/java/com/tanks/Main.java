package com.tanks;

import com.tanks.model.*;
import com.tanks.service.TanksGame;
import com.tanks.ui.ConsoleRenderer;
import com.tanks.bot.Bot;
import com.tanks.bot.AggressiveStrategy;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GameMap map = new GameMap(10, 10);

        map.setTerrain(new Position(4, 4), Terrain.WALL);
        map.setTerrain(new Position(4, 5), Terrain.WALL);
        map.setTerrain(new Position(2, 2), Terrain.COVER);

        Tank tiger = new HeavyTank(
                "Tiger",
                new Position(1, 1)
        );

        Tank scout = new LightTank(
                "Scout",
                new Position(1, 5)
        );

        GameState state = new GameState(
                map,
                List.of(tiger, scout)
        );

        TanksGame game = new TanksGame(state, 12345);

        Bot scoutBot = new Bot(scout, new AggressiveStrategy());

        ConsoleRenderer renderer = new ConsoleRenderer();

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== TANKS GAME =====");
        System.out.println("Battle started!");

        renderer.showHelp();
        renderer.showStatus(state);
        renderer.showMap(state);

        boolean running = true;

        while (running && !state.isFinished()) {

            Tank currentTank = state.getCurrentTank();

            System.out.print("\n" + currentTank.getName() + " > ");

            String commandLine = scanner.nextLine().trim();

            if (commandLine.isEmpty()) {
                continue;
            }

            String[] parts = commandLine.split("\\s+");

            String command = parts[0].toLowerCase();

            try {

                switch (command) {

                    case "move" -> {

                        if (parts.length != 3) {
                            System.out.println(
                                    "Usage: move x y"
                            );
                            break;
                        }

                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);

                        game.move(
                                currentTank,
                                new Position(x, y)
                        );

                        System.out.println("Tank moved.");
                    }

                    case "shoot" -> {

                        if (parts.length != 2) {
                            System.out.println(
                                    "Usage: shoot tankName"
                            );
                            break;
                        }

                        String targetName = parts[1];

                        Tank target = state.getTanks()
                                .stream()
                                .filter(t -> t.getName()
                                        .equalsIgnoreCase(targetName))
                                .filter(t -> t != currentTank)
                                .findFirst()
                                .orElse(null);

                        if (target == null) {
                            System.out.println(
                                    "Enemy tank not found."
                            );
                            break;
                        }

                        game.shoot(currentTank, target);

                        System.out.println("Shot completed.");

                        renderer.showStatus(state);
                    }

                    case "end" -> {

                        game.endTurn();

                        if (!state.isFinished()
                                && state.isCurrentTank(scoutBot.getTank())) {

                            System.out.println("\n===== BOT TURN =====");

                            scoutBot.takeTurn(state, game);

                            renderer.showMap(state);
                            renderer.showStatus(state);
                        }

                        if (!state.isFinished()) {
                            System.out.println(
                                    "Now playing: "
                                            + state.getCurrentTank().getName()
                            );
                        }
                    }




                    case "status" -> renderer.showStatus(state);

                    case "map" -> renderer.showMap(state);

                    case "help" -> renderer.showHelp();

                    case "quit" -> {
                        running = false;
                        System.out.println("Game interrupted.");
                    }

                    default -> System.out.println(
                            "Unknown command. Type help."
                    );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Coordinates must be whole numbers."
                );

            } catch (IllegalArgumentException |
                     IllegalStateException e) {

                System.out.println(
                        "Action error: " + e.getMessage()
                );
            }
        }

        if (state.isFinished()) {
            renderer.showEvents(game.getJournal());
            renderer.showResult(state);
        }

        scanner.close();

        System.out.println("\nGame closed.");
    }
}