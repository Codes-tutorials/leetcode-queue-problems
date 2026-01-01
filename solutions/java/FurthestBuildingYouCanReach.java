import java.util.*;

/**
 * LeetCode 1642: Furthest Building You Can Reach
 * 
 * Problem: You are given a strictly increasing array heights representing the heights of buildings.
 * You are also given two lists of tools: ladders and bricks.
 * You start your journey from building 0 and move to the next building by possibly using bricks or ladders.
 * While moving from building i to building i+1 (0-indexed):
 * - If heights[i+1] > heights[i], you must use either one ladder or (heights[i+1] - heights[i]) bricks.
 * - If heights[i+1] <= heights[i], you do not need to use any tool.
 * 
 * Constraints:
 * - 1 <= heights.length <= 10^5
 * - 1 <= heights[i] <= 10^6
 * - 0 <= bricks <= 10^9
 * - 0 <= ladders <= heights.length
 * 
 * Time Complexity: O(n log n) - heap operations
 * Space Complexity: O(n) - heap storage
 */
public class FurthestBuildingYouCanReach {
    
    public static int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int currentBricks = bricks;
        
        for (int i = 0; i < heights.length - 1; i++) {
            int climb = heights[i + 1] - heights[i];
            
            // No climb needed
            if (climb <= 0) {
                continue;
            }
            
            // Use bricks for this climb
            currentBricks -= climb;
            minHeap.offer(climb);
            
            // If bricks become negative, replace smallest climb with ladder
            if (currentBricks < 0) {
                if (ladders == 0) {
                    return i;
                }
                currentBricks += minHeap.poll();
                ladders--;
            }
        }
        
        return heights.length - 1;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] heights1 = {4, 2, 7, 6, 9, 14, 12};
        int bricks1 = 5;
        int ladders1 = 1;
        int result1 = furthestBuilding(heights1, bricks1, ladders1);
        System.out.println("Test 1 - Heights: " + Arrays.toString(heights1));
        System.out.println("Bricks: " + bricks1 + ", Ladders: " + ladders1);
        System.out.println("Output: " + result1);
        System.out.println("Expected: 4\n");
        
        // Test case 2: Enough resources
        int[] heights2 = {4, 12, 2, 7, 3, 18, 20, 3, 19};
        int bricks2 = 10;
        int ladders2 = 2;
        int result2 = furthestBuilding(heights2, bricks2, ladders2);
        System.out.println("Test 2 - Heights: " + Arrays.toString(heights2));
        System.out.println("Bricks: " + bricks2 + ", Ladders: " + ladders2);
        System.out.println("Output: " + result2);
        System.out.println("Expected: 7\n");
        
        // Test case 3: No resources
        int[] heights3 = {1, 5, 1, 2, 3, 4, 10000};
        int bricks3 = 4;
        int ladders3 = 1;
        int result3 = furthestBuilding(heights3, bricks3, ladders3);
        System.out.println("Test 3 - Heights: " + Arrays.toString(heights3));
        System.out.println("Bricks: " + bricks3 + ", Ladders: " + ladders3);
        System.out.println("Output: " + result3 + "\n");
    }
}
