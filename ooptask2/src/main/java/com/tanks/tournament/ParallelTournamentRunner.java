
package com.tanks.tournament;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ParallelTournamentRunner {

    public List<Tournament> runParallel(
            int tournamentCount,
            int threadCount,
            long baseSeed
    ) {
        if (tournamentCount <= 0) {
            throw new IllegalArgumentException(
                    "Tournament count must be positive"
            );
        }

        if (threadCount <= 0) {
            throw new IllegalArgumentException(
                    "Thread count must be positive"
            );
        }

        ExecutorService executor =
                Executors.newFixedThreadPool(threadCount);

        try {
            List<Callable<Tournament>> tasks = new ArrayList<>();

            for (int i = 0; i < tournamentCount; i++) {
                final long seed = baseSeed + i;

                tasks.add(() -> {
                    TournamentRunner runner = new TournamentRunner();
                    return runner.runTournament(seed);
                });
            }

            List<Future<Tournament>> futures =
                    executor.invokeAll(tasks);

            List<Tournament> results = new ArrayList<>();

            for (Future<Tournament> future : futures) {
                results.add(future.get());
            }

            return List.copyOf(results);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Parallel tournaments were interrupted", e
            );

        } catch (ExecutionException e) {
            throw new IllegalStateException(
                    "Tournament execution failed", e.getCause()
            );

        } finally {
            executor.shutdown();
        }
    }
}
