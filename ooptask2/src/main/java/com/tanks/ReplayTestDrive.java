
package com.tanks;

import com.tanks.model.GameMap;
import com.tanks.model.GameState;
import com.tanks.model.HeavyTank;
import com.tanks.model.Position;
import com.tanks.model.Tank;
import com.tanks.replay.ReplayData;
import com.tanks.replay.ReplayJsonStorage;
import com.tanks.replay.ReplayRecorder;
import com.tanks.replay.ReplayController;
import com.tanks.service.TanksGame;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class ReplayTestDrive {

    public static void main(String[] args) {

        long seed = 12345L;

        GameMap map = new GameMap(5, 5);

        Tank tiger = new HeavyTank(
                "Tiger",
                new Position(1, 1)
        );

        Tank panther = new HeavyTank(
                "Panther",
                new Position(3, 1)
        );

        GameState state = new GameState(
                map,
                List.of(tiger, panther)
        );

        TanksGame game = new TanksGame(state, seed);

        game.shoot(tiger, panther);
        game.endTurn();

        game.shoot(panther, tiger);

        ReplayRecorder recorder = new ReplayRecorder();

        ReplayData replay = recorder.capture(
                seed,
                game.getReplaySteps()
        );

        ReplayJsonStorage storage = new ReplayJsonStorage();

        Path file = Path.of("replay.json");

        try {
            storage.save(replay, file);

            System.out.println(
                    "Replay saved: " + file.toAbsolutePath()
            );

            ReplayData loaded = storage.load(file);

            ReplayController controller = new ReplayController();
            controller.start(loaded);

        } catch (IOException e) {
            System.out.println(
                    "Replay file error: " + e.getMessage()
            );
        }
    }
}
