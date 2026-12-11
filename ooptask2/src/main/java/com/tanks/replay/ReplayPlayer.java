package com.tanks.replay;

public class ReplayPlayer {

    public void play(ReplayData replay) {
        System.out.println("=== REPLAY ===");
        System.out.println("Seed: " + replay.seed());

        if (replay.steps().isEmpty()) {
            System.out.println("Replay has no steps.");
            return;
        }

        for (ReplayStep step : replay.steps()) {
            System.out.println();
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

        System.out.println();
        System.out.println("=== END OF REPLAY ===");
    }
}