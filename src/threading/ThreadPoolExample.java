package threading;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPoolExample {
    public static void main(String[] args) {
        // Create a fixed thread pool with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Cast to ThreadPoolExecutor if you want more control
        ThreadPoolExecutor pool = (ThreadPoolExecutor) executor;

        // Submit 6 tasks
        for (int i = 1; i <= 6; i++) {
            Task task = new Task("Task-" + i);
            System.out.println("Submitting: " + task);
            pool.execute(task);
        }

        // Shutdown the pool after task submission
        pool.shutdown();

        try {
            // Wait until all tasks are finished
            if (!pool.awaitTermination(60, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("All tasks completed.");
    }
}

