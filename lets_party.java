//  https://www.scaler.com/academy/mentee-dashboard/class/408333/homework/problems/1065

public class lets_party {
    // Approach 1: Brute Force (Recursive)
    // Time Complexity: O(2^n) - Exponential due to overlapping subproblems
    // Space Complexity: O(n) - Recursion stack depth
    public int solveBruteForce(int A){
        if(A <= 1) return 1; // Base case: 0 or 1 person can party in 1 way

        // For current person, we have two choices:
        // 1. Party alone: solve(A-1) ways for remaining people
        // 2. Pair with any of the remaining (A-1) people: (A-1) * solve(A-2) ways
        return (solveBruteForce(A - 1) + (A - 1) * solveBruteForce(A - 2)) % 10003;
    }

    // Approach 2: Improved (Memoization/DP with Recursion)
    // Time Complexity: O(n) - Each subproblem solved once
    // Space Complexity: O(n) - DP array + recursion stack
    public int solveImproved(int A) {
        int[] dp = new int[A + 1];
        return solveMemoization(A , dp);
    }

    private int solveMemoization(int n, int[] dp){
        if(n <= 1) return 1;

        if(dp[n] != 0) return dp[n]; //Return cached result

        // Same logic as brute force but with memoization
        dp[n] = (solveMemoization(n - 1, dp) + (n - 1) * solveMemoization(n - 2, dp)) % 10003;
        return dp[n];
    }

    // Approach 3: Optimal (Iterative DP)
    // Time Complexity: O(n) - Single pass through array
    // Space Complexity: O(n) - DP array only
    public int solveOptimal(int A){
        if(A <= 1) return 1;

        int[] dp = new int[A + 1];
        dp[0] = 1; // Base case: 0 people
        dp[1] = 1; // Base case: 1 person

        // Build solution bottom-up
        for(int i = 2; i <= A; i++){
            // dp[i] = dp[i-1] + (i-1) * dp(i - 2)
            // dp[i - 1]: current person parties alone
            // (i - 1) * dp[i -2]: current person pairs with any of (i - 1) remaning people
            dp[i] = (dp[i - 1] + (i - 1) * dp[i - 2]) % 10003;
        }

        return dp[A];
    }


}


/**
 * 🎯 Mock Interview Simulation
Interviewer: "I see you've implemented three approaches. Let's start with the brute force solution. Can you walk me through how it works?"
Candidate: "Absolutely! Let me explain the brute force approach step by step.
The key insight is that for each person, we have two choices:
Party alone: This leaves us with (n-1) people to arrange
Pair with someone: We can pair with any of the remaining (n-1) people, leaving (n-2) people to arrange
Let me dry-run with A = 3:
For person A:
Choice 1: Party alone → solve(2) ways for B and C
Choice 2: Pair with B → solve(1) way for C
Choice 3: Pair with C → solve(1) way for B
Total: solve(2) + 2 × solve(1) = 2 + 2 × 1 = 4
The recurrence relation is: f(n) = f(n-1) + (n-1) × f(n-2)
Interviewer: "Good! But what's the problem with this approach?"
Candidate: "The main issue is overlapping subproblems. For example, when calculating f(5), we'll compute f(3) multiple times. This leads to exponential time complexity O(2^n), making it impractical for larger inputs like A = 10^5."
Interviewer: "Exactly! How did you improve it?"
Candidate: "I used memoization - essentially caching the results of subproblems. Now when we encounter a subproblem we've already solved, we just return the cached result instead of recomputing it.
This reduces time complexity to O(n) since each subproblem is solved exactly once. The space complexity remains O(n) for the DP array plus recursion stack."
Interviewer: "Can you optimize it further?"
Candidate: "Yes! I converted it to an iterative bottom-up approach. Instead of recursion, I build the solution from the base cases upward.
The key advantages:
No recursion stack: Reduces space complexity slightly
Better cache locality: Iterating through an array is more cache-friendly
Easier to understand: Linear flow from base cases to final answer
Time: O(n), Space: O(n)"
Interviewer: "Can you optimize the space complexity further?"
Candidate: "Great question! Since we only need the previous two values to compute the current one, we can use just two variables instead of an entire array.
Apply to lets_party.j...
This reduces space complexity to O(1) while maintaining O(n) time complexity!"
Interviewer: "Excellent! One final question - why do we use modulo 10003?"
Candidate: "The modulo operation prevents integer overflow. Since the answer can be very large (exponential growth), we need to keep the numbers manageable. The problem specifically asks for the result modulo 10003, which is a prime number - this is common in competitive programming to avoid overflow issues while maintaining mathematical properties."
Interviewer: "Perfect! You've demonstrated excellent problem-solving skills, from naive to optimal solutions, with clear understanding of time/space complexity trade-offs. Well done!"
📊 Summary of Approaches
Approach	Time Complexity	Space Complexity	Key Insight
Brute Force	O(2^n)	O(n)	Recursive with overlapping subproblems
Improved	O(n)	O(n)	Memoization to avoid recomputation
Optimal	O(n)	O(1)	Iterative with constant space
The optimal solution efficiently handles the constraint A ≤ 10^5 and provides the correct answer modulo 10003 as required.
 */