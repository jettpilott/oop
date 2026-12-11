
package com.tanks.replay;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReplayJsonStorage {

    private final ObjectMapper mapper;

    public ReplayJsonStorage() {
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void save(ReplayData replay, Path path)
            throws IOException {

        if (replay == null || path == null) {
            throw new IllegalArgumentException(
                    "Replay and path cannot be null"
            );
        }

        Path absolutePath = path.toAbsolutePath();
        Path parent = absolutePath.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        mapper.writeValue(absolutePath.toFile(), replay);
    }

    public ReplayData load(Path path) throws IOException {

        if (path == null || !Files.exists(path)) {
            throw new IOException(
                    "Replay file does not exist"
            );
        }

        ReplayData replay = mapper.readValue(
                path.toFile(),
                ReplayData.class
        );

        if (replay.entries() == null) {
            throw new IOException(
                    "Replay entries are missing"
            );
        }

        return replay;
    }
}
