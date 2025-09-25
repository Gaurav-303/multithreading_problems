package synchronous;

import java.util.concurrent.ConcurrentHashMap;

class SynchronousMap {
    private final ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();

    // Thread-safe put
    public synchronized void put(String key, String value) {
        map.put(key, value);
        System.out.println("Added: " + key + " -> " + value);
    }

    // Thread-safe get
    public synchronized String get(String key) {
        return map.get(key);
    }

    // Thread-safe remove
    public synchronized void remove(String key) {
        map.remove(key);
        System.out.println("Removed: " + key);
    }

    // Thread-safe check and put (composite operation)
    public synchronized void putIfAbsentCustom(String key, String value) {
        if (!map.containsKey(key)) {
            map.put(key, value);
            System.out.println("Inserted (custom putIfAbsent): " + key + " -> " + value);
        }
    }

    // Print all entries
    public synchronized void printAll() {
        map.forEach((k, v) -> System.out.println(k + " -> " + v));
    }
}
