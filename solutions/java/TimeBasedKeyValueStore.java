import java.util.*;

/**
 * LeetCode 981: Time Based Key-Value Store
 * 
 * Problem: Create a time-based key-value store class that supports get and set operations.
 * When you set a key at a given time, the key does not exist before this time.
 * When you get a key at a given time, return the value set at the most recent time point before or at the given time.
 * If no value exists, return empty string.
 * 
 * Constraints:
 * - 1 <= key.length, value.length <= 100
 * - key and value consist of lowercase English letters and digits
 * - 1 <= timestamp <= 10^7
 * - All the timestamps timestamp of set are strictly increasing
 * - 1 <= total calls to set and get <= 2 * 10^5
 * 
 * Time Complexity: O(log n) for get, O(1) for set
 * Space Complexity: O(n) - storage for all key-value pairs
 */
public class TimeBasedKeyValueStore {
    
    private Map<String, List<Pair>> store;
    
    private static class Pair {
        int timestamp;
        String value;
        
        Pair(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }
    
    public TimeBasedKeyValueStore() {
        store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>())
             .add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if (!store.containsKey(key)) {
            return "";
        }
        
        List<Pair> pairs = store.get(key);
        
        // Binary search for the most recent timestamp <= given timestamp
        int left = 0, right = pairs.size() - 1;
        int result = -1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (pairs.get(mid).timestamp <= timestamp) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return result == -1 ? "" : pairs.get(result).value;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic operations
        TimeBasedKeyValueStore store1 = new TimeBasedKeyValueStore();
        store1.set("foo", "bar", 1);
        System.out.println("Test 1 - Set foo=bar at time 1");
        System.out.println("Get foo at time 1: " + store1.get("foo", 1));
        System.out.println("Expected: bar");
        System.out.println("Pass: " + store1.get("foo", 1).equals("bar") + "\n");
        
        // Test case 2: Multiple values for same key
        TimeBasedKeyValueStore store2 = new TimeBasedKeyValueStore();
        store2.set("foo", "bar", 1);
        store2.set("foo", "bar2", 4);
        System.out.println("Test 2 - Multiple values for same key");
        System.out.println("Get foo at time 3: " + store2.get("foo", 3));
        System.out.println("Expected: bar");
        System.out.println("Pass: " + store2.get("foo", 3).equals("bar"));
        System.out.println("Get foo at time 4: " + store2.get("foo", 4));
        System.out.println("Expected: bar2");
        System.out.println("Pass: " + store2.get("foo", 4).equals("bar2") + "\n");
        
        // Test case 3: Non-existent key
        TimeBasedKeyValueStore store3 = new TimeBasedKeyValueStore();
        store3.set("foo", "bar", 1);
        System.out.println("Test 3 - Non-existent key");
        System.out.println("Get baz at time 100: " + store3.get("baz", 100));
        System.out.println("Expected: (empty)");
        System.out.println("Pass: " + store3.get("baz", 100).equals("") + "\n");
    }
}
