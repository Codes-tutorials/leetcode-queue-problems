import java.util.*;

/**
 * LeetCode 767: Reorganize String
 * 
 * Problem: Given a string s, rearrange the characters of s so that any two adjacent characters are not the same.
 * Return any possible rearrangement of s or return "" if not possible.
 * 
 * Constraints:
 * - 1 <= s.length <= 500
 * - s consists of lowercase English letters
 * 
 * Time Complexity: O(n log n) - heap operations
 * Space Complexity: O(1) - at most 26 characters
 */
public class ReorganizeString {
    
    public static String reorganizeString(String s) {
        // Count frequency of each character
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // Check if reorganization is possible
        int maxFreq = 0;
        for (int f : freq) {
            maxFreq = Math.max(maxFreq, f);
        }
        if (maxFreq > (s.length() + 1) / 2) {
            return "";
        }
        
        // Use max heap to always pick the most frequent character
        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> freq[b - 'a'] - freq[a - 'a']);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                maxHeap.offer((char)('a' + i));
            }
        }
        
        StringBuilder result = new StringBuilder();
        while (maxHeap.size() > 1) {
            char first = maxHeap.poll();
            char second = maxHeap.poll();
            
            result.append(first).append(second);
            
            freq[first - 'a']--;
            freq[second - 'a']--;
            
            if (freq[first - 'a'] > 0) {
                maxHeap.offer(first);
            }
            if (freq[second - 'a'] > 0) {
                maxHeap.offer(second);
            }
        }
        
        if (maxHeap.size() > 0) {
            result.append(maxHeap.poll());
        }
        
        return result.toString();
    }
    
    public static void main(String[] args) {
        // Test case 1: Valid reorganization
        String s1 = "aab";
        String result1 = reorganizeString(s1);
        System.out.println("Test 1 - Input: " + s1);
        System.out.println("Output: " + result1);
        System.out.println("Valid: " + isValid(result1) + "\n");
        
        // Test case 2: Impossible case
        String s2 = "aaab";
        String result2 = reorganizeString(s2);
        System.out.println("Test 2 - Input: " + s2);
        System.out.println("Output: " + result2);
        System.out.println("Expected: (empty)");
        System.out.println("Pass: " + result2.equals("") + "\n");
        
        // Test case 3: Single character
        String s3 = "a";
        String result3 = reorganizeString(s3);
        System.out.println("Test 3 - Input: " + s3);
        System.out.println("Output: " + result3);
        System.out.println("Valid: " + isValid(result3) + "\n");
    }
    
    private static boolean isValid(String s) {
        if (s.isEmpty()) return true;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                return false;
            }
        }
        return true;
    }
}
