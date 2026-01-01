import java.util.*;

/**
 * LeetCode 1091: Shortest Path in Binary Matrix
 * 
 * Problem: Given an n x n binary matrix grid, return the length of the shortest clear path in the matrix.
 * If there is no clear path, return -1.
 * A clear path in a binary matrix is a path from the top-left to the bottom-right where:
 * - All visited cells of the path are 0.
 * - All four directions (up, down, left, right) and four diagonal directions are allowed.
 * 
 * Constraints:
 * - n == grid.length
 * - n == grid[i].length
 * - 1 <= n <= 100
 * - grid[i][j] is 0 or 1
 * 
 * Time Complexity: O(n*m) - BFS traversal
 * Space Complexity: O(n*m) - queue storage
 */
public class ShortestPathInBinaryMatrix {
    
    public static int shortestPathBinaryMatrix(int[][] grid) {
        if (grid[0][0] == 1) {
            return -1;
        }
        
        int n = grid.length;
        int m = grid[0].length;
        
        // 8 directions: up, down, left, right, and 4 diagonals
        int[][] directions = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0, 1}); // row, col, distance
        grid[0][0] = 1; // Mark as visited
        
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];
            int dist = current[2];
            
            if (row == n - 1 && col == m - 1) {
                return dist;
            }
            
            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                
                if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < m && grid[newRow][newCol] == 0) {
                    grid[newRow][newCol] = 1; // Mark as visited
                    queue.offer(new int[]{newRow, newCol, dist + 1});
                }
            }
        }
        
        return -1;
    }
    
    public static void main(String[] args) {
        // Test case 1: Path exists
        int[][] grid1 = {{0, 1}, {1, 0}};
        int result1 = shortestPathBinaryMatrix(grid1);
        System.out.println("Test 1 - Grid: [[0,1],[1,0]]");
        System.out.println("Output: " + result1);
        System.out.println("Expected: 2\n");
        
        // Test case 2: No path
        int[][] grid2 = {{0, 1}, {1, 1}};
        int result2 = shortestPathBinaryMatrix(grid2);
        System.out.println("Test 2 - Grid: [[0,1],[1,1]]");
        System.out.println("Output: " + result2);
        System.out.println("Expected: -1\n");
        
        // Test case 3: Single cell
        int[][] grid3 = {{0}};
        int result3 = shortestPathBinaryMatrix(grid3);
        System.out.println("Test 3 - Grid: [[0]]");
        System.out.println("Output: " + result3);
        System.out.println("Expected: 1\n");
    }
}
