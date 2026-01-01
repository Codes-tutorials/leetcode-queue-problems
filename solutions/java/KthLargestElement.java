/**
 * Problem 11: Kth Largest Element in Stream
 * Find kth largest element in a stream.
 * Time: O(log k) | Space: O(k)
 */
public class KthLargestElement {
    private java.util.PriorityQueue<Integer> minHeap;
    private int k;
    
    public KthLargestElement(int k, int[] nums) {
        this.k = k;
        this.minHeap = new java.util.PriorityQueue<>();
        for (int num : nums) add(num);
    }
    
    public int add(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) minHeap.poll();
        return minHeap.peek();
    }
    
    public static void main(String[] args) {
        KthLargestElement kth = new KthLargestElement(3, new int[]{4, 5, 8, 2});
        assert kth.add(3) == 4;
        System.out.println("✓ Test 1 passed");
        assert kth.add(5) == 5;
        System.out.println("✓ Test 2 passed");
        assert kth.add(10) == 5;
        System.out.println("✓ Test 3 passed");
        System.out.println("\nAll tests passed! ✓");
    }
}
