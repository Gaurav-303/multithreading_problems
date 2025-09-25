package synchronous;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args) {
        SynchronousList syncList = new SynchronousList();

        Thread writer1 = new Thread(() -> {
            syncList.add("Apple");
            syncList.add("Banana");
        });

        Thread writer2 = new Thread(() -> {
            syncList.addIfAbsent("Banana");
            syncList.add("Cherry");
        });

        Thread reader = new Thread(() -> {
            try {
                Thread.sleep(500); // wait for writers
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            syncList.printAll();
            System.out.println("Element at index 1: " + syncList.get(1));
        });

        writer1.start();
        writer2.start();
        reader.start();
    }
}
