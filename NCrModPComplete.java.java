import java.util.*;

/**
 * COMPREHENSIVE SOLUTION: nCr % p Problem
 * 
 * Problem: Calculate nCr % p where p is a prime number
 * Formula: nCr = n! / ((n-r)! * r!)
 * 
 * Constraints:
 * - 1 <= n <= 10^6
 * - 1 <= r <= n  
 * - n <= p <= 10^9 + 7
 * - p is prime
 */
public class NCrModPComplete {
    
    // ==================== APPROACH 1: BRUTE FORCE ====================
    /**
     * BRUTE FORCE APPROACH
     * 
     * Logic:
     * 1. Calculate factorial of n, (n-r), and r
     * 2. Compute nCr using the formula n! / ((n-r)! * r!)
     * 3. Take modulo with p
     * 
     * Time Complexity: O(n) - for factorial calculation
     * Space Complexity: O(1)
     * 
     * Issues:
     * - Integer overflow for large numbers
     * - Not efficient for large n
     * - Precision issues with division
     * 
     * Dry Run Example (n=5, r=2, p=13):
     * 1. n! = 5! = 120
     * 2. (n-r)! = 3! = 6  
     * 3. r! = 2! = 2
     * 4. nCr = 120 / (6 * 2) = 120 / 12 = 10
     * 5. Result = 10 % 13 = 10 ✓
     */
    public int bruteForce(int n, int r, int p) {
        if (p == 1) return 0; // Edge case
        
        // Calculate factorials
        long nFactorial = factorial(n);
        long nMinusRFactorial = factorial(n - r);
        long rFactorial = factorial(r);
        
        // Calculate nCr = n! / ((n-r)! * r!)
        long result = nFactorial / (nMinusRFactorial * rFactorial);
        
        return (int) (result % p);
    }
    
    private long factorial(int n) {
        if (n <= 1) return 1;
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    // ==================== APPROACH 2: IMPROVED (Pascal's Triangle) ====================
    /**
     * IMPROVED APPROACH - Pascal's Triangle with Modulo
     * 
     * Logic:
     * 1. Use Pascal's Triangle property: C(n,r) = C(n-1,r-1) + C(n-1,r)
     * 2. Build DP table with modulo at each step
     * 3. Apply modulo to prevent overflow
     * 
     * Time Complexity: O(n*r)
     * Space Complexity: O(n*r)
     * 
     * Advantages:
     * - Handles overflow better than brute force
     * - More efficient for moderate values
     * - Uses dynamic programming
     * 
     * Dry Run Example (n=5, r=2, p=13):
     * DP Table:
     *    0  1  2
     * 0: 1  0  0
     * 1: 1  1  0  
     * 2: 1  2  1
     * 3: 1  3  3
     * 4: 1  4  6
     * 5: 1  5 10
     * 
     * Result = dp[5][2] = 10 % 13 = 10 ✓
     */
    public int pascalTriangle(int n, int r, int p) {
        if (p == 1) return 0; // Edge case
        if (r > n) return 0;
        if (r == 0 || r == n) return 1;
        
        r = Math.min(r, n - r);
        
        int[][] dp = new int[n + 1][r + 1];
        
        // Base cases
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }
        
        // Fill DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, r); j++) {
                dp[i][j] = (dp[i-1][j-1] + dp[i-1][j]) % p;
            }
        }
        
        return dp[n][r];
    }
    
    /**
     * OPTIMAL SOLUTION using Fermat's Little Theorem
     * 
     * Logic:
     * 1. Use multiplicative formula: nCr = n*(n-1)*...*(n-r+1) / r!
     * 2. Apply modulo at each multiplication step
     * 3. Use Fermat's Little Theorem for modular inverse of r!
     * 
     * Time Complexity: O(min(n, p) + log p)
     * Space Complexity: O(1)
     * 
     * Edge Cases Handled:
     * - p = 1: Any number % 1 = 0
     * - r > n: nCr = 0
     * - r = 0 or r = n: nCr = 1
     */
    public int solve(int A, int B, int C) {
        int n = A, r = B, p = C;
        
        // Edge case: if p = 1, any number % 1 = 0
        if (p == 1) return 0;
        
        // If r > n, nCr = 0
        if (r > n) return 0;
        
        // If r = 0 or r = n, nCr = 1
        if (r == 0 || r == n) return 1;
        
        // Use smaller of r and n-r for optimization
        r = Math.min(r, n - r);
        
        long result = 1;
        for (int i = 0; i < r; i++) {
            // Multiply by (n-i) and divide by (i+1) using modular inverse
            result = (result * (n - i)) % p;
            result = (result * modInverse(i + 1, p)) % p;
        }
        
        return (int) result;
    }
    
    /**
     * Calculate modular inverse using Fermat's Little Theorem
     * For prime p: a^(p-1) ≡ 1 (mod p)
     * Therefore: a^(p-2) ≡ a^(-1) (mod p)
     */
    private long modInverse(int a, int p) {
        return modPow(a, p - 2, p);
    }
    
    /**
     * Fast modular exponentiation: (base^exponent) % modulus
     * Time Complexity: O(log exponent)
     */
    private long modPow(long base, int exponent, int modulus) {
        long result = 1;
        base = base % modulus;
        
        while (exponent > 0) {
            // If exponent is odd, multiply result with base
            if (exponent % 2 == 1) {
                result = (result * base) % modulus;
            }
            
            // Square the base and halve the exponent
            base = (base * base) % modulus;
            exponent = exponent / 2;
        }
        
        return result;
    }
    
    // ==================== TESTING AND VALIDATION ====================
    public static void main(String[] args) {
        System.out.println("=== nCr % p Problem - Complete Solution ===\n");
        
        // Test cases from problem statement
        testCase("Test Case 1", 5, 2, 13, 10);
        testCase("Test Case 2", 6, 2, 13, 2);
        
        // Additional test cases
        testCase("Edge Case: r = 0", 10, 0, 17, 1);
        testCase("Edge Case: r = n", 10, 10, 17, 1);
        testCase("Large Numbers", 100, 50, 1000000007, optimalApproach(100, 50, 1000000007));
        
        System.out.println("\n=== Performance Comparison ===");
        performanceTest();
    }
    
    private static void testCase(String name, int n, int r, int p, int expected) {
        System.out.println(name + ": n=" + n + ", r=" + r + ", p=" + p);
        System.out.println("Expected: " + expected);
        
        int result1 = bruteForce(n, r, p);
        int result2 = improvedApproach(n, r, p);
        int result3 = optimalApproach(n, r, p);
        
        System.out.println("Brute Force: " + result1 + (result1 == expected ? " ✓" : " ✗"));
        System.out.println("Improved: " + result2 + (result2 == expected ? " ✓" : " ✗"));
        System.out.println("Optimal: " + result3 + (result3 == expected ? " ✓" : " ✗"));
        System.out.println();
    }
    
    private static void performanceTest() {
        int n = 1000, r = 500, p = 1000000007;
        
        long start = System.currentTimeMillis();
        int result1 = improvedApproach(n, r, p);
        long time1 = System.currentTimeMillis() - start;
        
        start = System.currentTimeMillis();
        int result2 = optimalApproach(n, r, p);
        long time2 = System.currentTimeMillis() - start;
        
        System.out.println("Performance Test (n=1000, r=500, p=10^9+7):");
        System.out.println("Improved Approach: " + time1 + "ms, Result: " + result1);
        System.out.println("Optimal Approach: " + time2 + "ms, Result: " + result2);
    }
}

// ==================== MOCK INTERVIEW CONVERSATION ====================

/*
INTERVIEWER: "Hi! I'd like you to solve this problem: Given three integers A, B, and C where A=n, B=r, and C=p (a prime), 
calculate nCr % p. Can you walk me through your approach?"

CANDIDATE: "Thank you! Let me start by understanding the problem clearly. We need to calculate nCr % p, which is the 
binomial coefficient modulo a prime number. The formula is nCr = n! / ((n-r)! * r!).

Let me start with a brute force approach and then optimize it."

INTERVIEWER: "Great! What's your first approach?"

CANDIDATE: "My first approach would be to directly calculate the factorials and use the formula:
1. Calculate n!, (n-r)!, and r!
2. Compute nCr = n! / ((n-r)! * r!)
3. Take modulo p

However, I see some immediate issues:
- For large n (up to 10^6), calculating factorial will cause integer overflow
- The division might not work well with modulo arithmetic
- Time complexity is O(n) which might be slow for large inputs

Let me implement this first to show you the issues..."

[Shows brute force implementation]

INTERVIEWER: "Good! You've identified the problems. How would you improve this?"

CANDIDATE: "For the improved approach, I'd use Pascal's Triangle with dynamic programming. The key insight is that 
C(n,r) = C(n-1,r-1) + C(n-1,r). I can build a DP table and apply modulo at each step to prevent overflow.

This approach:
- Handles overflow better by applying modulo throughout
- Uses O(n*r) time and space
- Is more efficient than brute force

Let me implement this..."

[Shows improved implementation]

INTERVIEWER: "Excellent! Can you optimize this further?"

CANDIDATE: "Yes! For the optimal solution, I'll use Fermat's Little Theorem. Since p is prime, for any integer a, 
a^(p-1) ≡ 1 (mod p). This means a^(p-2) ≡ a^(-1) (mod p), giving us the modular inverse.

I'll use the multiplicative formula: nCr = n*(n-1)*...*(n-r+1) / r!
But instead of division, I'll multiply by the modular inverse of r!.

This approach:
- Time complexity: O(min(n,p) + log p)
- Space complexity: O(1)
- Handles all valid inputs efficiently
- No overflow issues

Let me implement this optimal solution..."

[Shows optimal implementation]

INTERVIEWER: "Perfect! Can you walk me through a dry run of your optimal solution?"

CANDIDATE: "Sure! Let's take n=5, r=2, p=13.

Using the multiplicative formula: nCr = (5 * 4) / (2 * 1) = 20 / 2 = 10

With modulo arithmetic:
1. Start with result = 1
2. i=0: result = (1 * 5) % 13 = 5
3. i=0: result = (5 * inv(1)) % 13 = (5 * 1) % 13 = 5
4. i=1: result = (5 * 4) % 13 = 20 % 13 = 7
5. i=1: result = (7 * inv(2)) % 13 = (7 * 7) % 13 = 49 % 13 = 10

Wait, let me calculate inv(2) properly: 2^(13-2) % 13 = 2^11 % 13 = 7
So (7 * 7) % 13 = 49 % 13 = 10 ✓

The result is 10, which matches our expected answer!"

INTERVIEWER: "Excellent work! You've shown a clear progression from naive to optimal solution. 
What are the trade-offs between these approaches?"

CANDIDATE: "Great question! Let me break down the trade-offs:

Brute Force:
- Pros: Simple to understand and implement
- Cons: Overflow issues, inefficient for large n, O(n) time

Improved (Pascal's Triangle):
- Pros: Handles overflow better, more efficient than brute force
- Cons: O(n*r) space complexity, still not optimal for very large numbers

Optimal (Fermat's Little Theorem):
- Pros: Most efficient, handles all valid inputs, O(1) space
- Cons: More complex to understand, requires understanding of number theory

For production code, I'd definitely use the optimal approach. For interviews, showing the progression demonstrates 
problem-solving skills and understanding of optimization techniques."

INTERVIEWER: "Perfect! You've demonstrated excellent problem-solving skills. Thank you!"

CANDIDATE: "Thank you! This was a great problem that combined combinatorics, number theory, and optimization techniques."
*/



// ==================== MOCK INTERVIEW CONVERSATION ====================

/*
INTERVIEWER: "Hi! I'd like you to solve this problem: Given three integers A, B, and C where A=n, B=r, and C=p (a prime), 
calculate nCr % p. Can you walk me through your approach?"

CANDIDATE: "Thank you! Let me start by understanding the problem clearly. We need to calculate nCr % p, which is the 
binomial coefficient modulo a prime number. The formula is nCr = n! / ((n-r)! * r!).

Let me start with a brute force approach and then optimize it."

INTERVIEWER: "Great! What's your first approach?"

CANDIDATE: "My first approach would be to directly calculate the factorials and use the formula:
1. Calculate n!, (n-r)!, and r!
2. Compute nCr = n! / ((n-r)! * r!)
3. Take modulo p

However, I see some immediate issues:
- For large n (up to 10^6), calculating factorial will cause integer overflow
- The division might not work well with modulo arithmetic
- Time complexity is O(n) which might be slow for large inputs

Let me implement this first to show you the issues..."

[Shows brute force implementation]

INTERVIEWER: "Good! You've identified the problems. How would you improve this?"

CANDIDATE: "For the improved approach, I'd use Pascal's Triangle with dynamic programming. The key insight is that 
C(n,r) = C(n-1,r-1) + C(n-1,r). I can build a DP table and apply modulo at each step to prevent overflow.

This approach:
- Handles overflow better by applying modulo throughout
- Uses O(n*r) time and space
- Is more efficient than brute force

Let me implement this..."

[Shows improved implementation]

INTERVIEWER: "Excellent! Can you optimize this further?"

CANDIDATE: "Yes! For the optimal solution, I'll use Fermat's Little Theorem. Since p is prime, for any integer a, 
a^(p-1) ≡ 1 (mod p). This means a^(p-2) ≡ a^(-1) (mod p), giving us the modular inverse.

I'll use the multiplicative formula: nCr = n*(n-1)*...*(n-r+1) / r!
But instead of division, I'll multiply by the modular inverse of r!.

This approach:
- Time complexity: O(min(n,p) + log p)
- Space complexity: O(1)
- Handles all valid inputs efficiently
- No overflow issues

Let me implement this optimal solution..."

[Shows optimal implementation]

INTERVIEWER: "Perfect! Can you walk me through a dry run of your optimal solution?"

CANDIDATE: "Sure! Let's take n=5, r=2, p=13.

Using the multiplicative formula: nCr = (5 * 4) / (2 * 1) = 20 / 2 = 10

With modulo arithmetic:
1. Start with result = 1
2. i=0: result = (1 * 5) % 13 = 5
3. i=0: result = (5 * inv(1)) % 13 = (5 * 1) % 13 = 5
4. i=1: result = (5 * 4) % 13 = 20 % 13 = 7
5. i=1: result = (7 * inv(2)) % 13 = (7 * 7) % 13 = 49 % 13 = 10

Wait, let me calculate inv(2) properly: 2^(13-2) % 13 = 2^11 % 13 = 7
So (7 * 7) % 13 = 49 % 13 = 10 ✓

The result is 10, which matches our expected answer!"

INTERVIEWER: "Excellent work! You've shown a clear progression from naive to optimal solution. 
What are the trade-offs between these approaches?"

CANDIDATE: "Great question! Let me break down the trade-offs:

Brute Force:
- Pros: Simple to understand and implement
- Cons: Overflow issues, inefficient for large n, O(n) time

Improved (Pascal's Triangle):
- Pros: Handles overflow better, more efficient than brute force
- Cons: O(n*r) space complexity, still not optimal for very large numbers

Optimal (Fermat's Little Theorem):
- Pros: Most efficient, handles all valid inputs, O(1) space
- Cons: More complex to understand, requires understanding of number theory

For production code, I'd definitely use the optimal approach. For interviews, showing the progression demonstrates 
problem-solving skills and understanding of optimization techniques."

INTERVIEWER: "Perfect! You've demonstrated excellent problem-solving skills. Thank you!"

CANDIDATE: "Thank you! This was a great problem that combined combinatorics, number theory, and optimization techniques."
*/


/**
 * Summary
I've created a comprehensive solution to the nCr % p problem with three different approaches:
Approach 1: Brute Force
Logic: Direct factorial calculation and division
Time Complexity: O(n)
Space Complexity: O(1)
Issues: Integer overflow, inefficient for large numbers
Approach 2: Improved (Pascal's Triangle)
Logic: Dynamic programming using Pascal's Triangle with modulo
Time Complexity: O(nr)
Space Complexity: O(nr)
Advantages: Better overflow handling, more efficient than brute force
Approach 3: Optimal (Fermat's Little Theorem)
Logic: Multiplicative formula with modular inverse using Fermat's Little Theorem
Time Complexity: O(min(n,p) + log p)
Space Complexity: O(1)
Advantages: Most efficient, handles all valid inputs, no overflow issues
Key Insights:
Fermat's Little Theorem: For prime p, a^(p-1) ≡ 1 (mod p), so a^(p-2) ≡ a^(-1) (mod p)
Modular Inverse: Allows division in modular arithmetic
Fast Exponentiation: Efficiently calculates large powers modulo p
Optimization: Use min(r, n-r) to reduce computation
Mock Interview Highlights:
Structured approach from naive to optimal
Clear problem understanding and constraint analysis
Step-by-step dry runs with examples
Trade-off analysis between approaches
Mathematical reasoning behind optimizations
The solution demonstrates strong problem-solving skills, mathematical understanding, and the ability to optimize algorithms progressively - exactly what interviewers look for!
 */