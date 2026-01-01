import java.util.*;

/**
 * LeetCode 480: Sliding Window Median
 * 
 * Problem: The median is the middle value in an ordered integer list. If the size of the list is even,
 * there is no middle value. So the median is the mean of the two middle values.
 * Given an array of n integers, find the median of all windows of size k sliding from left to right.
 * 
 * Constraints:
 * - 1 <= k <= nums.length <= 10^5
 * - -2^31 <= nums[i] <= 2^31 - 1
 * 
 * Time Complexity: O(n log n) - using two heaps
 * Space Complexity: O(n) - heap storage
 */
public class SlidingWindowMedian {
    
    public static double[] medianSlidingWindow(int[] nums, int k) {
        double[] result = new double[nums.length - k + 1];
        
        // Use two heaps: maxHeap for smaller half, minHeap for larger half
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for (int i = 0; i < nums.length; i++) {
            // Add to appropriate heap
            if (maxHeap.isEmpty() || nums[i] <= maxHeap.peek()) {
                maxHeap.offer(nums[i]);
            } else {
                minHeap.offer(nums[i]);
            }
            
            // Balance heaps
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
            
            // Calculate median when window is complete
            if (i >= k - 1) {
                if (k % 2 == 1) {
                    result[i - k + 1] = maxHeap.peek();
                } else {
                    result[i - k + 1] = (maxHeap.peek() + minHeap.peek()) / 2.0;
                }
                
                // Remove element that's sliding out
                if (nums[i - k + 1] <= maxHeap.peek()) {
                    maxHeap.remove(nums[i - k + 1]);
                } else {
                    minHeap.remove(nums[i - k + 1]);
                }
                
                // Rebalance if needed
                if (maxHeap.size() > minHeap.size() + 1) {
                    minHeap.offer(maxHeap.poll());
                } else if (minHeap.size() > maxHeap.size()) {
                    maxHeap.offer(minHeap.poll());
                }
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] nums1 = {1, 3};
        int k1 = 1;
        double[] result1 = medianSlidingWindow(nums1, k1);
        System.out.println("Test 1 - Input: " + Arrays.toString(nums1) + ", k=" + k1);
        System.out.println("Output: " + Arrays.toString(result1));
        System.out.println("Expected: [1.0, 3.0]");
        System.out.println("Pass: " + Arrays.equals(result1, new double[]{1.0, 3.0}) + "\n");
        
        // Test case 2: Window size 2
        int[] nums2 = {1, 2, 3, 4, 2, 3, 4, 15, 13, 2, 3};
        int k2 = 3;
        double[] result2 = medianSlidingWindow(nums2, k2);
        System.out.println("Test 2 - Input: " + Arrays.toString(nums2) + ", k=" + k2);
        System.out.println("Output: " + Arrays.toString(result2));
        System.out.println("Expected: [2.0, 3.0, 3.0, 3.0, 2.0, 3.0, 3.0, 3.0, 13.0]");
        double[] expected2 = {2.0, 3.0, 3.0, 3.0, 2.0, 3.0, 3.0, 3.0, 13.0};
        System.out.println("Pass: " + Arrays.equals(result2, expected2) + "\n");
        
        // Test case 3: Single element window
        int[] nums3 = {1, 2, 3};
        int k3 = 1;
        double[] result3 = medianSlidingWindow(nums3, k3);
        System.out.println("Test 3 - Input: " + Arrays.toString(nums3) + ", k=" + k3);
        System.out.println("Output: " + Arrays.toString(result3));
        System.out.println("Expected: [1.0, 2.0, 3.0]");
        System.out.println("Pass: " + Arrays.equals(result3, new double[]{1.0, 2.0, 3.0}) + "\n");
    }
}
