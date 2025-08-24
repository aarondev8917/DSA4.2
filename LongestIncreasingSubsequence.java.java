// https://www.scaler.com/academy/mentee-dashboard/class/408029/assignment/problems/4

import java.util.*;


/**
 * Longest Increasing Subsequence (LIS) Problem
 * 
 * Problem: Find the length of the longest increasing subsequence in an array
 * where elements are in strictly increasing order.
 * 
 * Example: [1, 2, 1, 5] -> LIS = 3 ([1, 2, 5])
 * Example: [0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15] -> LIS = 6
 */

public class LongestIncreasingSubsequence {
        /**
     * APPROACH 1: BRUTE FORCE (RECURSIVE)
     * 
     * Time Complexity: O(2^n) - Exponential due to all possible subsequences
     * Space Complexity: O(n) - Recursion stack depth
     * 
     * Logic: For each element, we have two choices:
     * 1. Include it in the subsequence (if it's greater than previous)
     * 2. Exclude it from the subsequence
     * 
     * Dry Run for [1, 2, 1, 5]:
     * - Start with index 0, prev = -1
     * - At index 0 (value 1): include (1 > -1) -> recurse with [2,1,5], prev=1
     * - At index 1 (value 2): include (2 > 1) -> recurse with [1,5], prev=2  
     * - At index 2 (value 1): exclude (1 <= 2) -> recurse with [5], prev=2
     * - At index 3 (value 5): include (5 > 2) -> recurse with [], prev=5
     * - Result: 3 (path: 1->2->5)
     */

     public static int longestIncreasingSubsequenceBruteForce(int[] nums){
        if(nums == null || nums.length == 0) return 0
        return lisBruteForceHelper(nums, 0, Integer.MIN_VALUE);
     }

     private static int lisBruteForceHelper(int[] nums, int index, int prev){
        // Base case: reached end of array
        if(index == nums.length){
            return 0;
        }

        // Choice 1: Don't include current element
        int exclude = lisBruteForceHelper(nums, index + 1, prev);

        // Choice 2: Include current element (if it's greater than previous)
        int include = 0;
        if(nums[index] > prev){
            include = 1 + lisBruteForceHelper(nums, index + 1, nums[index]);
        }

        // Return maximum of both choices
        return Math.max(include, exclude);
     }

/**
     * APPROACH 2: IMPROVED (DYNAMIC PROGRAMMING - MEMOIZATION)
     * 
     * Time Complexity: O(n^2) - Each state is computed once
     * Space Complexity: O(n^2) - Memoization table
     * 
     * Logic: Cache results of subproblems to avoid redundant calculations.
     * Use a 2D array to store results for each (index, prevIndex) combination.
     * 
     * Dry Run for [1, 2, 1, 5]:
     * - memo[i][j] represents LIS starting from index i with previous element at index j
     * - memo[0][-1] = max(include nums[0], exclude nums[0])
     * - include: 1 + memo[1][0] (if nums[0] > nums[-1])
     * - exclude: memo[1][-1]
     * - Continue until all states are filled
     */
    public static int longestIncreasingSubsequencceImproved(int[] nums){
        if(nums == null || nums.length == 0) return 0;

        // memo[i][j] = LIS starting from index i with previous element at index j
        int[][] memo = new int[nums.length][nums.length + 1];
        for(int[] row : memo){
            Arrays.fill(row, -1);
        }

        return lisImprovedHelper(nums, 0, -1, memo);
    }

    private static int lisImprovedHelper(int[] nums, int index, int prevIndex, int[][] memo){
        //  Base case
        if(index == nums.length){
            return 0;
        }

        // Check if result is already computed
        if(memo[index][prevIndex + 1] != -1){
            return memo[index][prevIndex + 1];
        }

        // Don't incllude current element
        int exclude = lisImprovedHelper(nums, index + 1, prevIndex, memo);

        // Include current element (if it's greater than previous)
        int include = 0;
        if(prevIndex == -1 || nums[index] > nums[prevIndex]){
            include = 1 + lisImprovedHelper(nums, index + 1, index, memo);
        }

        // Store and return result
        memo[index][prevIndex + 1] = Math.max(include, exclude);
        return memo[index][prevIndex + 1];
    }

    /**
     * APPROACH 3: OPTIMAL (DYNAMIC PROGRAMMING - TABULATION)
     * 
     * Time Complexity: O(n^2)
     * Space Complexity: O(n)
     * 
     * Logic: Build solution bottom-up using a 1D array.
     * dp[i] = length of LIS ending at index i
     * For each element, check all previous elements and update dp[i]
     * 
     * Dry Run for [1, 2, 1, 5]:
     * - dp[0] = 1 (LIS ending at index 0)
     * - dp[1] = max(1, dp[0] + 1) = 2 (2 > 1, so can extend)
     * - dp[2] = 1 (1 <= 2, can't extend, start new)
     * - dp[3] = max(1, dp[0] + 1, dp[1] + 1, dp[2] + 1) = 3 (5 > all previous)
     * - Result: max(dp) = 3
     */
    public static int longestIncreasingSubsequenceOptimal(int[] nums){
        if(nums == null || nums.length == 0) return 0;

        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // Each element is a LIS of length 1

        int maxLength = 1;

        // For each element, check all previous elements
        for(int i = 1; i < n; i++){
            for(int j = 0; j < i; j++){
               // If current element is greater than previous, extend the subsequence
               if(nums[i] > nums[j]){
                 dp[i] = Math.max(dp[i], dp[j] + 1);
               } 
            }
            maxLenth = Math.max(maxLength, dp[i]);
        }

        return maxLength;
    }

    /**
     * APPROACH 4: MOST OPTIMAL (BINARY SEARCH)
     * 
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     * 
     * Logic: Use binary search to find the position where current element should be inserted
     * in a sorted array that represents the smallest possible tail values for LIS of each length.
     * 
     * Dry Run for [1, 2, 1, 5]:
     * - tails = [] (initially empty)
     * - i=0, nums[0]=1: tails = [1]
     * - i=1, nums[1]=2: tails = [1, 2] (2 > 1, append)
     * - i=2, nums[2]=1: tails = [1, 2] (1 <= 1, replace 1)
     * - i=3, nums[3]=5: tails = [1, 2, 5] (5 > 2, append)
     * - Result: length of tails = 3
     */
    public static int longestIncreasingSubsequenceMostOptimal(int[] nums){
        if(nums == null || nums.length == 0) return 0;

        int n = nums.length;
        int[] tails = new int[n];
        int length = 0;

        for(int num : nums){
             // Binary search to find insertion point
             int index = binarySearch(tails, 0, length - 1, num);

             if(index == length){
                // Extend the sequence
                tails[length++] = num;
             }else{
                // Replace existing element
                tails[index] = num;
             }
        }

        return length;
    }

    private static int binarySearch(int[] arr, int left, int right, int target){
        while(left <= right){
            int mid = left + (right - left ) / 2;
            if(arr[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return left;
    }


}


/**
 * # Longest Increasing Subsequence (LIS) Problem

## 🎯 Problem Description

Find the longest increasing subsequence of a given array of integers, A.

**Input:** An integer array A
**Output:** Length of the longest increasing subsequence

**Constraints:**
- 1 <= length(A) <= 2500
- 0 <= A[i] <= 2500

## 🛠️ Solution Approaches

### 1. Brute Force (Recursive)
- **Time Complexity:** O(2^n)
- **Space Complexity:** O(n)
- **Approach:** Recursive solution with two choices at each step (include/exclude)
- **Use Case:** Educational purposes, small arrays

### 2. Improved (Dynamic Programming - Memoization)
- **Time Complexity:** O(n²)
- **Space Complexity:** O(n²)
- **Approach:** Top-down DP with memoization to avoid redundant calculations
- **Use Case:** Medium-sized arrays, when recursion is preferred

### 3. Optimal (Dynamic Programming - Tabulation)
- **Time Complexity:** O(n²)
- **Space Complexity:** O(n)
- **Approach:** Bottom-up DP using 1D array
- **Use Case:** Most practical solution for interview scenarios

### 4. Most Optimal (Binary Search)
- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)
- **Approach:** Maintain sorted array of smallest tail values for each LIS length
- **Use Case:** Large arrays, production environments

## 🧪 Testing

Run the test suite to verify all approaches:

```bash
javac *.java
java LongestIncreasingSubsequenceTest
```

## 📊 Performance Comparison

| Approach | Time Complexity | Space Complexity | Best For |
|----------|----------------|------------------|----------|
| Brute Force | O(2^n) | O(n) | Learning |
| Improved | O(n²) | O(n²) | Medium arrays |
| Optimal | O(n²) | O(n) | Interviews |
| Most Optimal | O(n log n) | O(n) | Production |

## 🎯 Key Insights

1. **Dynamic Programming Pattern:** Classic DP problem with overlapping subproblems
2. **Binary Search Optimization:** Clever use of binary search to maintain sorted array
3. **State Definition:** Key insight is defining state as "LIS ending at index i"
4. **Greedy Approach:** Binary search solution uses greedy strategy for optimal tails

## �� Interview Tips

1. **Start Simple:** Always begin with brute force to understand the problem
2. **Identify Patterns:** Look for overlapping subproblems (DP candidate)
3. **Optimize Incrementally:** Move from recursion → memoization → tabulation → binary search
4. **Explain Trade-offs:** Be ready to discuss time vs space complexity trade-offs
5. **Dry Run:** Always walk through examples to verify your logic

## 📝 Example Walkthrough

**Input:** [1, 2, 1, 5]

**Binary Search Approach:**
1. Process 1: tails = [1]
2. Process 2: tails = [1, 2]
3. Process 1: tails = [1, 2] (replace 1)
4. Process 5: tails = [1, 2, 5]
5. Result: 3

**Output:** 3

Summary
I've created a comprehensive solution to the Longest Increasing Subsequence problem with four different approaches:
Brute Force (O(2^n)): Recursive solution for educational purposes
Improved (O(n²)): DP with memoization
Optimal (O(n²)): DP with tabulation - most practical for interviews
Most Optimal (O(n log n)): Binary search approach - best for production
Each approach includes:
✅ Detailed time/space complexity analysis
💬 Comprehensive inline comments
🔁 Step-by-step dry run examples
🧪 Complete test suite
🎯 Mock interview conversation
The solution demonstrates progressive optimization from naive to sophisticated approaches, making it perfect for technical interviews. The binary search solution is particularly impressive as it shows deep algorithmic understanding.
 */
