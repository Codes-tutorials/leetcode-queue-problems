import java.util.*;

/**
 * LeetCode 286: Walls and Gates
 * 
 * Problem: You are given an m x n grid initialized with three values:
 * - 0 represents a gate
 * - 2147483647 represents an empty room
 * - -1 represents a wall
 * Fill each empty room with the distance to its nearest gate. If it is impossible to reach a gate, it should be filled with INT_MAX.
 * 
 * Constraints:
 * - m == rooms.length
 * - n == rooms[i].length
 * - 1 <= m, n <= 100
 * - rooms[i][j] is one of {-1, 0, 2147483647}
 * 
 * Time Complexity: O(m*n) - BFS from all gates
 * Space Complexity: O(m*n) - queue storage
 */
public class WallsAndGates {
    
    public static void wallsAndGates(int[][] rooms) {
        if (rooms == null || rooms.length == 0) {
            return;
        }
        
        Queue<int[]> queue = new LinkedList<>();
        int m = rooms.length;
        int n = rooms[0].length;
        
        // Add all gates to queue
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rooms[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                }
            }
        }
        
        // BFS from all gates
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];
            
            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                
                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && 
                    rooms[newRow][newCol] > rooms[row][col] + 1) {
                    rooms[newRow][newCol] = rooms[row][col] + 1;
                    queue.offer(new int[]{newRow, newCol});
                }
            }
        }
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[][] rooms1 = {
            {2147483647, -1, 0, 2147483647},
            {2147483647, 2147483647, 2147483647, -1},
            {2147483647, -1, 2147483647, -1},
            {0, -1, 2147483647, 2147483647}
        };
        wallsAndGates(rooms1);
        System.out.println("Test 1 - After filling:");
        printGrid(rooms1);
        System.out.println();
        
        // Test case 2: Single gate
        int[][] rooms2 = {
            {2147483647, 2147483647},
            {2147483647, 0}
        };
        wallsAndGates(rooms2);
        System.out.println("Test 2 - After filling:");
        printGrid(rooms2);
        System.out.println();
        
        // Test case 3: Multiple gates
        int[][] rooms3 = {
            {0, 2147483647},
            {2147483647, 0}
        };
        wallsAndGates(rooms3);
        System.out.println("Test 3 - After filling:");
        printGrid(rooms3);
    }
    
    private static void printGrid(int[][] grid) {
        for (int[] row : grid) {
            for (int val : row) {
                if (val == 2147483647) {
                    System.out.print("INF ");
                } else {
                    System.out.print(val + " ");
                }
            }
            System.out.println();
        }
    }
}
