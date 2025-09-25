package synchronous;

import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierDemo {
    public static void main(String[] args) {
        int numberOfWorkers = 3;

        // Runnable action that runs once all threads reach the barrier
        Runnable barrierAction = () -> System.out.println("All workers reached the barrier. Proceeding together...");

        CyclicBarrier barrier = new CyclicBarrier(numberOfWorkers, barrierAction);

        // Start workers
        for (int i = 1; i <= numberOfWorkers; i++) {
            new Worker(barrier, "Worker-" + i).start();
        }
    }
}
