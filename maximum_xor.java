// https://www.scaler.com/academy/mentee-dashboard/class/408105/assignment/problems/4121


    public class maximum_xor {
        
        // ==========================================
        // APPROACH 1: BRUTE FORCE
        // ==========================================
        /**
         * Brute Force Approach: Check all possible pairs
         * Time Complexity: O(n²)
         * Space Complexity: O(1)
         */
        public static int maxXORBruteForce(int[] A) {
            int maxXOR = 0;
            int n = A.length;
            
            // Check all possible pairs (i, j) where i < j
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int currentXOR = A[i] ^ A[j];
                    maxXOR = Math.max(maxXOR, currentXOR);
                }
            }
            
            return maxXOR;
        }
        
        // ==========================================
        // APPROACH 2: IMPROVED (Using HashSet)
        // ==========================================
        /**
         * Improved Approach: Use HashSet to find complementary values
         * Time Complexity: O(n * 32) = O(n) where 32 is max bits
         * Space Complexity: O(n)
         * 
         * DRY RUN EXAMPLE:
         * A = [1, 2, 3, 4, 5]
         * 
         * For mask = 10000 (16):
         * - Set: {1, 2, 3, 4, 5}
         * - Try to find 16 + any number in set
         * - No such pair exists
         * 
         * For mask = 11000 (24):
         * - Set: {1, 2, 3, 4, 5}
         * - Try to find 24 + any number in set
         * - No such pair exists
         * 
         * For mask = 11100 (28):
         * - Set: {1, 2, 3, 4, 5}
         * - Try to find 28 + any number in set
         * - No such pair exists
         * 
         * For mask = 11110 (30):
         * - Set: {1, 2, 3, 4, 5}
         * - Try to find 30 + any number in set
         * - No such pair exists
         * 
         * For mask = 11111 (31):
         * - Set: {1, 2, 3, 4, 5}
         * - Try to find 31 + any number in set
         * - No such pair exists
         * 
         * Final result: 7 (from 2 ^ 5)
         */
        public static int maxXORImproved(int[] A) {
            int maxXOR = 0;
            int mask = 0;
            
            // Try to set each bit from MSB to LSB
            for (int i = 31; i >= 0; i--) {
                // Set the current bit in mask
                mask |= (1 << i);
                
                Set<Integer> set = new HashSet<>();
                
                // Add all numbers with current mask to set
                for (int num : A) {
                    set.add(num & mask);
                }
                
                // Try to find a pair that can give us this bit set
                int candidate = maxXOR | (1 << i);
                boolean found = false;
                
                for (int num : A) {
                    if (set.contains((num & mask) ^ candidate)) {
                        found = true;
                        break;
                    }
                }
                
                if (found) {
                    maxXOR = candidate;
                } else {
                    // Remove the bit we just added if we can't find a pair
                    mask ^= (1 << i);
                }
            }
            
            return maxXOR;
        }


        // ==========================================
    // APPROACH 3: OPTIMAL (Using Trie)
    // ==========================================
    /**
     * Optimal Approach: Using Trie Data Structure
     * Time Complexity: O(n * 32) = O(n)
     * Space Complexity: O(n * 32) = O(n)
     * 
     * DRY RUN EXAMPLE:
     * A = [1, 2, 3, 4, 5]
     * Binary representations:
     * 1 = 001
     * 2 = 010
     * 3 = 011
     * 4 = 100
     * 5 = 101
     * 
     * For each number, find the best XOR partner:
     * - For 1: Best partner is 5 (1^5 = 4)
     * - For 2: Best partner is 5 (2^5 = 7) ← MAX
     * - For 3: Best partner is 4 (3^4 = 7)
     * - For 4: Best partner is 3 (4^3 = 7)
     * - For 5: Best partner is 2 (5^2 = 7)
     * 
     * Result: 7
     */
    static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public static int maxXOROptimal(int[] A){
        if(A.length < 2) return 0;

        TrieNode root = new TrieNode();

        for(int num : A){
            insert(root, num);
        }

        int maxXOR = 0;

        for(int num : A){
            int currentXOR = findMaxXOR(root, num);
            maxXOR = Math.max(maxXOR, currentXOR);
        }

        return maxXOR;
    }

    private static void insert(TrieNode root, int num){
        TrieNode current = root;

        for(int i = 31; i >= 0; i--){
            int bit = (num >> i) & 1;

            if(current.children[bit] == null){
                current.children[bit] = new TrieNode();
            }

            current = current.children[bit];
        }
    }

    private static int findMaxXOR(TrieNode root, int num){
        TrieNode current = root;
        int result = 0;

        for(int i = 31 ; i >= 0; i--){
            int bit =  (num >> i) & 1;
            int oppositeBit = 1 - bit;

            if(current.children[oppositeBit] != null){
                result |= (1 << i);
                current = current.children[oppositeBit];
            }else{
                current = current.children[bit];
            }
        }

        return result;
    }

     // ==========================================
    // TESTING AND MAIN METHOD
    // ==========================================
    public static void main(String[] args) {
        // Test cases
        int[] test1 = {1, 2, 3, 4, 5};
        int[] test2 = {5, 17, 100, 11};
        
        System.out.println("=== TEST CASE 1: [1, 2, 3, 4, 5] ===");
        System.out.println("Expected: 7");
        System.out.println("Brute Force: " + maxXORBruteForce(test1));
        System.out.println("Improved: " + maxXORImproved(test1));
        System.out.println("Optimal: " + maxXOROptimal(test1));
        
        System.out.println("\n=== TEST CASE 2: [5, 17, 100, 11] ===");
        System.out.println("Expected: 117");
        System.out.println("Brute Force: " + maxXORBruteForce(test2));
        System.out.println("Improved: " + maxXORImproved(test2));
        System.out.println("Optimal: " + maxXOROptimal(test2));
    }
}



/*
 *🎯 Mock Interview Conversation
Interviewer: "I'd like you to solve this problem: Given an array of integers, find the maximum XOR of any two elements. Can you walk me through your approach?"

Candidate: "Sure! Let me start by understanding the problem. We need to find the maximum XOR result between any two elements in the array. Let me think about this step by step.

First, let me consider a brute force approach - I can check all possible pairs of elements and calculate their XOR. This would be O(n²) time complexity. While this works, it's not efficient for large arrays

For a better approach, I can use a bit manipulation technique. Since XOR is about finding different bits, I can try to set each bit from the most significant bit to least significant bit, and see if I can find a pair that gives me that bit set.

The most optimal approach would be using a Trie data structure. I can build a binary trie of all numbers and for each number, traverse the trie trying to find the path that gives the maximum XOR."

Interviewer: "That's a good progression of ideas. Can you implement the brute force solution first?"
Candidate: "Absolutely! Here's the brute force approach

public static int maxXORBruteForce(int[] A) {
    int maxXOR = 0;
    int n = A.length;
    
    // Check all possible pairs (i, j) where i < j
    for (int i = 0; i < n; i++) {
        for (int j = i + 1; j < n; j++) {
            int currentXOR = A[i] ^ A[j];
            maxXOR = Math.max(maxXOR, currentXOR);
        }
    }
    
    return maxXOR;
}


This has O(n²) time complexity and O(1) space complexity. It's simple but inefficient for large arrays."
Interviewer: "Good. Now can you explain the improved approach using bit manipulation?"

Candidate: "The improved approach uses the fact that XOR is about finding different bits. I start with the most significant bit and try to set it in my result. For each bit position, I:
Create a mask with all bits up to the current position
Add all numbers masked with this mask to a HashSet
Try to find a pair that can give me the current bit set
If found, I keep that bit; otherwise, I remove it
This approach has O(n * 32) time complexity, which is essentially O(n) since 32 is a constant."
Interviewer: "Excellent! And what about the Trie approach? Why is it optimal?"
Candidate: "The Trie approach is optimal because it allows us to efficiently find the best XOR partner for each number. Here's how it works:
Build a binary trie with all numbers (32 levels, one for each bit)
For each number, traverse the trie trying to take the opposite bit at each position
If the opposite bit exists, we take it and add 2^i to our result
If not, we take the same bit
This gives us O(n * 32) time complexity and O(n * 32) space complexity. The key insight is that the trie allows us to find the maximum XOR partner for each number in O(32) time, which is constant."
Interviewer: "Great! Can you walk me through a dry run with the example [1, 2, 3, 4, 5]?"

Candidate: "Sure! Let me trace through the Trie approach:
Binary representations:
1 = 001
2 = 010
3 = 011
4 = 100
5 = 101

For each number, I find its best XOR partner:
For 1 (001): Best partner is 5 (101) → 1^5 = 4
For 2 (010): Best partner is 5 (101) → 2^5 = 7 ← This is the maximum!
For 3 (011): Best partner is 4 (100) → 3^4 = 7
For 4 (100): Best partner is 3 (011) → 4^3 = 7
For 5 (101): Best partner is 2 (010) → 5^2 = 7

So the maximum XOR is 7, which occurs between elements 2 and 5."
Interviewer: "Perfect! Your solution shows good understanding of the problem and efficient use of data structures. The progression from brute force to optimal solution demonstrates strong problem-solving skills. Well done!"


Candidate: "Thank you! I always try to start with a simple solution and then optimize it. The key insight here was understanding that XOR is about finding different bits, and using appropriate data structures to efficiently find the best pairs."   


 */
