package multithreading;

public class Singleton {
    // Volatile ensures visibility of changes across threads
    private static volatile Singleton instance;

    // Private constructor prevents instantiation from other classes
    private Singleton() {
        System.out.println("Singleton instance created");
    }

    // Public method to provide global access
    public static Singleton getInstance() {
        if (instance == null) { // First check (without locking)
            synchronized (Singleton.class) { // Lock
                if (instance == null) { // Second check (with locking)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    // Example method
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }

    // Test
    public static void main(String[] args) {
        Runnable task = () -> {
            Singleton s = Singleton.getInstance();
            s.showMessage();
        };

        // Create multiple threads trying to get instance
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
    }
}

