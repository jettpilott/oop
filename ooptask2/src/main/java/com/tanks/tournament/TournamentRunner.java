
package com.tanks.tournament;

import com.tanks.bot.AggressiveStrategy;
import com.tanks.bot.Bot;
import com.tanks.bot.BotStrategy;
import com.tanks.bot.DefensiveStrategy;
import com.tanks.bot.SniperStrategy;
import com.tanks.model.GameMap;
import com.tanks.model.GameState;
import com.tanks.model.LightTank;
import com.tanks.model.Position;
import com.tanks.model.Tank;
import com.tanks.model.Terrain;
import com.tanks.service.TanksGame;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class TournamentRunner {

    private static final int MAX_ACTIONS = 200;

    private record Competitor(
            TournamentParticipant participant,
            Supplier<BotStrategy> strategyFactory
    ) {
    }

    private List<Competitor> createCompetitors() {
        return List.of(
                new Competitor(
                        new TournamentParticipant("Aggressive"),
                        AggressiveStrategy::new
                ),
                new Competitor(
                        new TournamentParticipant("Defensive"),
                        DefensiveStrategy::new
                ),
                new Competitor(
                        new TournamentParticipant("Sniper"),
                        SniperStrategy::new
                )
        );
    }

    public Tournament runTournament(long seed) {
        List<Competitor> competitors = createCompetitors();
        Tournament tournament = new Tournament();

        for (Competitor competitor : competitors) {
            tournament.addParticipant(competitor.participant());
        }

        long matchSeed = seed;

        // Каждый участник играет с каждым другим участником.
        for (int i = 0; i < competitors.size(); i++) {

            for (int j = i + 1; j < competitors.size(); j++) {

                Competitor first = competitors.get(i);
                Competitor second = competitors.get(j);

                System.out.println(
                        "\nStarting match: "
                                + first.participant().getName()
                                + " vs "
                                + second.participant().getName()
                );

                Tank winner = playMatch(
                        first,
                        second,
                        matchSeed++
                );

                tournament.recordResult(
                        first.participant(),
                        second.participant(),
                        findWinnerParticipant(first, second, winner)
                );
            }
        }

        return tournament;
    }

    private Tank playMatch(
            Competitor first,
            Competitor second,
            long seed
    ) {

        GameMap map = createMap();

        // Для честного сравнения у обоих одинаковый тип танка.
        Tank firstTank = new LightTank(
                first.participant().getName(),
                new Position(1, 1)
        );

        Tank secondTank = new LightTank(
                second.participant().getName(),
                new Position(8, 1)
        );

        GameState state = new GameState(
                map,
                List.of(firstTank, secondTank)
        );

        TanksGame game = new TanksGame(state, seed);

        Bot firstBot = new Bot(
                firstTank,
                first.strategyFactory().get()
        );

        Bot secondBot = new Bot(
                secondTank,
                second.strategyFactory().get()
        );

        int actions = 0;

        while (!state.isFinished() && actions < MAX_ACTIONS) {

            Tank currentTank = state.getCurrentTank();

            if (currentTank == firstTank) {
                firstBot.takeTurn(state, game);

            } else if (currentTank == secondTank) {
                secondBot.takeTurn(state, game);

            } else {
                throw new IllegalStateException(
                        "Unknown tank in current turn"
                );
            }

            actions++;
        }

        // Если бой не закончился за отведённое число действий,
        // объявляем ничью.
        if (!state.isFinished()) {
            state.finish();
        }

        Optional<Tank> winner = state.getWinner();

        if (winner.isPresent()) {
            System.out.println(
                    "Winner: " + winner.get().getName()
            );
            return winner.get();
        }

        System.out.println("Match ended in a draw");
        return null;
    }

    private TournamentParticipant findWinnerParticipant(
            Competitor first,
            Competitor second,
            Tank winner
    ) {

        if (winner == null) {
            return null;
        }

        if (winner.getName().equals(
                first.participant().getName()
        )) {
            return first.participant();
        }

        if (winner.getName().equals(
                second.participant().getName()
        )) {
            return second.participant();
        }

        throw new IllegalStateException(
                "Winner does not belong to this match"
        );
    }

    private GameMap createMap() {

        GameMap map = new GameMap(10, 10);

        map.setTerrain(
                new Position(2, 2),
                Terrain.COVER
        );

        map.setTerrain(
                new Position(7, 2),
                Terrain.COVER
        );

        return map;
    }
}
