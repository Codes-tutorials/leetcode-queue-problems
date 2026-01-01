/**
 * Problem 3: Moving Average from Data Stream
 * Calculate moving average of last n numbers.
 * Time: O(1) | Space: O(n)
 */
public class MovingAverage {
    private java.util.Queue<Integer> q;
    private int size;
    private double sum;
    
    public MovingAverage(int size) {
        this.size = size;
        this.q = new java.util.LinkedList<>();
        this.sum = 0;
    }
    
    public double next(int val) {
        if (q.size() == size) {
            sum -= q.poll();
        }
        q.offer(val);
        sum += val;
        return sum / q.size();
    }
    
    public static void main(String[] args) {
        MovingAverage ma = new MovingAverage(3);
        assert Math.abs(ma.next(1) - 1.0) < 0.01;
        System.out.println("✓ Test 1 passed");
        assert Math.abs(ma.next(3) - 2.0) < 0.01;
        System.out.println("✓ Test 2 passed");
        assert Math.abs(ma.next(5) - 3.0) < 0.01;
        System.out.println("✓ Test 3 passed");
        System.out.println("\nAll tests passed! ✓");
    }
}
