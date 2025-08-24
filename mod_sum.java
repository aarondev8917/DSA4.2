// https://www.scaler.com/academy/mentee-dashboard/class/408257/homework/problems/4745?navref=cl_tt_nv

public class mod_sum {
     /**
     * Brute Force Approach
     * 
     * Time Complexity: O(n²) - We iterate through all possible i,j pairs
     * Space Complexity: O(1) - Only using a single variable for sum
     * 
     * This approach directly implements the problem statement by calculating
     * A[i] % A[j] for every possible pair (i,j) where i and j can be the same.
     */
    public static int solveBruteForce(int[] A){
        final int MOD = 1000000007;
        long sum = 0; // Using long to avoid overflow during calculation

        // Iterate through all possible i,j pairs
        for(int i = 0; i < A.length; i++){
            for(int j = 0; j < A.length; j++){
                sum = (sum + (A[i] % A[j])) % MOD;
            }
        }

        return (int) sum;
    }

     /**
     * DRY RUN EXAMPLE for A = [1, 2, 3]:
     * 
     * i=0, j=0: A[0] % A[0] = 1 % 1 = 0, sum = 0
     * i=0, j=1: A[0] % A[1] = 1 % 2 = 1, sum = 1
     * i=0, j=2: A[0] % A[2] = 1 % 3 = 1, sum = 2
     * i=1, j=0: A[1] % A[0] = 2 % 1 = 0, sum = 2
     * i=1, j=1: A[1] % A[1] = 2 % 2 = 0, sum = 2
     * i=1, j=2: A[1] % A[2] = 2 % 3 = 2, sum = 4
     * i=2, j=0: A[2] % A[0] = 3 % 1 = 0, sum = 4
     * i=2, j=1: A[2] % A[1] = 3 % 2 = 1, sum = 5
     * i=2, j=2: A[2] % A[2] = 3 % 3 = 0, sum = 5
     * 
     * Final result: 5
     */


     /**
     * Improved Approach using Frequency Count
     * 
     * Time Complexity: O(n * max(A)) - We iterate through each element and all possible remainders
     * Space Complexity: O(max(A)) - We store frequency count for each possible value
     * 
     * This approach optimizes by:
     * 1. Counting frequency of each element
     * 2. For each element A[i], calculating how many times it contributes to the sum
     * 3. Using the fact that A[i] % A[j] = A[i] when A[i] < A[j]
     */
    public static int solveImproved(int[] A){
        final int MOD = 1000000007;
        final int MAX_VAL = 1000; // Given constraint: A[i] <= 10^3

        // Count frequency of each element
        int[] frequency = new int[MAX_VAL + 1];
        for(int num : A){
            frequency[num]++;
        }

        long sum = 0;

        // For each element in the array
        for(int i = 0; i < A.length; i++){
            int current = A[i];

            // Calculate contribution of current element to the sum
            for(int j = 0; j < A.length; j++){
                int divisor = A[j];

                if(current < divisor){
                    // When A[i] < A[j], A[i] % A[j] = A[i]
                    sum = (sum  + current) % MOD;
                }else if(current === divisor){
                    // When A[i] == A[j], A[i] % A[j] = 0
                    sum = (sum + 0) % MOD;
                }else{
                    // When A[i] > A[j], A[i] % A[j] = remainder
                    sum = (sum + (current % divisor)) % MOD;
                }
            }
        }

        return (int) sum;

        /**
     * DRY RUN EXAMPLE for A = [1, 2, 3]:
     * 
     * Frequency: [0, 1, 1, 1, 0, ...] (1 appears once, 2 appears once, 3 appears once)
     * 
     * For A[0] = 1:
     *   j=0: 1 % 1 = 0, sum = 0
     *   j=1: 1 % 2 = 1, sum = 1  
     *   j=2: 1 % 3 = 1, sum = 2
     * 
     * For A[1] = 2:
     *   j=0: 2 % 1 = 0, sum = 2
     *   j=1: 2 % 2 = 0, sum = 2
     *   j=2: 2 % 3 = 2, sum = 4
     * 
     * For A[2] = 3:
     *   j=0: 3 % 1 = 0, sum = 4
     *   j=1: 3 % 2 = 1, sum = 5
     *   j=2: 3 % 3 = 0, sum = 5
     * 
     * Final result: 5
     */


    }



    /**
     * Optimal Approach using Mathematical Properties
     * 
     * Time Complexity: O(n + max(A)) - Linear time with respect to array size and max value
     * Space Complexity: O(max(A)) - Frequency array
     * 
     * This approach uses mathematical insights:
     * 1. A[i] % A[j] = A[i] when A[i] < A[j]
     * 2. A[i] % A[j] = 0 when A[i] == A[j]  
     * 3. A[i] % A[j] = remainder when A[i] > A[j]
     * 
     * We can calculate the contribution of each element efficiently using
     * frequency counts and prefix sums.
     */

    public static int solveOptimal(int[] A){
        final int MOD = 1000000007;
        final int MAX_VAL = 1000;
        
        // Count frequency of each element
        int[] frequency = new int[MAX_VAL + 1];
        for(int num : A){
            frequency[num]++;
        }

        // Calculate prefix sum of frequencies for efficient range queries
        int[] prefixSum = new int[MAX_VAL + 1];
        prefixSum[0] = frequency[0];
        for(int i = 1; i <= MAX_VAL; i++){
            prefixSum[i] = prefixSum[i - 1] + frequenct[i];
        }

        long totalSum = 0;

        // For each unique value in the array
        for(int value = 1; value <= MAX_VAL; value++){
            if(frequency[value] == 0) continue;

            // Contribution when this value is the dividend (A[i])
            long contribution = 0;

            // Case 1: A[i] < A[j] -> A[i] % A[j] = A[i]
            // Count how many elements are greater than 'value'
            int greaterCount = prefixSum[MAX_VAL] - prefixSum[value];
            contribution += (long) value * greaterCount;

             // Case 2: A[i] == A[j] -> A[i] % A[j] = 0
            // This contributes 0, so we skip it
            
            // Case 3: A[i] > A[j] -> A[i] % A[j] = remainder
            // For each divisor less than 'value', calculate remainder
            for(int divisor = 1; divisor < value; divisor++){
                if(frequenct[divisor] > 0){
                    contribution += (long) (value % divisor) * frequency[divisor];
                }
            }

            // Multiply by frequency of current value and add to total
            totalSum = (totalSum + contribution * frequency[value]) % MOD;
        }

        return (int) totalSum;

        /**
     * DRY RUN EXAMPLE for A = [1, 2, 3]:
     * 
     * Frequency: [0, 1, 1, 1, 0, ...]
     * PrefixSum: [0, 1, 2, 3, 3, ...]
     * 
     * For value = 1:
     *   Greater count = 3 - 1 = 2 (elements 2, 3)
     *   Contribution = 1 * 2 = 2
     *   No divisors < 1, so remainder contribution = 0
     *   Total for value 1 = 2 * 1 = 2
     * 
     * For value = 2:
     *   Greater count = 3 - 2 = 1 (element 3)
     *   Contribution = 2 * 1 = 2
     *   Divisors < 2: only 1
     *   Remainder contribution = (2 % 1) * 1 = 0 * 1 = 0
     *   Total for value 2 = 2 * 1 = 2
     * 
     * For value = 3:
     *   Greater count = 3 - 3 = 0
     *   Contribution = 3 * 0 = 0
     *   Divisors < 3: 1, 2
     *   Remainder contribution = (3 % 1) * 1 + (3 % 2) * 1 = 0 + 1 = 1
     *   Total for value 3 = 1 * 1 = 1
     * 
     * Final result: 2 + 2 + 1 = 5
     */


}


/**
 * Mock Interview Conversation
Interviewer: "I'd like you to solve this problem where we need to calculate the sum of A[i] % A[j] for all possible i,j pairs. Can you start by understanding the problem?"
Candidate: "Let me break this down. I need to:
Take an array A of integers
For every possible pair (i,j) where i and j can be the same
Calculate A[i] % A[j] (modulo operation)
Sum all these results
Return the final sum modulo (10^9 + 7)
For example, with A = [1, 2, 3], I need to calculate:
(1%1) + (1%2) + (1%3) + (2%1) + (2%2) + (2%3) + (3%1) + (3%2) + (3%3)
= 0 + 1 + 1 + 0 + 0 + 2 + 0 + 1 + 0 = 5
Is my understanding correct?"
Interviewer: "Perfect! That's exactly right. How would you approach this?"
Candidate: "I'll start with a brute force approach to make sure I understand the problem correctly, then optimize it.
Brute Force Approach:
Use nested loops to iterate through all possible (i,j) pairs
Calculate A[i] % A[j] for each pair
Sum all results and take modulo at the end
Time Complexity: O(n²)
Space Complexity: O(1)
This gives us a baseline solution that's easy to understand and verify."
Interviewer: "Good start. Can you implement this and then think about optimizations?"
Candidate: "Here's my brute force implementation:
Now for optimization, I notice some patterns:
When A[i] < A[j], then A[i] % A[j] = A[i]
When A[i] == A[j], then A[i] % A[j] = 0
When A[i] > A[j], then A[i] % A[j] = remainder
This leads to my improved approach using frequency counting."
Interviewer: "Excellent observation! How does your improved approach work?"
Candidate: "My improved approach uses these mathematical properties:
Count frequencies of each element to avoid redundant calculations
Leverage the modulo properties I mentioned:
If A[i] < A[j]: result is A[i]
If A[i] == A[j]: result is 0
If A[i] > A[j]: calculate actual remainder
This reduces the number of modulo operations needed, especially when we have duplicate elements.
Time Complexity: O(n * max(A)) - better than O(n²) when max(A) < n
Space Complexity: O(max(A)) for frequency array"
Interviewer: "Can you think of an even more optimal solution?"
Candidate: "Yes! I can optimize further by using prefix sums and mathematical insights:
Optimal Approach:
Frequency counting with prefix sums for efficient range queries
Batch processing by value rather than by position
Mathematical optimization:
For each unique value, calculate its total contribution to the sum
Use prefix sums to quickly find how many elements are greater/less than current value
Only calculate remainders when necessary
Time Complexity: O(n + max(A)) - linear time!
Space Complexity: O(max(A))
The key insight is that instead of processing each (i,j) pair individually, I process each unique value and calculate its total contribution to the final sum."
Interviewer: "Impressive! Can you walk me through a dry run of your optimal solution?"
Candidate: "Absolutely! Let's use A = [1, 2, 3]:
Step 1: Frequency counting
Frequency: [0, 1, 1, 1, 0, ...]
PrefixSum: [0, 1, 2, 3, 3, ...]
Step 2: Process each unique value
For value = 1:
Greater count = prefixSum[3] - prefixSum[1] = 3 - 1 = 2
Contribution when A[i] < A[j] = 1 × 2 = 2
No divisors < 1, so remainder contribution = 0
Total for value 1 = 2 × frequency[1] = 2 × 1 = 2
For value = 2:
Greater count = 3 - 2 = 1
Contribution when A[i] < A[j] = 2 × 1 = 2
Divisors < 2: only 1
Remainder contribution = (2 % 1) × 1 = 0
Total for value 2 = 2 × 1 = 2
For value = 3:
Greater count = 3 - 3 = 0
Contribution when A[i] < A[j] = 3 × 0 = 0
Divisors < 3: 1, 2
Remainder contribution = (3 % 1) × 1 + (3 % 2) × 1 = 0 + 1 = 1
Total for value 3 = 1 × 1 = 1
Final result: 2 + 2 + 1 = 5
This matches our brute force result but is much more efficient!"
Interviewer: "Excellent! Your progression from brute force to optimal solution shows great problem-solving skills. What are the trade-offs between these approaches?"
Candidate: "Great question! Here are the key trade-offs:
Brute Force:
✅ Simple to understand and implement
✅ Easy to debug and verify
❌ O(n²) time complexity - doesn't scale well
❌ No optimization for duplicate elements
Improved:
✅ Better time complexity O(n × max(A))
✅ Handles duplicates efficiently
✅ Still relatively simple to understand
❌ Still not optimal for large max(A) values
Optimal:
✅ Best time complexity O(n + max(A))
✅ Handles all edge cases efficiently
✅ Scales well with both n and max(A)
❌ More complex implementation
❌ Harder to debug and understand
When to use each:
Brute Force: Small arrays (n < 100) or when correctness is more important than performance
Improved: Medium arrays or when max(A) is small compared to n
Optimal: Large arrays or when max(A) is large, production code where performance matters
The optimal solution is particularly good for this problem because the constraint max(A) ≤ 10³ makes the O(n + max(A)) complexity very efficient."
Interviewer: "Perfect! Your solution demonstrates excellent algorithmic thinking, mathematical insight, and clear communication. You've shown a systematic approach to optimization and understand the trade-offs well. Great work!"
Candidate: "Thank you! This was a great problem that really tested my ability to:
Start with a simple, correct solution
Identify mathematical patterns and properties
Optimize step by step with clear reasoning
Consider edge cases and constraints
Communicate my thought process clearly
I really enjoyed working through the different optimization levels!"
 */