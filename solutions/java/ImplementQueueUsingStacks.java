/**
 * Problem 1: Implement Queue using Stacks
 * Implement a first in first out (FIFO) queue using only two stacks.
 * Time: O(1) amortized | Space: O(n)
 */
public class ImplementQueueUsingStacks {
    private java.util.Stack<Integer> s1, s2;
    
    public ImplementQueueUsingStacks() {
        s1 = new java.util.Stack<>();
        s2 = new java.util.Stack<>();
    }
    
    public void push(int x) {
        s1.push(x);
    }
    
    public int pop() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) s2.push(s1.pop());
        }
        return s2.pop();
    }
    
    public int peek() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) s2.push(s1.pop());
        }
        return s2.peek();
    }
    
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }
    
    public static void main(String[] args) {
        ImplementQueueUsingStacks q = new ImplementQueueUsingStacks();
        q.push(1);
        q.push(2);
        assert q.peek() == 1;
        System.out.println("✓ Test 1 passed");
        assert q.pop() == 1;
        System.out.println("✓ Test 2 passed");
        assert q.empty() == false;
        System.out.println("✓ Test 3 passed");
        System.out.println("\nAll tests passed! ✓");
    }
}
