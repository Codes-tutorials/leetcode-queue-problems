/**
 * Problem 6: Sliding Window Maximum
 * Find maximum in each sliding window.
 * Time: O(n) | Space: O(n)
 */
public class SlidingWindowMaximum {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0) return new int[0];
        int[] result = new int[nums.length - k + 1];
        java.util.Deque<Integer> dq = new java.util.LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) dq.pollFirst();
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) dq.pollLast();
            dq.offerLast(i);
            if (i >= k - 1) result[i - k + 1] = nums[dq.peekFirst()];
        }
        return result;
    }
    
    public static void main(String[] args) {
        int[] result1 = maxSlidingWindow(new int[]{1, 3, 1, 2, 0, 5}, 3);
        assert java.util.Arrays.equals(result1, new int[]{3, 3, 2, 5});
        System.out.println("✓ Test 1 passed");
        
        int[] result2 = maxSlidingWindow(new int[]{1}, 1);
        assert java.util.Arrays.equals(result2, new int[]{1});
        System.out.println("✓ Test 2 passed");
        
        int[] result3 = maxSlidingWindow(new int[]{1, 3, 1, 2, 0, 5}, 2);
        assert java.util.Arrays.equals(result3, new int[]{3, 3, 2, 2, 5});
        System.out.println("✓ Test 3 passed");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
