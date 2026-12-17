package networkassignment.pkg6;

import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class ClientTask implements Runnable {

    private final int clientId;
    private final AtomicInteger completedClients;
    private final Set<Integer> activeClients;

    public ClientTask(int clientId,
            AtomicInteger completedClients,
            Set<Integer> activeClients) {

        this.clientId = clientId;
        this.completedClients = completedClients;
        this.activeClients = activeClients;
    }

    @Override
    public void run() {

        String worker = Thread.currentThread().getName();

        activeClients.add(clientId);

        System.out.println("Client " + clientId
                + " started | Worker: " + worker);

        try {

            // Simulate client processing
            Thread.sleep(1000);

            int completed = completedClients.incrementAndGet();

            System.out.println("Client " + clientId
                    + " completed | Worker: " + worker
                    + " | Total completed: " + completed);

        } catch (InterruptedException e) {

            System.out.println("Client " + clientId
                    + " interrupted.");

            Thread.currentThread().interrupt();

        } finally {

            activeClients.remove(clientId);
        }
    }
}