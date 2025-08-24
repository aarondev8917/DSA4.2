// https://www.scaler.com/academy/mentee-dashboard/class/408105/homework/problems/6288

public class xor_triplets {
     // Approach 1: Brute Force Solution
    // Time Complexity: O(n³) - Three nested loops
    // Space Complexity: O(1) - Only using constant extra space
    public static int countPowerTripletsBruteForce(int[] A) {
        int n = A.length;
        int count = 0;
        final int MOD = 1000000007;
        
        // Try all possible triplets (i, j, k) where i < j <= k
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                for (int k = j; k <= n; k++) {
                    // Calculate XOR from A[i] to A[j-1]
                    int leftXOR = 0;
                    for (int x = i; x < j; x++) {
                        leftXOR ^= A[x];
                    }
                    
                    // Calculate XOR from A[j] to A[k-1]
                    int rightXOR = 0;
                    for (int x = j; x < k; x++) {
                        rightXOR ^= A[x];
                    }
                    
                    // Check if leftXOR equals rightXOR
                    if (leftXOR == rightXOR) {
                        count = (count + 1) % MOD;
                    }
                }
            }
        }
        
        return count;
    }

    // Approach 2: Improved Solution using Prefix XOR
    // Time Complexity: O(n²) - Two nested loops with O(1) XOR calculation
    // Space Complexity: O(n) - Prefix XOR array
    public static int countPowerTripletsImproved(int[] A) {
        int n = A.length;
        int count = 0;
        final int MOD = 1000000007;
        
        // Create prefix XOR array for O(1) range XOR queries
        int[] prefixXOR = new int[n + 1];
        prefixXOR[0] = 0;
        for (int i = 0; i < n; i++) {
            prefixXOR[i + 1] = prefixXOR[i] ^ A[i];
        }
        
        // Try all possible triplets (i, j, k) where i < j <= k
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                for (int k = j; k <= n; k++) {
                    // Calculate XOR from A[i] to A[j-1] using prefix XOR
                    int leftXOR = prefixXOR[j] ^ prefixXOR[i];
                    
                    // Calculate XOR from A[j] to A[k-1] using prefix XOR
                    int rightXOR = prefixXOR[k] ^ prefixXOR[j];
                    
                    // Check if leftXOR equals rightXOR
                    if (leftXOR == rightXOR) {
                        count = (count + 1) % MOD;
                    }
                }
            }
        }
        
        return count;
    }


     // Approach 3: Optimal Solution using HashMap
    // Time Complexity: O(n²) - Two nested loops with O(1) HashMap operations
    // Space Complexity: O(n) - HashMap to store XOR frequencies
    public static int countPowerTripletsOptimal(int[] A) {
        int n = A.length;
        int count = 0;
        final int MOD = 1000000007;
        
        // Create prefix XOR array
        int[] prefixXOR = new int[n + 1];
        prefixXOR[0] = 0;
        for (int i = 0; i < n; i++) {
            prefixXOR[i + 1] = prefixXOR[i] ^ A[i];
        }
        
        // For each position j, find all pairs (i, k) where XOR[i..j-1] = XOR[j..k-1]
        for (int j = 1; j <= n; j++) {
            // HashMap to store frequency of XOR values
            Map<Integer, Integer> xorFreq = new HashMap<Integer, Integer>();
            
            // Check all possible i values (left part)
            for (int i = 0; i < j; i++) {
                int leftXOR = prefixXOR[j] ^ prefixXOR[i];
                // Java 1.7 compatible way to increment frequency
                if (xorFreq.containsKey(leftXOR)) {
                    xorFreq.put(leftXOR, xorFreq.get(leftXOR) + 1);
                } else {
                    xorFreq.put(leftXOR, 1);
                }
            }
            
            // Check all possible k values (right part) and count matches
            for (int k = j; k <= n; k++) {
                int rightXOR = prefixXOR[k] ^ prefixXOR[j];
                // Java 1.7 compatible way to get frequency with default
                Integer freq = xorFreq.get(rightXOR);
                if (freq != null) {
                    count = (count + freq) % MOD;
                }
            }
        }
        
        return count;
    }


}


/**
 * Dry-Run Examples
Example 1: A = [5, 2, 7]
Brute Force Walkthrough:
For triplet (1, 2, 3): leftXOR = 5, rightXOR = 2^7 = 5 ✓
For triplet (1, 3, 3): leftXOR = 5^2 = 7, rightXOR = 7 ✓
Total: 2 power triplets
Optimal Solution Walkthrough:
Prefix XOR: [0, 5, 7, 0]
For j=1: Check i=0, k=1,2,3
For j=2: Check i=0,1, k=2,3
For j=3: Check i=0,1,2, k=3
Example 2: A = [1, 2, 3]
Brute Force Walkthrough:
For triplet (1, 2, 3): leftXOR = 1, rightXOR = 2^3 = 1 ✓
For triplet (1, 3, 3): leftXOR = 1^2 = 3, rightXOR = 3 ✓
Total: 2 power triplets
🎭 Mock Interview Simulation
Interviewer: "Hi! I'd like you to solve this XOR triplets problem. Can you walk me through your approach?"
Candidate: "Thank you! Let me start by understanding the problem clearly. We need to find all triplets (i, j, k) where the XOR of elements from i to j-1 equals the XOR of elements from j to k-1.
I'll start with a brute force approach to ensure I understand the problem correctly, then optimize it."
Interviewer: "Great! What's your brute force solution?"
Candidate: "For the brute force approach, I'll use three nested loops:
Outer loop for i (0 to n-1)
Middle loop for j (i+1 to n)
Inner loop for k (j to n)
For each triplet, I calculate the XOR of the left part (A[i] to A[j-1]) and right part (A[j] to A[k-1]) and check if they're equal.
Time Complexity: O(n³) due to three nested loops
Space Complexity: O(1) as I only use constant extra space
This gives us a baseline solution that's correct but inefficient."
Interviewer: "Good! Can you optimize this?"
Candidate: "Yes! The main inefficiency is recalculating XOR ranges repeatedly. I can use a prefix XOR array to get range XOR in O(1) time.
Improved Approach:
Build prefix XOR array where prefixXOR[i] = XOR of elements from index 0 to i-1
For any range [l, r), XOR = prefixXOR[r] ^ prefixXOR[l]
This reduces the XOR calculation from O(n) to O(1) per range
Time Complexity: O(n²) - still three loops but O(1) XOR calculation
Space Complexity: O(n) for the prefix array
This is much better than the brute force approach!"
Interviewer: "Excellent optimization! Can you do even better?"
Candidate: "Absolutely! I can use a HashMap to further optimize. The key insight is that for a given j, I need to find all pairs (i, k) where XOR[i..j-1] = XOR[j..k-1].
Optimal Approach:
For each position j, I'll use a HashMap to store the frequency of XOR values from the left side
Then for each k on the right side, I check how many times that XOR value appears on the left
This eliminates the third loop by using HashMap lookup
Time Complexity: O(n²) - two nested loops with O(1) HashMap operations
Space Complexity: O(n) for both prefix array and HashMap
The HashMap approach is the most efficient because it leverages the fact that we're looking for equal XOR values rather than checking each triplet individually."
Interviewer: "Very impressive! What are the trade-offs between these approaches?"
Candidate: "Great question! Let me break down the trade-offs:
Brute Force:
✅ Simple to understand and implement
✅ No extra space needed
❌ Very slow - O(n³) won't work for large inputs
❌ Redundant calculations
Improved (Prefix XOR):
✅ Much faster than brute force
✅ Easy to understand the optimization
✅ Still relatively simple to implement
❌ Still O(n²) which might be too slow for very large inputs
❌ Uses O(n) extra space
Optimal (HashMap):
✅ Fastest practical solution - O(n²)
✅ Elegant use of data structures
✅ Handles large inputs efficiently
❌ Slightly more complex to understand
❌ Uses O(n) extra space
❌ HashMap operations have some overhead
For this problem with N ≤ 100,000, the optimal solution is definitely the way to go in a real interview!"
Interviewer: "Perfect! Your progression from brute force to optimal solution shows excellent problem-solving skills. The use of prefix XOR and HashMap demonstrates strong algorithmic thinking. Great job!"
Candidate: "Thank you! I always try to start with a working solution first, then optimize step by step. This approach helps me catch edge cases early and ensures I have a correct baseline before making optimizations."
🎯 Key Takeaways
Start Simple: Always begin with a brute force solution to understand the problem
Identify Bottlenecks: Look for redundant calculations (like repeated XOR computations)
Use Data Structures: HashMaps can eliminate loops by providing O(1) lookups
Prefix Arrays: Excellent for range queries and cumulative operations
Trade-off Analysis: Consider time vs space complexity and implementation complexity
The optimal solution demonstrates how combining prefix arrays with HashMaps can create efficient algorithms for range-based problems!
 */



 /**
  * boolean checkBit(int num, int i) {
        return (((num>>i)&1)==1);
    }
    class Pair {
        int count;
        int sum;
        Pair(int x, int y) {
            count = x;
            sum = y;
        }
    }
    class TrieNode {
        TrieNode[] children;
        int count;
        int sum;
        TrieNode() {
            children = new TrieNode[2];
            count = 0;
            sum = 0;
        }
    }
    TrieNode root;
    void insert(int num, int index) {
        TrieNode temp = root;
        for(int i=30; i>=0; i--) {
            if(checkBit(num,i)) {
                if(temp.children[1]==null) temp.children[1] = new TrieNode();
                temp = temp.children[1];
            }else {
                if(temp.children[0]==null) temp.children[0] = new TrieNode();
                temp = temp.children[0];
            }
        }
        temp.count = 1;
        temp.sum = index+1;
    }

    Pair search(int num, int index) {
        TrieNode temp = root;
        for(int i=30; i>=0; i--) {
            if(checkBit(num,i)) {
                if(temp.children[1]==null) return null;
                temp = temp.children[1];
            }else {
                if(temp.children[0]==null) return null;
                temp = temp.children[0];
            }
        }
        Pair pair = new Pair(temp.count, temp.sum);
        temp.count = temp.count+1;
        temp.sum = temp.sum+index+1;
        return pair;
    }

    public int solve(int[] A) {
        root = new TrieNode();
        int ans = 0, preXor = 0, mod = 1000000007;
        insert(0,-1);
        for(int i=0; i<A.length; i++) {
            preXor = preXor ^ A[i];
            Pair curr = search(preXor,i);
            if(curr==null) insert(preXor,i);
            else {
                int val = ((i*curr.count)-curr.sum+mod)%mod;
                ans = (ans+val)%mod;
            }
        }
        return ans;
    }

    The above solution worked for the given problem was from scaler discussion
  */