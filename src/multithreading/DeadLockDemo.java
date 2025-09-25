package multithreading;
public class DeadLockDemo {
    public static void main(String[] args) {
        final Resource resourceA = new Resource("ResourceA");
        final Resource resourceB = new Resource("ResourceB");

        // Thread 1 tries to lock A then B
        Thread t1 = new Thread(() -> {
            synchronized (resourceA) {
                System.out.println("Thread 1: locked " + resourceA.getName());
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (resourceB) {
                    System.out.println("Thread 1: locked " + resourceB.getName());
                }
            }
        });

        // Thread 2 tries to lock B then A
        Thread t2 = new Thread(() -> {
            synchronized (resourceB) {
                System.out.println("Thread 2: locked " + resourceB.getName());
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (resourceA) {
                    System.out.println("Thread 2: locked " + resourceA.getName());
                }
            }
        });

        t1.start();
        t2.start();
    }
}
