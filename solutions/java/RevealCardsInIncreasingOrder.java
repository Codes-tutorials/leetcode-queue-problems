import java.util.*;

/**
 * LeetCode 950: Reveal Cards In Increasing Order
 * 
 * Problem: In a deck of cards, every card has a unique integer. You can order the deck in any order you want.
 * Initially, all the cards start face down (unrevealed) in one deck.
 * Now, you do the following steps repeatedly, until all cards are revealed:
 * 1. Take the top card of the deck, reveal it, and take it out of the deck.
 * 2. If there are still cards in the deck, put the next top card of the deck at the bottom of the deck.
 * 3. If there are still unrevealed cards, go back to step 1. Otherwise, stop.
 * 
 * Return an ordering of the deck that would reveal the cards in increasing order.
 * 
 * Constraints:
 * - 1 <= deck.length <= 1000
 * - 1 <= deck[i] <= 10^6
 * - All values are unique
 * 
 * Time Complexity: O(n log n) - sorting
 * Space Complexity: O(n) - deque storage
 */
public class RevealCardsInIncreasingOrder {
    
    public static int[] deckRevealedIncreasing(int[] deck) {
        // Sort the deck in increasing order
        Arrays.sort(deck);
        
        // Use deque to simulate the reverse process
        Deque<Integer> deque = new LinkedList<>();
        
        // Process cards from largest to smallest (reverse order)
        for (int i = deck.length - 1; i >= 0; i--) {
            // If deque is not empty, move last element to front
            if (!deque.isEmpty()) {
                deque.offerFirst(deque.pollLast());
            }
            // Add current card to front
            deque.offerFirst(deck[i]);
        }
        
        // Convert deque to array
        int[] result = new int[deck.length];
        int idx = 0;
        for (int card : deque) {
            result[idx++] = card;
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] deck1 = {17, 13, 11, 2, 3, 5, 7};
        int[] result1 = deckRevealedIncreasing(deck1);
        System.out.println("Test 1 - Input: " + Arrays.toString(deck1));
        System.out.println("Output: " + Arrays.toString(result1));
        System.out.println("Expected: [2, 13, 3, 11, 5, 17, 7]");
        System.out.println("Pass: " + Arrays.equals(result1, new int[]{2, 13, 3, 11, 5, 17, 7}) + "\n");
        
        // Test case 2: Single card
        int[] deck2 = {1};
        int[] result2 = deckRevealedIncreasing(deck2);
        System.out.println("Test 2 - Input: " + Arrays.toString(deck2));
        System.out.println("Output: " + Arrays.toString(result2));
        System.out.println("Expected: [1]");
        System.out.println("Pass: " + Arrays.equals(result2, new int[]{1}) + "\n");
        
        // Test case 3: Two cards
        int[] deck3 = {1, 2};
        int[] result3 = deckRevealedIncreasing(deck3);
        System.out.println("Test 3 - Input: " + Arrays.toString(deck3));
        System.out.println("Output: " + Arrays.toString(result3));
        System.out.println("Expected: [2, 1]");
        System.out.println("Pass: " + Arrays.equals(result3, new int[]{2, 1}) + "\n");
    }
}
