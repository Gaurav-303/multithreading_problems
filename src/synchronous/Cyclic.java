package synchronous;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

class Cyclic extends Thread {
    private final CyclicBarrier barrier;
    private final String name;

    public Cyclic(CyclicBarrier barrier, String name) {
        this.barrier = barrier;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            System.out.println(name + " is working...");
            Thread.sleep((long) (Math.random() * 2000)); // simulate work
            System.out.println(name + " finished work, waiting at barrier...");

            barrier.await(); // wait for others

            System.out.println(name + " proceeding after barrier.");
        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
        }
    }
}