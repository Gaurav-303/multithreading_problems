package threading;

class Worker extends Thread {
    @Override
    public void run() {
        System.out.println("Worker thread started...");

        try {
            for (int i = 1; i <= 10; i++) {
                // Check if thread is interrupted
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Worker thread was interrupted! Stopping work...");
                    break;
                }

                System.out.println("Working on task " + i);
                Thread.sleep(1000); // simulate long-running work
            }
        } catch (InterruptedException e) {
            System.out.println("Worker thread caught InterruptedException! Cleaning up...");
            Thread.currentThread().interrupt(); // preserve interrupt status
        }

        System.out.println("Worker thread exiting...");
    }
}