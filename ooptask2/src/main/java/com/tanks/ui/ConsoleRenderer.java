
package com.tanks.ui;

import com.tanks.model.GameEvent;
import com.tanks.model.GameState;
import com.tanks.model.GameMap;
import com.tanks.model.Position;
import com.tanks.model.Tank;
import com.tanks.model.Terrain;

public class ConsoleRenderer {

    public void showHelp() {
        System.out.println("\n===== COMMANDS =====");
        System.out.println("move x y    - move your tank");
        System.out.println("shoot name  - shoot an enemy tank");
        System.out.println("end         - finish your turn");
        System.out.println("status      - show tank information");
        System.out.println("map         - show battlefield");
        System.out.println("help        - show commands");
        System.out.println("quit        - exit the game");
    }

    public void showStatus(GameState state) {
        System.out.println("\n===== TANK STATUS =====");

        for (Tank tank : state.getTanks()) {
            System.out.println(tank);
            System.out.println("  Status: "
                    + (tank.isAlive() ? "ACTIVE" : "DESTROYED"));
        }

        if (!state.isFinished()) {
            System.out.println("\nCurrent tank: "
                    + state.getCurrentTank().getName());
        }
    }

    public void showMap(GameState state) {
        GameMap map = state.getMap();

        System.out.println("\n===== BATTLEFIELD =====");

        System.out.print("   ");
        for (int x = 0; x < map.getWidth(); x++) {
            System.out.printf("%2d ", x);
        }
        System.out.println();

        for (int y = 0; y < map.getHeight(); y++) {
            System.out.printf("%2d ", y);

            for (int x = 0; x < map.getWidth(); x++) {
                Position position = new Position(x, y);
                char symbol = '.';

                for (Tank tank : state.getTanks()) {
                    if (tank.isAlive()
                            && tank.getPosition().equals(position)) {
                        symbol = tank.getType().equalsIgnoreCase("Heavy")
                                ? 'T' : 'S';
                        break;
                    }
                }

                if (symbol == '.') {
                    Terrain terrain = map.getTerrain(position);

                    if (terrain == Terrain.WALL) {
                        symbol = '#';
                    } else if (terrain == Terrain.COVER) {
                        symbol = 'C';
                    }
                }

                System.out.printf(" %c ", symbol);
            }

            System.out.println();
        }

        System.out.println("\nLegend: T=Heavy, S=Light, #=Wall, C=Cover, .=Empty");
    }

    public void showEvents(Iterable<GameEvent> events) {
        System.out.println("\n===== EVENT LOG =====");

        for (GameEvent event : events) {
            System.out.println("Turn " + event.turn()
                    + ": " + event.description());
        }
    }

    public void showResult(GameState state) {
        System.out.println("\n===== FINAL RESULT =====");

        for (Tank tank : state.getTanks()) {
            System.out.println(tank);
        }

        if (state.getWinner().isPresent()) {
            System.out.println("\nWinner: "
                    + state.getWinner().get().getName());
        } else {
            System.out.println("\nNo winner");
        }
    }
}
