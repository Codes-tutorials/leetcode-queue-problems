/**
 * Problem 17: Rotting Oranges
 * Find minimum time for all oranges to rot.
 * Time: O(n*m) | Space: O(n*m)
 */
public class RottenOranges {
    public static int orangesRotting(int[][] grid) {
        java.util.Queue<int[]> q = new java.util.LinkedList<>();
        int fresh = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) q.offer(new int[]{i, j});
                else if (grid[i][j] == 1) fresh++;
            }
        }
        if (fresh == 0) return 0;
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int time = 0;
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] pos = q.poll();
                for (int[] dir : dirs) {
                    int x = pos[0] + dir[0], y = pos[1] + dir[1];
                    if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] == 1) {
                        grid[x][y] = 2;
                        q.offer(new int[]{x, y});
                        fresh--;
                    }
                }
            }
            time++;
        }
        return fresh == 0 ? time : -1;
    }
    
    public static void main(String[] args) {
        assert orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}) == 4;
        System.out.println("✓ Test 1 passed");
        assert orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}) == -1;
        System.out.println("✓ Test 2 passed");
        assert orangesRotting(new int[][]{{0, 2}}) == 0;
        System.out.println("✓ Test 3 passed");
        System.out.println("\nAll tests passed! ✓");
    }
}
