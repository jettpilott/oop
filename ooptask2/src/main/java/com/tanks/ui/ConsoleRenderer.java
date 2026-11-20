package com.tanks.ui;

import com.tanks.model.GameEvent;
import com.tanks.model.GameState;
import com.tanks.model.Tank;

public class ConsoleRenderer {

    public void showHelp() {
        System.out.println("\n===== COMMANDS =====");
        System.out.println("move x y    - move your tank");
        System.out.println("shoot name  - shoot an enemy tank");
        System.out.println("end         - finish your turn");
        System.out.println("status      - show tank information");
        System.out.println("help        - show commands");
        System.out.println("quit        - exit the game");
    }

    public void showStatus(GameState state) {
        System.out.println("\n===== TANK STATUS =====");

        for (Tank tank : state.getTanks()) {
            System.out.println(tank);

            if (!tank.isAlive()) {
                System.out.println("  Status: DESTROYED");
            } else {
                System.out.println("  Status: ACTIVE");
            }
        }

        if (!state.isFinished()) {
            System.out.println("\nCurrent tank: "
                    + state.getCurrentTank().getName());
        }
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