package com.ucemucar.plasmadrill.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlasmaStormService {

    private final PlasmaStormWorkerService workerService;

    @Async
    public void executeParallelUpdates(int threadCount, int totalUpdates) {
        log.info("Total devastation storm: {} threads for {} updates", threadCount, totalUpdates);
        runParallel(() -> workerService.updateAllTables(getUpdatesPerThread(threadCount, totalUpdates)), threadCount, totalUpdates);
    }

    @Async
    public void executeRelatedTablesUpdate(int threadCount, int totalUpdates) {
        log.info("Linked destruction storm: {} threads for {} updates", threadCount, totalUpdates);
        runParallel(() -> workerService.updateRelatedTables(getUpdatesPerThread(threadCount, totalUpdates)), threadCount, totalUpdates);
    }

    @Async
    public void executeSingleTableUpdate(int threadCount, int totalUpdates) {
        log.info("Focused annihilation storm: {} threads for {} updates", threadCount, totalUpdates);
        runParallel(() -> workerService.updateSingleTable(getUpdatesPerThread(threadCount, totalUpdates)), threadCount, totalUpdates);
    }

    private void runParallel(Runnable task, int threadCount, int totalUpdates) {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {

            futures.add(CompletableFuture.runAsync(() -> {
                task.run();
            }, executor));
        }

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        executor.shutdown();
        log.info("Storm complete! {} updates processed in parallel", totalUpdates);
    }

    private int getUpdatesPerThread(int threadCount, int totalUpdates) {
        return Math.max(1, totalUpdates / threadCount);
    }
}
