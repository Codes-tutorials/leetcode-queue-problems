import java.util.*;

/**
 * LeetCode 358: Rearrange String k Distance Apart
 * 
 * Problem: Given a non-empty string s and an integer k, rearrange the string such that the same characters
 * are at least distance k from each other. All input strings are given in lowercase letters.
 * If it is not possible to rearrange the string, return an empty string "".
 * 
 * Constraints:
 * - 1 <= s.length <= 3 * 10^4
 * - 1 <= k <= s.length
 * - s consists of lowercase English letters
 * 
 * Time Complexity: O(n log n) - heap operations
 * Space Complexity: O(n) - queue and heap storage
 */
public class RearrangeStringKDistanceApart {
    
    public static String rearrangeString(String s, int k) {
        // Count frequency of each character
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // Check if it's possible
        int maxFreq = 0;
        for (int f : freq) {
            maxFreq = Math.max(maxFreq, f);
        }
        if (maxFreq > (s.length() + k - 1) / k) {
            return "";
        }
        
        // Use max heap
        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> freq[b - 'a'] - freq[a - 'a']);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                maxHeap.offer((char)('a' + i));
            }
        }
        
        StringBuilder result = new StringBuilder();
        Queue<Character> waitQueue = new LinkedList<>();
        
        while (!maxHeap.isEmpty()) {
            char current = maxHeap.poll();
            result.append(current);
            freq[current - 'a']--;
            
            waitQueue.offer(current);
            
            if (waitQueue.size() < k) {
                continue;
            }
            
            char released = waitQueue.poll();
            if (freq[released - 'a'] > 0) {
                maxHeap.offer(released);
            }
        }
        
        return result.length() == s.length() ? result.toString() : "";
    }
    
    public static void main(String[] args) {
        // Test case 1: Valid rearrangement
        String s1 = "ababab";
        int k1 = 3;
        String result1 = rearrangeString(s1, k1);
        System.out.println("Test 1 - Input: " + s1 + ", k=" + k1);
        System.out.println("Output: " + result1);
        System.out.println("Valid: " + isValid(result1, k1) + "\n");
        
        // Test case 2: Impossible case
        String s2 = "aaadbbbd";
        int k2 = 3;
        String result2 = rearrangeString(s2, k2);
        System.out.println("Test 2 - Input: " + s2 + ", k=" + k2);
        System.out.println("Output: " + result2);
        System.out.println("Expected: (empty)");
        System.out.println("Pass: " + result2.equals("") + "\n");
        
        // Test case 3: Single character
        String s3 = "a";
        int k3 = 1;
        String result3 = rearrangeString(s3, k3);
        System.out.println("Test 3 - Input: " + s3 + ", k=" + k3);
        System.out.println("Output: " + result3);
        System.out.println("Valid: " + isValid(result3, k3) + "\n");
    }
    
    private static boolean isValid(String s, int k) {
        if (s.isEmpty()) return true;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < Math.min(i + k + 1, s.length()); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    return false;
                }
            }
        }
        return true;
    }
}
