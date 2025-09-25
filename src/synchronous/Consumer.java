package synchronous;

import java.util.concurrent.BlockingQueue;


class Consumer implements Runnable {
    private final BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int value = queue.take(); // blocks if queue is empty
                System.out.println("Consumer consumed: " + value);
                Thread.sleep(1000); // simulate processing
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer interrupted");
            Thread.currentThread().interrupt();
        }
    }
}
