import java.util.*;

/**
 * LeetCode 641: Design Circular Deque
 * 
 * Problem: Design your implementation of the circular double-ended queue (deque).
 * Your implementation should support the following operations:
 * - MyCircularDeque(k): Constructor, set the size of the deque to be k.
 * - insertFront(value): Adds a value to the front of deque. Return true if the operation is successful.
 * - insertLast(value): Adds a value to the rear of deque. Return true if the operation is successful.
 * - deleteFront(): Deletes an element from the front of deque. Return true if the operation is successful.
 * - deleteLast(): Deletes an element from the rear of deque. Return true if the operation is successful.
 * - getFront(): Returns the front element of the deque. Return -1 if the deque is empty.
 * - getRear(): Returns the rear element of the deque. Return -1 if the deque is empty.
 * - isEmpty(): Returns true if the deque is empty, or false otherwise.
 * - isFull(): Returns true if the deque is full, or false otherwise.
 * 
 * Constraints:
 * - 1 <= k <= 1000
 * - 0 <= value <= 1000
 * - At most 2000 calls will be made to the methods
 * 
 * Time Complexity: O(1) for all operations
 * Space Complexity: O(k) - array storage
 */
public class ImplementDeque {
    
    private int[] deque;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    
    public ImplementDeque(int k) {
        deque = new int[k];
        capacity = k;
        front = 0;
        rear = -1;
        size = 0;
    }
    
    public boolean insertFront(int value) {
        if (isFull()) return false;
        
        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            front = (front - 1 + capacity) % capacity;
        }
        deque[front] = value;
        size++;
        return true;
    }
    
    public boolean insertLast(int value) {
        if (isFull()) return false;
        
        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }
        deque[rear] = value;
        size++;
        return true;
    }
    
    public boolean deleteFront() {
        if (isEmpty()) return false;
        
        front = (front + 1) % capacity;
        size--;
        return true;
    }
    
    public boolean deleteLast() {
        if (isEmpty()) return false;
        
        rear = (rear - 1 + capacity) % capacity;
        size--;
        return true;
    }
    
    public int getFront() {
        return isEmpty() ? -1 : deque[front];
    }
    
    public int getRear() {
        return isEmpty() ? -1 : deque[rear];
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic operations
        ImplementDeque deque1 = new ImplementDeque(3);
        System.out.println("Test 1 - Basic operations with capacity 3");
        System.out.println("insertLast(1): " + deque1.insertLast(1));
        System.out.println("insertLast(2): " + deque1.insertLast(2));
        System.out.println("insertFront(3): " + deque1.insertFront(3));
        System.out.println("getRear(): " + deque1.getRear() + " (Expected: 2)");
        System.out.println("isFull(): " + deque1.isFull() + " (Expected: true)");
        System.out.println("deleteLast(): " + deque1.deleteLast());
        System.out.println("insertFront(4): " + deque1.insertFront(4));
        System.out.println("getFront(): " + deque1.getFront() + " (Expected: 4)\n");
        
        // Test case 2: Empty deque operations
        ImplementDeque deque2 = new ImplementDeque(2);
        System.out.println("Test 2 - Empty deque operations");
        System.out.println("isEmpty(): " + deque2.isEmpty() + " (Expected: true)");
        System.out.println("getFront(): " + deque2.getFront() + " (Expected: -1)");
        System.out.println("deleteFront(): " + deque2.deleteFront() + " (Expected: false)\n");
        
        // Test case 3: Full deque operations
        ImplementDeque deque3 = new ImplementDeque(2);
        System.out.println("Test 3 - Full deque operations");
        System.out.println("insertFront(1): " + deque3.insertFront(1));
        System.out.println("insertLast(2): " + deque3.insertLast(2));
        System.out.println("isFull(): " + deque3.isFull() + " (Expected: true)");
        System.out.println("insertFront(3): " + deque3.insertFront(3) + " (Expected: false)\n");
    }
}
