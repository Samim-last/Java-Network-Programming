package networkassignment.pkg6;

import java.util.Set;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class MultiClientSimulator {

    public static void main(String[] args) {

        int totalClients = 20;
        int poolSize = 5;

        AtomicInteger completedClients = new AtomicInteger(0);

        Set<Integer> activeClients =
                ConcurrentHashMap.newKeySet();

        ExecutorService pool =
                Executors.newFixedThreadPool(poolSize);

        System.out.println("===== MULTI-CLIENT TASK SIMULATOR =====");
        System.out.println("Total clients: " + totalClients);
        System.out.println("Worker threads: " + poolSize);
        System.out.println("---------------------------------------");

        // Submit client tasks
        for (int i = 1; i <= totalClients; i++) {

            pool.submit(new ClientTask(
                    i, completedClients, activeClients));
        }

        // Orderly shutdown
        pool.shutdown();

        try {

            if (!pool.awaitTermination(30, TimeUnit.SECONDS)) {

                pool.shutdownNow();
            }

        } catch (InterruptedException e) {

            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\n===== FINAL RESULTS =====");
        System.out.println("Total clients: " + totalClients);
        System.out.println("Completed clients: "
                + completedClients.get());
        System.out.println("Active clients: "
                + activeClients.size());
        System.out.println("Thread pool terminated: "
                + pool.isTerminated());
    }
}