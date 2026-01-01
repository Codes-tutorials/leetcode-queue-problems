/**
 * Problem 2: Number of Recent Calls
 * Count recent calls within a time window.
 * Time: O(1) | Space: O(n)
 */
public class RecentCounter {
    private java.util.Queue<Integer> q;
    
    public RecentCounter() {
        q = new java.util.LinkedList<>();
    }
    
    public int ping(int t) {
        q.offer(t);
        while (!q.isEmpty() && q.peek() < t - 3000) {
            q.poll();
        }
        return q.size();
    }
    
    public static void main(String[] args) {
        RecentCounter rc = new RecentCounter();
        assert rc.ping(1) == 1;
        System.out.println("✓ Test 1 passed");
        assert rc.ping(100) == 2;
        System.out.println("✓ Test 2 passed");
        assert rc.ping(3001) == 3;
        System.out.println("✓ Test 3 passed");
        System.out.println("\nAll tests passed! ✓");
    }
}
