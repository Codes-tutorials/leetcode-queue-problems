import java.util.*;

/**
 * LeetCode 649: Dota2 Senate
 * 
 * Problem: In the world of Dota2, there are two parties: the Radiant and the Dire.
 * The senate consists of senators from two parties. Now the senate wants to make a decision about a game rule change.
 * The voting for this change is a round-based procedure. In each round, each senator can exercise one vote.
 * The vote can be either to ban one senator from the opposing party or to postpone the decision to the next round.
 * 
 * Constraints:
 * - 1 <= senate.length <= 10^4
 * - senate[i] is either 'R' or 'D'
 * 
 * Time Complexity: O(n) - queue operations
 * Space Complexity: O(n) - queue storage
 */
public class Dota2Senate {
    
    public static String predictPartyVictory(String senate) {
        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();
        
        // Store indices of each party
        for (int i = 0; i < senate.length(); i++) {
            if (senate.charAt(i) == 'R') {
                radiant.offer(i);
            } else {
                dire.offer(i);
            }
        }
        
        // Simulate voting process
        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.poll();
            int d = dire.poll();
            
            // The one with smaller index votes first and bans the other
            if (r < d) {
                radiant.offer(r + senate.length());
            } else {
                dire.offer(d + senate.length());
            }
        }
        
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
    
    public static void main(String[] args) {
        // Test case 1: Radiant wins
        String senate1 = "RD";
        String result1 = predictPartyVictory(senate1);
        System.out.println("Test 1 - Input: " + senate1);
        System.out.println("Output: " + result1);
        System.out.println("Expected: Radiant");
        System.out.println("Pass: " + result1.equals("Radiant") + "\n");
        
        // Test case 2: Dire wins
        String senate2 = "RDD";
        String result2 = predictPartyVictory(senate2);
        System.out.println("Test 2 - Input: " + senate2);
        System.out.println("Output: " + result2);
        System.out.println("Expected: Dire");
        System.out.println("Pass: " + result2.equals("Dire") + "\n");
        
        // Test case 3: Complex scenario
        String senate3 = "RDDRDR";
        String result3 = predictPartyVictory(senate3);
        System.out.println("Test 3 - Input: " + senate3);
        System.out.println("Output: " + result3);
        System.out.println("Expected: Radiant");
        System.out.println("Pass: " + result3.equals("Radiant") + "\n");
    }
}
