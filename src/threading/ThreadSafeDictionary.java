package threading;
import java.util.concurrent.ConcurrentHashMap;


class ThreadSafeDictionary {
    private final ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();

    // Add or update entry
    public void put(String key, String value) {
        map.put(key, value);
        System.out.println("Added: " + key + " -> " + value);
    }

    // Retrieve entry
    public String get(String key) {
        return map.get(key);
    }

    // Remove entry
    public void remove(String key) {
        map.remove(key);
        System.out.println("Removed: " + key);
    }

    // Print all entries
    public void printAll() {
        map.forEach((k, v) -> System.out.println(k + " -> " + v));
    }
}
