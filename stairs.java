
// https://www.scaler.com/academy/mentee-dashboard/class/408333/assignment/problems/30

public class stairs {
    // Approach 1: Brute Force (Recursive)
    // Time Complexity: O(2^n) - exponential due to overlapping subproblems
    // Space Complexity: O(n) - recursion stack depth
    public int climbStairsBruteForce(int A) {
        // Base cases: 0 steps = 1 way (already at top), 1 step = 1 way
        if (A <= 1) {
            return 1;
        }
        
        // For n steps, we can either:
        // 1. Take 1 step and solve for (n-1) steps
        // 2. Take 2 steps and solve for (n-2) steps
        return (climbStairsBruteForce(A - 1) + climbStairsBruteForce(A - 2)) % 1000000007;
    }


     // Approach 2: Improved (Memoization/DP with recursion)
    // Time Complexity: O(n) - each subproblem solved once
    // Space Complexity: O(n) - memo array + recursion stack
    public int climbStairsMemoization(int A) {
        // Create memo array to store computed results
        int[] memo = new int[A + 1];
        // Initialize with -1 to indicate not computed yet
        for (int i = 0; i <= A; i++) {
            memo[i] = -1;
        }
        
        return climbStairsHelper(A, memo);
    }
    
    private int climbStairsHelper(int A, int[] memo) {
        // Base cases
        if (A <= 1) {
            return 1;
        }
        
        // If already computed, return cached result
        if (memo[A] != -1) {
            return memo[A];
        }
        
        // Compute and store result
        memo[A] = (climbStairsHelper(A - 1, memo) + climbStairsHelper(A - 2, memo)) % 1000000007;
        return memo[A];
    }


    // Approach 3: Optimal (Bottom-up DP)
    // Time Complexity: O(n) - single pass through array
    // Space Complexity: O(1) - only need last two values
    public int climbStairsOptimal(int A){
        // Base cases
        if(A <= 1){
            return 1;
        }

        // We only need to keep track of the last two values
        // prev2 represents ways to reach (i-2)th step
        // prev1 represents ways to reach (i-1)th step
        int prev2 = 1; // ways to reach 0th step
        int prev1 = 1; // ways to reach 1st step
        int current = 0;

        // Build up from bottom to top
        for(int i = 2; i <= A; i++){
            // Current step = sum of previous two steps
            current = (prev1 + prev2) % 1000000007;

            // Update for next iteration
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;

    }

    // Main method for testing
    public static void main(String[] args) {
        stairs solution = new stairs();
        
        // Test cases
        int[] testCases = {2, 3, 4, 5};
        
        for (int testCase : testCases) {
            System.out.println("For " + testCase + " steps:");
            System.out.println("Brute Force: " + solution.climbStairsBruteForce(testCase));
            System.out.println("Memoization: " + solution.climbStairsMemoization(testCase));
            System.out.println("Optimal: " + solution.climbStairsOptimal(testCase));
            System.out.println();
        }
    }

}


/**
 * 
🎯 Mock Interview Simulation
Interviewer: "I'd like you to solve this staircase climbing problem. You have A steps to climb, and you can take either 1 or 2 steps at a time. How many distinct ways can you reach the top?"
Candidate: "I understand the problem. Let me start with a simple example to understand the pattern. For 2 steps, I can take [1,1] or [2], so 2 ways. For 3 steps, I can take [1,1,1], [1,2], or [2,1], so 3 ways. This looks like a Fibonacci sequence!"
Interviewer: "Good observation! Can you implement a solution?"
Candidate: "I'll start with a brute force recursive approach. The key insight is that for n steps, the number of ways equals the sum of ways to climb (n-1) steps plus ways to climb (n-2) steps."
Candidate explains the brute force solution:
Base cases: 0 or 1 step = 1 way
Recursive formula: f(n) = f(n-1) + f(n-2)
Time complexity: O(2^n) due to overlapping subproblems
Space complexity: O(n) for recursion stack
Interviewer: "That's correct, but the time complexity is exponential. Can you optimize it?"
Candidate: "Yes! The issue is that we're recalculating the same subproblems multiple times. I can use memoization to cache results. This reduces time complexity to O(n) while keeping space complexity at O(n)."
Candidate explains the memoization approach:
Use an array to store computed results
Check memo before computing
Each subproblem solved only once
Interviewer: "Excellent! Can you optimize the space complexity further?"
Candidate: "Absolutely! Since we only need the last two values to compute the current one, I can use just two variables instead of an entire array. This gives us O(1) space complexity while maintaining O(n) time complexity."
Candidate explains the optimal solution:
Use prev2 and prev1 variables
Update in each iteration: current = prev1 + prev2
Shift values: prev2 = prev1, prev1 = current
Interviewer: "Perfect! Let's walk through an example. Can you show me how your optimal solution works for A = 4?"
Candidate: "Sure! Let me trace through it step by step:
Dry-run for A = 4:
Initialize: prev2 = 1, prev1 = 1
i = 2: current = 1 + 1 = 2, prev2 = 1, prev1 = 2
i = 3: current = 2 + 1 = 3, prev2 = 2, prev1 = 3
i = 4: current = 3 + 2 = 5, prev2 = 3, prev1 = 5
Return 5
So for 4 steps, there are 5 distinct ways: [1,1,1,1], [1,1,2], [1,2,1], [2,1,1], [2,2]"
Interviewer: "Excellent! One final question - why do we use modulo 1000000007?"
Candidate: "Great question! The modulo operation prevents integer overflow. As n gets large, the Fibonacci numbers grow exponentially and can exceed the range of int/long. Using modulo 1000000007 (which is a large prime number) keeps the results within manageable bounds while maintaining the mathematical properties we need."
Interviewer: "Perfect! You've demonstrated excellent problem-solving skills, from understanding the pattern to implementing multiple optimizations. Your progression from brute force to optimal solution shows strong algorithmic thinking. Well done!"
📊 Summary of Approaches
Approach	Time Complexity	Space Complexity	Key Insight
Brute Force	O(2^n)	O(n)	Recursive with overlapping subproblems
Memoization	O(n)	O(n)	Cache results to avoid recalculation
Optimal	O(n)	O(1)	Only need last two values
The optimal solution elegantly transforms a classic dynamic programming problem into an efficient iterative solution, demonstrating the power of recognizing patterns and optimizing space usage!

 */