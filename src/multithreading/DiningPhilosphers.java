package multithreading;

import java.util.concurrent.Semaphore;

class DiningPhilosopher {

    static class Philosopher extends Thread {
        private int id;
        private Semaphore leftChopstick;
        private Semaphore rightChopstick;

        Philosopher(int id, Semaphore left, Semaphore right) {
            this.id = id;
            this.leftChopstick = left;
            this.rightChopstick = right;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    think();
                    eat();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        private void think() throws InterruptedException {
            System.out.println("Philosopher " + id + " is thinking.");
            Thread.sleep((long) (Math.random() * 1000));
        }

        private void eat() throws InterruptedException {
            // Try picking up left chopstick
            leftChopstick.acquire();
            System.out.println("Philosopher " + id + " picked up left chopstick.");

            // Try picking up right chopstick
            rightChopstick.acquire();
            System.out.println("Philosopher " + id + " picked up right chopstick.");

            // Eating
            System.out.println("Philosopher " + id + " is eating.");
            Thread.sleep((long) (Math.random() * 1000));

            // Put down chopsticks
            leftChopstick.release();
            rightChopstick.release();
            System.out.println("Philosopher " + id + " put down both chopsticks.");
        }
    }

    public static void main(String[] args) {
        int n = 5; // number of philosophers
        Philosopher[] philosophers = new Philosopher[n];
        Semaphore[] chopsticks = new Semaphore[n];

        // Initialize semaphores (one per chopstick)
        for (int i = 0; i < n; i++) {
            chopsticks[i] = new Semaphore(1); // each chopstick can be held by 1 philosopher
        }

        // Create philosophers and assign left/right chopsticks
        for (int i = 0; i < n; i++) {
            Semaphore left = chopsticks[i];
            Semaphore right = chopsticks[(i + 1) % n];

            // To avoid deadlock, last philosopher picks up right first
            if (i == n - 1) {
                philosophers[i] = new Philosopher(i, right, left);
            } else {
                philosophers[i] = new Philosopher(i, left, right);
            }

            philosophers[i].start();
        }
    }
}


