package com.tanks.replay;

import java.util.Scanner;

public class ReplayController {

    public void start(ReplayData replay) {
        ReplayPlayer player = new ReplayPlayer(replay);
        Scanner scanner = new Scanner(System.in);

        if (player.getTotalSteps() == 0) {
            System.out.println("Replay is empty.");
            return;
        }

        boolean running = true;

        while (running) {
            showStep(player);

            System.out.println();
            System.out.println("Commands: n - next, p - previous, q - quit");
            System.out.print("> ");

            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "n" -> player.next();
                case "p" -> player.previous();
                case "q" -> running = false;
                default -> System.out.println("Unknown command.");
            }
        }
    }

    private void showStep(ReplayPlayer player) {
        ReplayStep step = player.current();

        System.out.println("\n=== REPLAY STEP "
                + (player.getCurrentStep() + 1)
                + "/" + player.getTotalSteps() + " ===");

        System.out.println("Turn: " + step.turn());
        System.out.println(step.description());

        for (TankSnapshot tank : step.tanks()) {
            System.out.println(
                    tank.name()
                            + " (" + tank.type() + ")"
                            + " | Position: (" + tank.x() + ", " + tank.y() + ")"
                            + " | Armor: " + tank.armor()
                            + " | Ammo: " + tank.ammo()
                            + " | Alive: " + tank.alive()
            );
        }
    }
}