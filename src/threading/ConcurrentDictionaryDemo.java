package threading;

public class ConcurrentDictionaryDemo {
    public static void main(String[] args) {
        ThreadSafeDictionary dict = new ThreadSafeDictionary();

        // Writer thread
        Thread writer = new Thread(() -> {
            dict.put("A", "Apple");
            dict.put("B", "Banana");
            dict.put("C", "Cherry");
        });

        // Reader thread
        Thread reader = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            System.out.println("Value of B: " + dict.get("B"));
            dict.printAll();
        });

        writer.start();
        reader.start();
    }
}
