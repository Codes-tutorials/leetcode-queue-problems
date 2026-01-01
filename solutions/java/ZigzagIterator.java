import java.util.*;

/**
 * LeetCode 281: Zigzag Iterator
 * 
 * Problem: Given two 1d vectors, implement an iterator to return their elements alternately.
 * 
 * Constraints:
 * - 0 <= v1.length, v2.length <= 1000
 * - v1 and v2 may have different lengths
 * 
 * Time Complexity: O(1) per operation
 * Space Complexity: O(1) excluding output
 */
public class ZigzagIterator {
    
    private List<Integer> v1;
    private List<Integer> v2;
    private int idx1 = 0;
    private int idx2 = 0;
    private boolean useV1 = true;
    
    public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
        this.v1 = v1;
        this.v2 = v2;
    }
    
    public int next() {
        if (useV1) {
            if (idx1 < v1.size()) {
                useV1 = false;
                return v1.get(idx1++);
            } else {
                useV1 = false;
                return v2.get(idx2++);
            }
        } else {
            if (idx2 < v2.size()) {
                useV1 = true;
                return v2.get(idx2++);
            } else {
                useV1 = true;
                return v1.get(idx1++);
            }
        }
    }
    
    public boolean hasNext() {
        return idx1 < v1.size() || idx2 < v2.size();
    }
    
    public static void main(String[] args) {
        // Test case 1: Both vectors have elements
        List<Integer> v1_1 = Arrays.asList(1, 2);
        List<Integer> v2_1 = Arrays.asList(3, 4, 5, 6);
        ZigzagIterator it1 = new ZigzagIterator(v1_1, v2_1);
        
        System.out.println("Test 1 - v1=[1,2], v2=[3,4,5,6]");
        List<Integer> result1 = new ArrayList<>();
        while (it1.hasNext()) {
            result1.add(it1.next());
        }
        System.out.println("Output: " + result1);
        System.out.println("Expected: [1, 3, 2, 4, 5, 6]");
        System.out.println("Pass: " + result1.equals(Arrays.asList(1, 3, 2, 4, 5, 6)) + "\n");
        
        // Test case 2: First vector is empty
        List<Integer> v1_2 = new ArrayList<>();
        List<Integer> v2_2 = Arrays.asList(1, 2, 3);
        ZigzagIterator it2 = new ZigzagIterator(v1_2, v2_2);
        
        System.out.println("Test 2 - v1=[], v2=[1,2,3]");
        List<Integer> result2 = new ArrayList<>();
        while (it2.hasNext()) {
            result2.add(it2.next());
        }
        System.out.println("Output: " + result2);
        System.out.println("Expected: [1, 2, 3]");
        System.out.println("Pass: " + result2.equals(Arrays.asList(1, 2, 3)) + "\n");
        
        // Test case 3: Both vectors have same length
        List<Integer> v1_3 = Arrays.asList(1, 2, 3);
        List<Integer> v2_3 = Arrays.asList(4, 5, 6);
        ZigzagIterator it3 = new ZigzagIterator(v1_3, v2_3);
        
        System.out.println("Test 3 - v1=[1,2,3], v2=[4,5,6]");
        List<Integer> result3 = new ArrayList<>();
        while (it3.hasNext()) {
            result3.add(it3.next());
        }
        System.out.println("Output: " + result3);
        System.out.println("Expected: [1, 4, 2, 5, 3, 6]");
        System.out.println("Pass: " + result3.equals(Arrays.asList(1, 4, 2, 5, 3, 6)) + "\n");
    }
}
