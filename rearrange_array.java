// https://www.scaler.com/academy/mentee-dashboard/class/408257/homework/problems/268

public class rearrange_Array {
        /**
     * Approach 1: Brute Force Solution
     * Time Complexity: O(n)
     * Space Complexity: O(n) - Uses extra array
     * 
     * This approach uses an auxiliary array to store the result,
     * which violates the O(1) extra space constraint but is easy to understand.
     */
    public static int[] rearrangeArrayBruteForce(int[] A){
        int n = A.length;
        int[] result = new int[n];

        // Copy A[A[i]] to result[i] for each index
        for(int i = 0; i < n; i++){
            result[i] = A[A[i]];
        }

        return result;
    }

    /**
     * Approach 2: Improved Solution using Mathematical Encoding
     * Time Complexity: O(n)
     * Space Complexity: O(1) - Uses mathematical encoding to store two values
     * 
     * This approach encodes both old and new values in the same position
     * using the formula: new_value = old_value + (new_value * n)
     */
    public static int[] rearrageArrayImproved(int[] A){
        int n = A.length;

        // Step 1: Encode both old and new values
        // Formula: A[i] = A[i] + (A[A[i]] * n)
        for(int i = 0; i < n; i++){
            A[i] = A[i] + (A[A[i]] % n) * n;
        }

        // Step 2: Extract new values by dividing by n
        for(int i = 0; i < n; i++){
            A[i] = A[i] / n;
        }

        return A;



            /**
     * Approach 3: Optimal Solution using Bit Manipulation
     * Time Complexity: O(n)
     * Space Complexity: O(1) - Uses bit manipulation to store two values
     * 
     * This approach uses bit manipulation to store both old and new values
     * in the same integer, assuming values are within reasonable bounds.
     */
    public static int[] rearrangeArrayOptimal(int[] A){
        int n = A.length;

        // Step 1: Encode using bit manipulation
        // Store new value in higher bits, old value in lower bits
        for(int i = 0; i < n; i++){
            A[i] = A[i] | (A[A[i]] << 16);// Assuming 16 bits are sufficient
        }

        // Step 2: Extract new values from higher bits
        for(int i = 0; i < n; i++){
            A[i] = A[i] >> 16;
        }

        return A;
    }


    /**
     * Arraylist solution
     */
    int n = a.size();
    
    // Step 1: Scale all values by n
    for(int i = 0; i < n; i++){
        a.set(i, n * a.get(i));
    }
    
    // Step 2: Encode A[A[i]] into the same position
    for(int i = 0; i < n; i++){
        int originalIndex = a.get(i) / n;  // Get original A[i]
        int targetValue = a.get(originalIndex) / n;  // Get A[A[i]]
        a.set(i, a.get(i) + targetValue);
    }
    
    // Step 3: Extract final values
    for(int i = 0; i < n; i++){
        a.set(i, a.get(i) % n);
    }
}

    }




    /**
     * Main method to test all three approaches
     */
    public static void main(String[] args) {
        // Test cases
        int[] test1 = {1, 0};
        int[] test2 = {0, 2, 1, 3};
        int[] test3 = {3, 1, 0, 2};
        
        System.out.println("=== Testing Brute Force Approach ===");
        testApproach("Brute Force", test1.clone(), test2.clone(), test3.clone());
        
        System.out.println("\n=== Testing Improved Approach ===");
        testApproach("Improved", test1.clone(), test2.clone(), test3.clone());
        
        System.out.println("\n=== Testing Optimal Approach ===");
        testApproach("Optimal", test1.clone(), test2.clone(), test3.clone());
    }
    
    private static void testApproach(String approachName, int[]... testCases) {
        for (int i = 0; i < testCases.length; i++) {
            int[] original = testCases[i].clone();
            int[] result;
            
            switch (approachName) {
                case "Brute Force":
                    result = rearrangeArrayBruteForce(testCases[i]);
                    break;
                case "Improved":
                    result = rearrangeArrayImproved(testCases[i]);
                    break;
                case "Optimal":
                    result = rearrangeArrayOptimal(testCases[i]);
                    break;
                default:
                    return;
            }
            
            System.out.printf("Test %d: Input: %s, Output: %s%n", 
                i + 1, arrayToString(original), arrayToString(result));
        }
    }
    
    private static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}


/**
 * 🎯 Mock Interview Conversation
Interviewer: "I see you've implemented three approaches. Let's start with the brute force solution. Can you walk me through how it works?"
Candidate: "Absolutely! The brute force approach is straightforward. I create a new array result of the same size as the input array A. Then, for each index i, I set result[i] = A[A[i]].
Let me walk through Example 1: [1, 0]
For i=0: result[0] = A[A[0]] = A[1] = 0
For i=1: result[1] = A[A[1]] = A[0] = 1
Final result: [0, 1]
The time complexity is O(n) since we iterate through the array once, and space complexity is O(n) because we use an auxiliary array."
Interviewer: "Good! But the problem asks for O(1) extra space. How would you modify this?"
Candidate: "Ah, you're right! The brute force violates the space constraint. For the improved approach, I use mathematical encoding. The key insight is that we can store both the old value and new value in the same position using the formula: new_value = old_value + (new_value * n).
Let me demonstrate with Example 2: [0, 2, 1, 3]
Step 1: Encode values
A[0] = 0 + (A[0] % 4) * 4 = 0 + (0 * 4) = 0
A[1] = 2 + (A[2] % 4) * 4 = 2 + (1 * 4) = 6
A[2] = 1 + (A[1] % 4) * 4 = 1 + (2 * 4) = 9
A[3] = 3 + (A[3] % 4) * 4 = 3 + (3 * 4) = 15
Step 2: Extract new values by dividing by n
A[0] = 0 / 4 = 0
A[1] = 6 / 4 = 1
A[2] = 9 / 4 = 2
A[3] = 15 / 4 = 3
This gives us [0, 1, 2, 3] with O(1) extra space!"
Interviewer: "Excellent! What about the optimal approach using bit manipulation?"
Candidate: "The optimal approach uses bit manipulation to store two values in the same integer. I use the lower 16 bits for the old value and higher 16 bits for the new value.
For Example 2: [0, 2, 1, 3]
Step 1: Encode using bitwise OR
A[0] = 0 | (A[0] << 16) = 0 | (0 << 16) = 0
A[1] = 2 | (A[2] << 16) = 2 | (1 << 16) = 65538
A[2] = 1 | (A[1] << 16) = 1 | (2 << 16) = 131073
A[3] = 3 | (A[3] << 16) = 3 | (3 << 16) = 196611
Step 2: Extract new values by right shifting by 16
A[0] = 0 >> 16 = 0
A[1] = 65538 >> 16 = 1
A[2] = 131073 >> 16 = 2
A[3] = 196611 >> 16 = 3
This approach is optimal because it uses minimal extra space and has the same time complexity."
Interviewer: "Great! What are the trade-offs between these approaches?"
Candidate: "Let me break down the trade-offs:
Brute Force (O(n) space):
✅ Simple to understand and implement
✅ No risk of overflow
❌ Violates space constraint
❌ Not suitable for large arrays
Improved (O(1) space with math):
✅ Meets space constraint
✅ Works for any array size within constraints
❌ Risk of integer overflow for large values
❌ Slightly more complex logic
Optimal (O(1) space with bits):
✅ Most space-efficient
✅ Fast bitwise operations
❌ Limited by integer bit size (assumes values fit in 16 bits)
❌ Most complex to understand and debug
For production code, I'd recommend the improved approach as it balances readability with the space constraint, unless we have specific performance requirements that favor bit manipulation."
Interviewer: "Perfect! You've shown excellent problem-solving skills. One final question: how would you handle edge cases?"
Candidate: "Great question! Here are the key edge cases I'd consider:
Empty array: Return empty array
Single element array: Return the same array
Invalid indices: The problem guarantees 0 ≤ A[i] ≤ N-1, so this shouldn't occur
Large values: For the improved approach, check for overflow
Negative values: The problem guarantees non-negative values
I'd add input validation:
Apply to rearrange_Ar...
And for the improved approach, I'd add overflow checks:
Apply to rearrange_Ar...
This shows defensive programming and consideration for real-world scenarios!"

 */