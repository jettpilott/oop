
package com.tanks.tournament;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Tournament {

    public List<TournamentParticipant> getParticipants() {
        return List.copyOf(participants);
    }

    private final List<TournamentParticipant> participants =
            new ArrayList<>();

    private final List<TournamentMatchResult> results =
            new ArrayList<>();

    public void addParticipant(TournamentParticipant participant) {

        if (participant == null) {
            throw new IllegalArgumentException(
                    "Participant cannot be null"
            );
        }

        boolean alreadyExists = participants.stream()
                .anyMatch(p -> p.getName()
                        .equalsIgnoreCase(participant.getName()));

        if (alreadyExists) {
            throw new IllegalArgumentException(
                    "Participant already exists"
            );
        }

        participants.add(participant);
    }

    public void recordResult(
            TournamentParticipant first,
            TournamentParticipant second,
            TournamentParticipant winner
    ) {

        if (first == null || second == null || first == second) {
            throw new IllegalArgumentException(
                    "Invalid match participants"
            );
        }

        if (!participants.contains(first)
                || !participants.contains(second)) {
            throw new IllegalArgumentException(
                    "Participants must belong to this tournament"
            );
        }

        if (winner != null
                && winner != first
                && winner != second) {
            throw new IllegalArgumentException(
                    "Winner must be one of the match participants"
            );
        }

        if (winner == null) {
            first.recordDraw();
            second.recordDraw();

            results.add(new TournamentMatchResult(
                    first.getName(),
                    second.getName(),
                    null,
                    true
            ));

        } else if (winner == first) {
            first.recordWin();
            second.recordLoss();

            results.add(new TournamentMatchResult(
                    first.getName(),
                    second.getName(),
                    first.getName(),
                    false
            ));

        } else {
            second.recordWin();
            first.recordLoss();

            results.add(new TournamentMatchResult(
                    first.getName(),
                    second.getName(),
                    second.getName(),
                    false
            ));
        }
    }

    public List<TournamentParticipant> getLeaderboard() {

        return participants.stream()
                .sorted(
                        Comparator.comparingInt(
                                        TournamentParticipant::getPoints
                                ).reversed()
                                .thenComparing(
                                        Comparator.comparingInt(
                                                TournamentParticipant::getWins
                                        ).reversed()
                                )
                                .thenComparing(
                                        TournamentParticipant::getName
                                )
                )
                .toList();
    }

    public List<TournamentMatchResult> getResults() {
        return List.copyOf(results);
    }

    public void showLeaderboard() {

        System.out.println("\n===== TOURNAMENT LEADERBOARD =====");

        List<TournamentParticipant> leaderboard =
                getLeaderboard();

        for (int i = 0; i < leaderboard.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + leaderboard.get(i)
            );
        }
    }

    public void showResults() {

        System.out.println("\n===== MATCH RESULTS =====");

        for (TournamentMatchResult result : results) {

            if (result.draw()) {
                System.out.println(
                        result.firstPlayer()
                                + " vs "
                                + result.secondPlayer()
                                + " — DRAW"
                );
            } else {
                System.out.println(
                        result.firstPlayer()
                                + " vs "
                                + result.secondPlayer()
                                + " — Winner: "
                                + result.winner()
                );
            }
        }
    }
}
