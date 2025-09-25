package synchronous;
import java.util.concurrent.CountDownLatch;

class Worker extends Thread {
    private final CountDownLatch latch;
    private final String name;

    public Worker(CountDownLatch latch, String name) {
        this.latch = latch;
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " is working...");
        try {
            Thread.sleep((long) (Math.random() * 2000)); // simulate work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(name + " finished work.");
        latch.countDown(); // reduce the count
    }
}
