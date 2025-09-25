package synchronous;
import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo1 {
    public static void main(String[] args) {
        int numberOfWorkers = 3;
        CountDownLatch latch = new CountDownLatch(numberOfWorkers);

        System.out.println("Main thread waiting for workers to finish...");

        // Start worker threads
        for (int i = 1; i <= numberOfWorkers; i++) {
            new Worker(latch, "Worker-" + i).start();
        }

        try {
            latch.await(); // wait until count reaches zero
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("All workers finished. Main thread proceeding...");
    }
}
