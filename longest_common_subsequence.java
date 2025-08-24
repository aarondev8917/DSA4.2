// https://www.scaler.com/academy/mentee-dashboard/class/408143/assignment/problems/4438

public class longest_common_subsequence {
     // ==================== APPROACH 1: BRUTE FORCE (RECURSIVE) ====================
    /**
     * Brute Force Approach using pure recursion
     * Time Complexity: O(2^(m+n)) - exponential due to overlapping subproblems
     * Space Complexity: O(m+n) - recursion stack depth
     * 
     * @param A First string
     * @param B Second string
     * @return Length of longest common subsequence
     */
    public static int longestCommonSubsequenceBruteForce(String A, String B) {
        return lcsRecursive(A, B, 0, 0);
    }
    
    private static int lcsRecursive(String A, String B, int i, int j) {
        // Base case: if we've reached the end of either string
        if (i >= A.length() || j >= B.length()) {
            return 0;
        }
        
        // If characters match, include this character in LCS
        if (A.charAt(i) == B.charAt(j)) {
            return 1 + lcsRecursive(A, B, i + 1, j + 1);
        }
        
        // If characters don't match, try both possibilities and take maximum
        int skipFromA = lcsRecursive(A, B, i + 1, j);  // Skip current char from A
        int skipFromB = lcsRecursive(A, B, i, j + 1);  // Skip current char from B
        
        return Math.max(skipFromA, skipFromB);
    }


        // ==================== APPROACH 2: MEMOIZATION (TOP-DOWN DP) ====================
    /**
     * Improved approach using memoization to avoid redundant calculations
     * Time Complexity: O(m*n) - each subproblem computed only once
     * Space Complexity: O(m*n) - memoization table + O(m+n) recursion stack
     * 
     * @param A First string
     * @param B Second string
     * @return Length of longest common subsequence
     */
    public static int longestCommonSubsequenceMemoization(String A, String B) {
        int m = A.length();
        int n = B.length();
        
        // Initialize memoization table with -1 (uncomputed state)
        int[][] memo = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j] = -1;
            }
        }
        
        return lcsMemoized(A, B, 0, 0, memo);
    }
    
    private static int lcsMemoized(String A, String B, int i, int j, int[][] memo) {
        // Base case: if we've reached the end of either string
        if (i >= A.length() || j >= B.length()) {
            return 0;
        }
        
        // If already computed, return cached result
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        
        int result;
        
        // If characters match, include this character in LCS
        if (A.charAt(i) == B.charAt(j)) {
            result = 1 + lcsMemoized(A, B, i + 1, j + 1, memo);
        } else {
            // If characters don't match, try both possibilities and take maximum
            int skipFromA = lcsMemoized(A, B, i + 1, j, memo);
            int skipFromB = lcsMemoized(A, B, i, j + 1, memo);
            result = Math.max(skipFromA, skipFromB);
        }
        
        // Store result in memo table and return
        memo[i][j] = result;
        return result;
    }

    // ==================== APPROACH 3: OPTIMAL (BOTTOM-UP DP) ====================
    /**
     * Optimal approach using bottom-up dynamic programming
     * Time Complexity: O(m*n) - single pass through the DP table
     * Space Complexity: O(m*n) - DP table storage
     * 
     * @param A First string
     * @param B Second string
     * @return Length of longest common subsequence
     */
    public static int longestCommonSubsequenceOptimal(String A, String B) {
        int m = A.length();
        int n = B.length();
        
        // Create DP table where dp[i][j] represents LCS length for A[0...i-1] and B[0...j-1]
        int[][] dp = new int[m + 1][n + 1];
        
        // Fill the DP table bottom-up
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                // If characters match, add 1 to diagonal value
                if (A.charAt(i - 1) == B.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Take maximum of excluding current character from either string
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        return dp[m][n];
    }

    // ==================== SPACE OPTIMIZED VERSION ====================
    /**
     * Space-optimized version using only two rows
     * Time Complexity: O(m*n)
     * Space Complexity: O(min(m,n)) - only two arrays needed
     */
    public static int longestCommonSubsequenceSpaceOptimized(String A, String B){
        int m = A.length();
        int n = B.length();

        // Ensure A is the shorter string for space optimization
        if(m > n){
            return longestCommonSubsequencceSpaceOptimized(B, A);
        }

        // Use two arrays instead of full matrix
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(A.charAt(i - 1) == B.charAt(j - 1)){
                    curr[j] = prev[j - 1] + 1;
                }else{
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }

            // Swap arrays for next iteration
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];

        
    }

    // ==================== DRY RUN EXAMPLE ====================
    /**
     * Dry run example for A = "abbcdgf", B = "bbadcgf"
     * Expected LCS: "bbcgf" with length 5
     * 
     * DP Table construction:
     *     ""  b  b  a  d  c  g  f
     * ""   0  0  0  0  0  0  0  0
     * a    0  0  0  1  1  1  1  1
     * b    0  1  1  1  1  1  1  1
     * b    0  1  2  2  2  2  2  2
     * c    0  1  2  2  2  3  3  3
     * d    0  1  2  2  3  3  3  3
     * g    0  1  2  2  3  3  4  4
     * f    0  1  2  2  3  3  4  5
     */
    
    // ==================== TEST METHODS ====================
    public static void testAllApproaches() {
        String A1 = "abbcdgf";
        String B1 = "bbadcgf";
        
        String A2 = "aaaaaa";
        String B2 = "ababab";
        
        System.out.println("=== Test Case 1: A = \"" + A1 + "\", B = \"" + B1 + "\" ===");
        System.out.println("Brute Force: " + longestCommonSubsequenceBruteForce(A1, B1));
        System.out.println("Memoization: " + longestCommonSubsequenceMemoization(A1, B1));
        System.out.println("Optimal DP: " + longestCommonSubsequenceOptimal(A1, B1));
        System.out.println("Space Optimized: " + longestCommonSubsequenceSpaceOptimized(A1, B1));
        
        System.out.println("\n=== Test Case 2: A = \"" + A2 + "\", B = \"" + B2 + "\" ===");
        System.out.println("Brute Force: " + longestCommonSubsequenceBruteForce(A2, B2));
        System.out.println("Memoization: " + longestCommonSubsequenceMemoization(A2, B2));
        System.out.println("Optimal DP: " + longestCommonSubsequenceOptimal(A2, B2));
        System.out.println("Space Optimized: " + longestCommonSubsequenceSpaceOptimized(A2, B2));
    }
    
    public static void main(String[] args) {
        testAllApproaches();
    }


}


/**
 * Mock Interview Conversation
Interviewer: Great! I can see you've implemented the Longest Common Subsequence problem. Can you walk me through your approach and explain the three different solutions you've provided?
Candidate: Absolutely! I've solved this classic dynamic programming problem using three progressive approaches, each improving upon the previous one.
Interviewer: Excellent structure. Let's start with your brute force approach. Can you explain the logic?
Candidate: Sure! The brute force approach uses pure recursion. At each step, I have two pointers i and j for strings A and B respectively. If the characters match, I include that character in the LCS and move both pointers forward. If they don't match, I explore both possibilities - skipping the current character from either string A or B - and take the maximum result.
The time complexity is O(2^(m+n)) because for each position, we're making two recursive calls, leading to an exponential explosion. The space complexity is O(m+n) due to the recursion stack depth.
Interviewer: I see the exponential time complexity issue. How did you address this in your second approach?
Candidate: Great question! The key insight is that the brute force approach has overlapping subproblems. For example, when computing LCS for positions (i,j), we might compute the same subproblem multiple times through different recursive paths.
My memoization approach solves this by caching results in a 2D array. Once we compute LCS for any (i,j) pair, we store it and reuse it later. This reduces our time complexity from exponential to O(mn) since each subproblem is computed only once. The space complexity becomes O(mn) for the memoization table plus O(m+n) for the recursion stack.
Interviewer: That's a significant improvement! Now tell me about your optimal solution.
Candidate: The optimal approach uses bottom-up dynamic programming, eliminating recursion entirely. I create a DP table where dp[i][j] represents the LCS length for the first i characters of string A and first j characters of string B.
The recurrence relation is:
If characters match: dp[i][j] = dp[i-1][j-1] + 1
If they don't match: dp[i][j] = max(dp[i-1][j], dp[i][j-1])
This maintains O(mn) time complexity but eliminates the recursion overhead, making it more efficient in practice. The space is still O(mn) for the DP table.
Interviewer: Impressive! I notice you also included a space-optimized version. Can you explain that?
Candidate: Absolutely! Since we only need the previous row to compute the current row in our DP table, we can optimize space from O(mn) to O(min(m,n)) by using just two arrays. I ensure the shorter string is used as the outer loop to minimize space usage.
This is particularly valuable when dealing with very long strings where memory might be a constraint.
Interviewer: Excellent optimization thinking! Can you walk me through a dry run example?
Candidate: Of course! Let's trace through A = "abbcdgf" and B = "bbadcgf":
For the DP approach, I build this table:
Apply to longest_comm...
The final answer is 5, corresponding to the LCS "bbcgf".
Interviewer: Perfect! How would you handle edge cases and what's the practical choice between these approaches?
Candidate: Great question! For edge cases:
Empty strings return 0 (handled by base cases)
Single character strings work correctly
Identical strings return the string length
Completely different strings return 0
For practical choice:
Brute force: Only for very small inputs or educational purposes
Memoization: Good when you need the recursive structure for other requirements
Bottom-up DP: Best general-purpose solution - clean, efficient, and easy to extend
Space-optimized: When memory is critical and you only need the length (not the actual LCS)
Interviewer: What if I asked you to return the actual LCS string, not just the length?
Candidate: Excellent follow-up! For that, I'd modify the bottom-up DP approach to include backtracking. After building the DP table, I'd trace back from dp[m][n] to reconstruct the actual subsequence by following the decisions that led to each cell's value.
Interviewer: Outstanding! Your solution demonstrates strong understanding of dynamic programming principles, optimization techniques, and practical considerations. The progressive approach from brute force to optimal shows excellent problem-solving methodology.
This comprehensive solution showcases all the key aspects interviewers look for: multiple approaches, complexity analysis, clean code structure, and the ability to optimize both time and space complexity!

     ""  b  b  a  d  c  g  f
""    0  0  0  0  0  0  0  0
a     0  0  0  1  1  1  1  1
b     0  1  1  1  1  1  1  1
b     0  1  2  2  2  2  2  2
c     0  1  2  2  2  3  3  3
d     0  1  2  2  3  3  3  3
g     0  1  2  2  3  3  4  4
f     0  1  2  2  3  3  4  5

The final answer is 5, corresponding to the LCS "bbcgf".
Interviewer: Perfect! How would you handle edge cases and what's the practical choice between these approaches?
Candidate: Great question! For edge cases:
Empty strings return 0 (handled by base cases)
Single character strings work correctly
Identical strings return the string length
Completely different strings return 0
For practical choice:
Brute force: Only for very small inputs or educational purposes
Memoization: Good when you need the recursive structure for other requirements
Bottom-up DP: Best general-purpose solution - clean, efficient, and easy to extend
Space-optimized: When memory is critical and you only need the length (not the actual LCS)
Interviewer: What if I asked you to return the actual LCS string, not just the length?
Candidate: Excellent follow-up! For that, I'd modify the bottom-up DP approach to include backtracking. After building the DP table, I'd trace back from dp[m][n] to reconstruct the actual subsequence by following the decisions that led to each cell's value.
Interviewer: Outstanding! Your solution demonstrates strong understanding of dynamic programming principles, optimization techniques, and practical considerations. The progressive approach from brute force to optimal shows excellent problem-solving methodology.
This comprehensive solution showcases all the key aspects interviewers look for: multiple approaches, complexity analysis, clean code structure, and the ability to optimize both time and space complexity!


 */