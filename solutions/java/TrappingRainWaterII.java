import java.util.*;

/**
 * LeetCode 407: Trapping Rain Water II
 * 
 * Problem: Given an m x n integer matrix heightMap representing the height of each cell in a 2D elevation map,
 * return the volume of water it can trap after raining.
 * 
 * Constraints:
 * - m == heightMap.length
 * - n == heightMap[i].length
 * - 1 <= m, n <= 200
 * - 0 <= heightMap[i][j] <= 2 * 10^4
 * 
 * Time Complexity: O(n*m log(n*m)) - heap operations
 * Space Complexity: O(n*m) - heap and visited array
 */
public class TrappingRainWaterII {
    
    static class Cell {
        int row, col, height;
        
        Cell(int row, int col, int height) {
            this.row = row;
            this.col = col;
            this.height = height;
        }
    }
    
    public static int trapRainWater(int[][] heightMap) {
        if (heightMap == null || heightMap.length == 0) {
            return 0;
        }
        
        int m = heightMap.length;
        int n = heightMap[0].length;
        boolean[][] visited = new boolean[m][n];
        
        // Min heap to process cells in increasing order of height
        PriorityQueue<Cell> minHeap = new PriorityQueue<>((a, b) -> a.height - b.height);
        
        // Add all boundary cells to heap
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                    minHeap.offer(new Cell(i, j, heightMap[i][j]));
                    visited[i][j] = true;
                }
            }
        }
        
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int water = 0;
        int maxHeight = 0;
        
        while (!minHeap.isEmpty()) {
            Cell current = minHeap.poll();
            maxHeight = Math.max(maxHeight, current.height);
            
            for (int[] dir : directions) {
                int newRow = current.row + dir[0];
                int newCol = current.col + dir[1];
                
                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && !visited[newRow][newCol]) {
                    visited[newRow][newCol] = true;
                    water += Math.max(0, maxHeight - heightMap[newRow][newCol]);
                    minHeap.offer(new Cell(newRow, newCol, heightMap[newRow][newCol]));
                }
            }
        }
        
        return water;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[][] heightMap1 = {{1, 4, 3, 1, 3, 2}, {3, 2, 1, 3, 2, 4}};
        int result1 = trapRainWater(heightMap1);
        System.out.println("Test 1 - 2D elevation map");
        System.out.println("Output: " + result1);
        System.out.println("Expected: 4\n");
        
        // Test case 2: Single row
        int[][] heightMap2 = {{3, 0, 2, 0, 4}};
        int result2 = trapRainWater(heightMap2);
        System.out.println("Test 2 - Single row");
        System.out.println("Output: " + result2);
        System.out.println("Expected: 7\n");
        
        // Test case 3: Uniform height
        int[][] heightMap3 = {{1, 1}, {1, 1}};
        int result3 = trapRainWater(heightMap3);
        System.out.println("Test 3 - Uniform height");
        System.out.println("Output: " + result3);
        System.out.println("Expected: 0\n");
    }
}
