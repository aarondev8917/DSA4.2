// https://www.scaler.com/academy/mentee-dashboard/class/408105/assignment/problems/9246

public class maximum_xor_subarray {
     /**
     * Approach 1: Brute Force Solution
     * Time Complexity: O(N^3) - Three nested loops
     * Space Complexity: O(1) - Constant extra space
     * 
     * This approach generates all possible subarrays and calculates XOR for each.
     * It's the most straightforward but inefficient solution.
     */
    public static int[] findMaxXORSubarrayBruteForce(int[] A) {
        int n = A.length;
        int maxXOR = Integer.MIN_VALUE;
        int start = 0, end = 0;
        
        // Generate all possible subarrays
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                // Calculate XOR for subarray A[i...j]
                int currentXOR = 0;
                for (int k = i; k <= j; k++) {
                    currentXOR ^= A[k];
                }
                
                // Update maximum XOR and indices if current XOR is greater
                // If XOR is same, prefer shorter length, then smaller starting index
                if (currentXOR > maxXOR || 
                    (currentXOR == maxXOR && (j - i + 1) < (end - start + 1)) ||
                    (currentXOR == maxXOR && (j - i + 1) == (end - start + 1) && i < start)) {
                    maxXOR = currentXOR;
                    start = i;
                    end = j;
                }
            }
        }
        
        // Return 1-based indices as required
        return new int[]{start + 1, end + 1};
    }


     /**
     * Approach 2: Improved Solution using Prefix XOR
     * Time Complexity: O(N^2) - Two nested loops
     * Space Complexity: O(N) - Prefix XOR array
     * 
     * This approach uses prefix XOR to calculate subarray XOR in O(1) time.
     * XOR[i...j] = prefixXOR[j] ^ prefixXOR[i-1]
     */
    public static int[] findMaxXORSubarrayImproved(int[] A){
        int n = A.length;

        // Calculate prefix XOR array
        int[] prefixXOR = new int[n + 1];
        prefixXOR[0] = 0; // Base case

        for(int i = 0; i < n; i++){
            prefixXOR[i + 1] = prefixXOR[i] ^ A[i];
        }

        int maxXOR = Integer.MIN_VALUE;
        int start = 0, end = 0;

        //Generate all possible subarrays using prefix XOR
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                //Calculate XOR for subarray A[i...j] using prefix XOR
                int currentXOR = prefixXOR[j + 1] ^ prefixXOR[i];

                //UPdate maximum XOR and indices
                if(currentXOR > maxXOR ||
                (currentXOR == maxXOR && (j - i + 1) < (end - start + 1)) ||
                (currentXOR == maxXOR && (j - i + 1) == (end - start + 1) && i < start)){
                    maxXOR = currentXOR;
                    start = i;
                    end = j;
                }
            }
        }

        return new int[]{start + 1, end + 1};
    }


    /**
     * Approach 3: Optimal Solution using Trie Data Structure
     * Time Complexity: O(N * 32) = O(N) - Linear time
     * Space Complexity: O(N * 32) = O(N) - Trie space
     * 
     * This approach uses a Trie to find the maximum XOR efficiently.
     * For each prefix XOR, we find the best complement in the Trie.
     */
    public static int[] findMaxXORSubarrayOptimal(int[] A){
        int n = A.length;

        // Calcualte prefix XOR array
        int[] prefixXOR = new int[n + 1];
        prefixXOR[0] = 0;

        for(int i = 0; i < n; i++){
            prefixXOR[i + 1] = prefixXOR[i] ^ A[i];
        }

        // Create Trie and find maximum XOR
        TrieNode root = new TrieNode();
        int maxXOR = Integer.MIN_VALUE;
        int start = 0, end = 0;

        // Insert 0(base case) into Trie
        insert(root, 0, 0);

        for(int i = 1; i <= n; i++){
            //Find maximum XOR for current prefix
            int currentXOR = prefixXOR[i];
            int[] result = findMaxXOR(root, currentXOR);
            int maxXORValue = result[0];
            int bestIndex = result[1];

            // Update maximum XOR and indices
            if (maxXORValue > maxXOR || 
                (maxXORValue == maxXOR && (i - 1 - bestIndex + 1) < (end - start + 1)) ||
                (maxXORValue == maxXOR && (i - 1 - bestIndex + 1) == (end - start + 1) && (bestIndex + 1) < start)) {
                maxXOR = maxXORValue;
                start = bestIndex + 1; // Convert to 1-based
                end = i; // Convert to 1-based
            }
            
            // Insert current prefix XOR into Trie
            insert(root, currentXOR, i - 1);
        }

        return new int[]{start, end};
    }

    // Trie Node class for optimal solution
    static class TrieNode{
        TrieNode[] children;

        public TrieNode(){
            children = new TrieNode[2]; // Binray trie(0 and 1)
        }
    }

    // Insert a number into Trie
    private static void insert(TrieNode root, int num, int index){
        TrieNode current = root;

        // Insert 32 bits (assuming 32-bit integers)
        for(int i = 31; i >= 0; i--){
            int bit = (num >> i) & 1;

            if(current.children[bit] == null){
                current.children[bit] = new TrieNode();
            }
            current = current.children[bit];
        }
    }

    // Find maximum XOR for a given number
    private static int[] findMaxXOR(TrieNode root, int num){
        TrieNOde current = root;
        int maxXOR = 0;
        int bestIndex = 0;

        for(int i = 31; i >= 0; i--){
            int bit = (num >> i) & 1;
            int oppositeBit = 1 - bit; // Opposite bit for maximum XOR

            // Try to go to opposite bit if available
            if(curernt.children[oppositeBit] != null){
                maxXOR |= (1 << i);
                current = current.children[oppositeBit];
            }else{
                current = current.children[bit];
            }
        }

        return new int[]{maxXOR, bestIndex};
    }
    
}

/**
 * 🎯 Mock Interview Conversation
Interviewer: "I'd like you to solve this maximum XOR subarray problem. Can you start by explaining your understanding of the problem?"
Candidate: "Sure! The problem asks us to find a subarray that has the maximum XOR value. Given an array A, I need to find indices L and R (1-based) such that the XOR of elements from A[L] to A[R] is maximum. If there are multiple subarrays with the same maximum XOR, I should return the one with minimum length, and if lengths are equal, the one with minimum starting index."
Interviewer: "Good understanding. Let's start with a brute force approach. How would you solve this?"
Candidate: "For the brute force approach, I would generate all possible subarrays and calculate the XOR for each one. Here's my approach:
Use three nested loops: outer loop for starting index, middle loop for ending index, and inner loop to calculate XOR
For each subarray A[i...j], calculate XOR by iterating from i to j
Keep track of the maximum XOR value and corresponding indices
Handle ties by preferring shorter length, then smaller starting index
Time complexity is O(N³) and space complexity is O(1)."
Interviewer: "Can you walk me through a dry run with the example [1, 4, 3]?"
Candidate: "Absolutely! Let me trace through it:
Subarray [1]: XOR = 1
Subarray [4]: XOR = 4
Subarray [3]: XOR = 3
Subarray [1,4]: XOR = 1^4 = 5
Subarray [4,3]: XOR = 4^3 = 7 ← Maximum!
Subarray [1,4,3]: XOR = 1^4^3 = 6
So the maximum XOR is 7 from subarray [4,3], which corresponds to indices [2,3] in 1-based indexing."
Interviewer: "Good! Now, can you think of an optimization?"
Candidate: "Yes! I can use prefix XOR to optimize the XOR calculation. The key insight is that XOR[i...j] = prefixXOR[j] ^ prefixXOR[i-1].
So instead of calculating XOR for each subarray in O(N) time, I can calculate it in O(1) time using the prefix XOR array. This reduces the time complexity from O(N³) to O(N²).
The algorithm would be:
Calculate prefix XOR array where prefixXOR[i] = A[0] ^ A[1] ^ ... ^ A[i-1]
For each subarray [i,j], XOR = prefixXOR[j+1] ^ prefixXOR[i]
Find the maximum XOR and corresponding indices"
Interviewer: "Excellent optimization! Can you think of an even better solution?"
Candidate: "Yes! I can use a Trie data structure to achieve O(N) time complexity. The key insight is that for each prefix XOR, I want to find the best complement that maximizes the XOR.
Here's the approach:
Calculate prefix XOR array
For each prefix XOR, insert it into a binary Trie
For each new prefix XOR, find the maximum XOR possible by traversing the Trie
The Trie helps us find the best complement in O(32) time (assuming 32-bit integers)
This gives us O(N * 32) = O(N) time complexity and O(N * 32) space complexity."
Interviewer: "That's a sophisticated solution! Can you explain how the Trie works for finding maximum XOR?"
Candidate: "Sure! The Trie stores numbers in binary representation. For each bit position, I try to go to the opposite bit to maximize XOR.
For example, if I have prefix XOR 5 (101 in binary) and want to find maximum XOR:
For bit 2: I have 1, so I try to find 0 in the Trie
For bit 1: I have 0, so I try to find 1 in the Trie
For bit 0: I have 1, so I try to find 0 in the Trie
If the opposite bit exists, I take that path and set the corresponding bit in my result. This ensures I get the maximum possible XOR value."
Interviewer: "Great explanation! What are the trade-offs between these three approaches?"
Candidate: "Let me break down the trade-offs:
Brute Force (O(N³), O(1)):
Pros: Simple to understand and implement
Cons: Very inefficient, only suitable for small arrays
Improved (O(N²), O(N)):
Pros: Much faster than brute force, still relatively simple
Cons: Still not optimal for large arrays
Optimal (O(N), O(N)):
Pros: Best time complexity, handles large arrays efficiently
Cons: More complex implementation, requires understanding of Trie data structure
For interviews, I'd recommend starting with the improved solution as it shows optimization thinking while remaining implementable under time pressure."
Interviewer: "Excellent analysis! You've demonstrated a clear progression from naive to optimal solutions. Well done!"
📊 Complexity Analysis Summary
Approach	Time Complexity	Space Complexity	Use Case
Brute Force	O(N³)	O(1)	Small arrays, educational purposes
Improved	O(N²)	O(N)	Medium arrays, interview optimization
Optimal	O(N)	O(N)	Large arrays, production systems
The optimal solution using Trie is the most efficient and suitable for handling the given constraints (N ≤ 100,000).



 */
