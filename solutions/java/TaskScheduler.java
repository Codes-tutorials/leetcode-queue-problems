import java.util.*;

/**
 * LeetCode 621: Task Scheduler
 * 
 * Problem: Given a characters array tasks containing only uppercase English letters A-Z and a non-negative integer n.
 * You need to schedule all tasks using a computer that can do one task at a time.
 * Each task takes one unit of time to complete. For each unit of time, the CPU either does a task or just idles.
 * An idle period is needed if and only if there are more tasks of the same type waiting to be scheduled.
 * The least number of units that must elapse before all tasks are done is your goal.
 * 
 * Constraints:
 * - 1 <= tasks.length <= 10^4
 * - tasks[i] is uppercase English letter
 * - 0 <= n <= 100
 * 
 * Time Complexity: O(n) - single pass
 * Space Complexity: O(1) - at most 26 characters
 */
public class TaskScheduler {
    
    public static int leastInterval(char[] tasks, int n) {
        // Count frequency of each task
        int[] freq = new int[26];
        for (char task : tasks) {
            freq[task - 'A']++;
        }
        
        // Find the maximum frequency
        int maxFreq = 0;
        for (int f : freq) {
            maxFreq = Math.max(maxFreq, f);
        }
        
        // Count how many tasks have maximum frequency
        int maxCount = 0;
        for (int f : freq) {
            if (f == maxFreq) {
                maxCount++;
            }
        }
        
        // Calculate minimum intervals needed
        // Formula: (maxFreq - 1) * (n + 1) + maxCount
        int result = (maxFreq - 1) * (n + 1) + maxCount;
        
        // But we need at least tasks.length intervals
        return Math.max(result, tasks.length);
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        char[] tasks1 = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n1 = 2;
        int result1 = leastInterval(tasks1, n1);
        System.out.println("Test 1 - Tasks: " + Arrays.toString(tasks1) + ", n=" + n1);
        System.out.println("Output: " + result1);
        System.out.println("Expected: 8");
        System.out.println("Pass: " + (result1 == 8) + "\n");
        
        // Test case 2: No idle time needed
        char[] tasks2 = {'A', 'A', 'A', 'B', 'B', 'B', 'C', 'C', 'C'};
        int n2 = 2;
        int result2 = leastInterval(tasks2, n2);
        System.out.println("Test 2 - Tasks: " + Arrays.toString(tasks2) + ", n=" + n2);
        System.out.println("Output: " + result2);
        System.out.println("Expected: 9");
        System.out.println("Pass: " + (result2 == 9) + "\n");
        
        // Test case 3: Single task
        char[] tasks3 = {'A'};
        int n3 = 0;
        int result3 = leastInterval(tasks3, n3);
        System.out.println("Test 3 - Tasks: " + Arrays.toString(tasks3) + ", n=" + n3);
        System.out.println("Output: " + result3);
        System.out.println("Expected: 1");
        System.out.println("Pass: " + (result3 == 1) + "\n");
    }
}
