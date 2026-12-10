
package com.tanks.tournament;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class TournamentJsonStorage {

    private final ObjectMapper mapper;

    public TournamentJsonStorage() {
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void save(Tournament tournament, Path path)
            throws IOException {

        if (tournament == null || path == null) {
            throw new IllegalArgumentException(
                    "Tournament and path cannot be null"
            );
        }

        TournamentData data = new TournamentData(
                tournament.getParticipants().stream()
                        .map(TournamentParticipant::getName)
                        .toList(),
                tournament.getResults()
        );

        Path absolutePath = path.toAbsolutePath();
        Path parent = absolutePath.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        mapper.writeValue(absolutePath.toFile(), data);
    }

    public Tournament load(Path path) throws IOException {

        if (path == null) {
            throw new IllegalArgumentException(
                    "Path cannot be null"
            );
        }

        if (!Files.exists(path)) {
            throw new IOException(
                    "Tournament file does not exist: " + path
            );
        }

        TournamentData data = mapper.readValue(
                path.toFile(),
                TournamentData.class
        );

        if (data.participants() == null || data.results() == null) {
            throw new IOException(
                    "Invalid tournament file"
            );
        }

        Tournament tournament = new Tournament();

        Map<String, TournamentParticipant> participants =
                new HashMap<>();

        for (String name : data.participants()) {

            TournamentParticipant participant =
                    new TournamentParticipant(name);

            tournament.addParticipant(participant);
            participants.put(name, participant);
        }

        for (TournamentMatchResult result : data.results()) {

            TournamentParticipant first =
                    participants.get(result.firstPlayer());

            TournamentParticipant second =
                    participants.get(result.secondPlayer());

            if (first == null || second == null) {
                throw new IOException(
                        "Match contains unknown participant"
                );
            }

            TournamentParticipant winner = null;

            if (!result.draw()) {
                winner = participants.get(result.winner());

                if (winner == null) {
                    throw new IOException(
                            "Unknown match winner"
                    );
                }
            }

            tournament.recordResult(
                    first,
                    second,
                    winner
            );
        }

        return tournament;
    }
}
