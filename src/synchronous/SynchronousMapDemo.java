package synchronous;


public class SynchronousMapDemo {
    public static void main(String[] args) {
        SynchronousMap syncMap = new SynchronousMap();

        Thread writer1 = new Thread(() -> {
            syncMap.put("A", "Apple");
            syncMap.put("B", "Banana");
        });

        Thread writer2 = new Thread(() -> {
            syncMap.putIfAbsentCustom("B", "Berry");
            syncMap.put("C", "Cherry");
        });

        Thread reader = new Thread(() -> {
            try {
                Thread.sleep(500); // allow writers to insert
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            System.out.println("Value of A: " + syncMap.get("A"));
            syncMap.printAll();
        });

        writer1.start();
        writer2.start();
        reader.start();
    }
}
