package synchronous;

import java.util.concurrent.CopyOnWriteArrayList;

class SynchronousList {
    private final CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();

    // Thread-safe add
    public synchronized void add(String item) {
        list.add(item);
        System.out.println("Added: " + item);
    }

    // Thread-safe remove
    public synchronized void remove(String item) {
        list.remove(item);
        System.out.println("Removed: " + item);
    }

    // Thread-safe get
    public synchronized String get(int index) {
        return list.get(index);
    }

    // Thread-safe size
    public synchronized int size() {
        return list.size();
    }

    // Thread-safe composite operation (e.g., add only if not present)
    public synchronized void addIfAbsent(String item) {
        if (!list.contains(item)) {
            list.add(item);
            System.out.println("Added (if absent): " + item);
        }
    }

    // Print all elements
    public synchronized void printAll() {
        System.out.println("Current List: " + list);
    }
}
