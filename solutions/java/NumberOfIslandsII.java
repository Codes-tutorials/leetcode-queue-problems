import java.util.*;

/**
 * LeetCode 305: Number of Islands II
 * 
 * Problem: You are given an empty 2d grid of size m x n and an array of operation queries.
 * You have to perform add land operation by marking a cell in the grid as a land.
 * Return a list of numbers of islands after each addLand operation.
 * An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically.
 * 
 * Constraints:
 * - 0 <= m, n, positions.length <= 10^4
 * - 1 <= m * n <= 10^4
 * - positions[i].length == 2
 * - 0 <= positions[i][0] < m
 * - 0 <= positions[i][1] < n
 * 
 * Time Complexity: O(n log n) - union-find operations
 * Space Complexity: O(n) - union-find storage
 */
public class NumberOfIslandsII {
    
    static class UnionFind {
        int[] parent;
        int[] rank;
        int count;
        
        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            count = 0;
            for (int i = 0; i < n; i++) {
                parent[i] = -1;
            }
        }
        
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        
        void union(int x, int y) {
            int px = find(x);
            int py = find(y);
            
            if (px == py) return;
            
            if (rank[px] < rank[py]) {
                parent[px] = py;
            } else if (rank[px] > rank[py]) {
                parent[py] = px;
            } else {
                parent[py] = px;
                rank[px]++;
            }
            count--;
        }
    }
    
    public static List<Integer> numIslands2(int m, int n, int[][] positions) {
        List<Integer> result = new ArrayList<>();
        UnionFind uf = new UnionFind(m * n);
        boolean[][] grid = new boolean[m][n];
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        for (int[] pos : positions) {
            int row = pos[0];
            int col = pos[1];
            int idx = row * n + col;
            
            if (grid[row][col]) {
                result.add(uf.count);
                continue;
            }
            
            grid[row][col] = true;
            uf.parent[idx] = idx;
            uf.count++;
            
            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                
                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && grid[newRow][newCol]) {
                    int newIdx = newRow * n + newCol;
                    uf.union(idx, newIdx);
                }
            }
            
            result.add(uf.count);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        int m1 = 3, n1 = 3;
        int[][] positions1 = {{0, 0}, {0, 1}, {2, 2}, {2, 1}};
        List<Integer> result1 = numIslands2(m1, n1, positions1);
        System.out.println("Test 1 - m=" + m1 + ", n=" + n1);
        System.out.println("Positions: " + Arrays.deepToString(positions1));
        System.out.println("Output: " + result1);
        System.out.println("Expected: [1, 1, 1, 2]\n");
        
        // Test case 2: Merging islands
        int m2 = 3, n2 = 3;
        int[][] positions2 = {{0, 0}, {1, 1}, {1, 0}};
        List<Integer> result2 = numIslands2(m2, n2, positions2);
        System.out.println("Test 2 - m=" + m2 + ", n=" + n2);
        System.out.println("Positions: " + Arrays.deepToString(positions2));
        System.out.println("Output: " + result2);
        System.out.println("Expected: [1, 2, 1]\n");
        
        // Test case 3: Single cell
        int m3 = 1, n3 = 1;
        int[][] positions3 = {{0, 0}};
        List<Integer> result3 = numIslands2(m3, n3, positions3);
        System.out.println("Test 3 - m=" + m3 + ", n=" + n3);
        System.out.println("Positions: " + Arrays.deepToString(positions3));
        System.out.println("Output: " + result3);
        System.out.println("Expected: [1]\n");
    }
}
