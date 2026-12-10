package com.tanks;

import com.tanks.tournament.Tournament;
import com.tanks.tournament.TournamentParticipant;

public class TournamentTestDrive {

    public static void main(String[] args) {

        Tournament tournament = new Tournament();

        TournamentParticipant aggressive =
                new TournamentParticipant("Aggressive");

        TournamentParticipant defensive =
                new TournamentParticipant("Defensive");

        TournamentParticipant sniper =
                new TournamentParticipant("Sniper");

        tournament.addParticipant(aggressive);
        tournament.addParticipant(defensive);
        tournament.addParticipant(sniper);

        // Aggressive победил Defensive
        tournament.recordResult(
                aggressive, defensive, aggressive
        );

        // Sniper победил Aggressive
        tournament.recordResult(
                aggressive, sniper, sniper
        );

        // Defensive и Sniper сыграли вничью
        tournament.recordResult(
                defensive, sniper, null
        );

        tournament.showResults();
        tournament.showLeaderboard();
    }
}