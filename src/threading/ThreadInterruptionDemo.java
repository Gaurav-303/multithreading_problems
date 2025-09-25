package threading;

public class ThreadInterruptionDemo {
    public static void main(String[] args) {
        Worker worker = new Worker();
        worker.start();

        try {
            Thread.sleep(3000); // Let the worker run for a while
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread requesting cancellation...");
        worker.interrupt(); // request interruption

        try {
            worker.join(); // wait for worker to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread finished.");
    }
}
