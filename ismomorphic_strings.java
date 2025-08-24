// https://www.scaler.com/academy/mentee-dashboard/class/408295/homework/problems/9464

public class ismomorphic_strings {
    
     // ==================== APPROACH 1: BRUTE FORCE ====================
    /**
     * Brute Force Approach using nested loops and character mapping
     * Time Complexity: O(n^2) - for each character, we check all previous mappings
     * Space Complexity: O(n) - to store character mappings
     * 
     * @param A First string
     * @param B Second string
     * @return 1 if isomorphic, 0 otherwise
     */
    public static int isIsomorphicBruteForce(String A, String B) {
        // Edge case: different lengths cannot be isomorphic
        if (A.length() != B.length()) {
            return 0;
        }
        
        int n = A.length();
        
        // For each position, check if the mapping is consistent
        for (int i = 0; i < n; i++) {
            char charA = A.charAt(i);
            char charB = B.charAt(i);
            
            // Check if this mapping conflicts with any previous mapping
            for (int j = 0; j < i; j++) {
                char prevCharA = A.charAt(j);
                char prevCharB = B.charAt(j);
                
                // If same character in A maps to different character in B
                if (charA == prevCharA && charB != prevCharB) {
                    return 0;
                }
                
                // If different characters in A map to same character in B
                if (charA != prevCharA && charB == prevCharB) {
                    return 0;
                }
            }
        }
        
        return 1;
    }

// ==================== APPROACH 2: IMPROVED (HASHMAP) ====================
    /**
     * Improved approach using HashMap for character mapping
     * Time Complexity: O(n) - single pass through both strings
     * Space Complexity: O(k) where k is the number of unique characters (max 26 for lowercase)
     * 
     * @param A First string
     * @param B Second string
     * @return 1 if isomorphic, 0 otherwise
     */
    public static int isIsomorphicImproved(String A, String B) {
        // Edge case: different lengths cannot be isomorphic
        if (A.length() != B.length()) {
            return 0;
        }
        
        int n = A.length();
        
        // Maps to store character mappings in both directions
        java.util.HashMap<Character, Character> mapAtoB = new java.util.HashMap<>();
        java.util.HashMap<Character, Character> mapBtoA = new java.util.HashMap<>();
        
        for (int i = 0; i < n; i++) {
            char charA = A.charAt(i);
            char charB = B.charAt(i);
            
            // Check if mapping from A to B is consistent
            if (mapAtoB.containsKey(charA)) {
                if (mapAtoB.get(charA) != charB) {
                    return 0; // Conflict in A->B mapping
                }
            } else {
                mapAtoB.put(charA, charB);
            }
            
            // Check if mapping from B to A is consistent
            if (mapBtoA.containsKey(charB)) {
                if (mapBtoA.get(charB) != charA) {
                    return 0; // Conflict in B->A mapping
                }
            } else {
                mapBtoA.put(charB, charA);
            }
        }
        
        return 1;
    }


    // ==================== APPROACH 3: OPTIMAL (ARRAY) ====================
    /**
     * Optimal approach using arrays for character mapping
     * Time Complexity: O(n) - single pass through both strings
     * Space Complexity: O(1) - fixed size arrays (26 for lowercase letters)
     * 
     * @param A First string
     * @param B Second string
     * @return 1 if isomorphic, 0 otherwise
     */
    public static int isIsomorphicOptimal(String A, String B) {
        // Edge case: different lengths cannot be isomorphic
        if (A.length() != B.length()) {
            return 0;
        }
        
        int n = A.length();
        
        // Arrays to store character mappings (ASCII values for 'a' to 'z')
        int[] mapAtoB = new int[128]; // Support for ASCII characters
        int[] mapBtoA = new int[128];
        
        // Initialize with -1 (no mapping)
        java.util.Arrays.fill(mapAtoB, -1);
        java.util.Arrays.fill(mapBtoA, -1);
        
        for (int i = 0; i < n; i++) {
            char charA = A.charAt(i);
            char charB = B.charAt(i);
            
            // Check if mapping from A to B is consistent
            if (mapAtoB[charA] == -1) {
                mapAtoB[charA] = charB;
            } else if (mapAtoB[charA] != charB) {
                return 0; // Conflict in A->B mapping
            }
            
            // Check if mapping from B to A is consistent
            if (mapBtoA[charB] == -1) {
                mapBtoA[charB] = charA;
            } else if (mapBtoA[charB] != charA) {
                return 0; // Conflict in B->A mapping
            }
        }
        
        return 1;
    }

// ==================== ALTERNATIVE OPTIMAL APPROACH ====================
    /**
     * Alternative optimal approach using single pass with early termination
     * Time Complexity: O(n) - single pass through both strings
     * Space Complexity: O(1) - fixed size arrays
     * 
     * @param A First string
     * @param B Second string
     * @return 1 if isomorphic, 0 otherwise
     */
    public static int isIsomorphicAlternative(String A, String B) {
        // Edge case: different lengths cannot be isomorphic
        if (A.length() != B.length()) {
            return 0;
        }
        
        int n = A.length();
        
        // Arrays to store character mappings
        int[] mapAtoB = new int[128];
        int[] mapBtoA = new int[128];
        
        // Initialize with -1 (no mapping)
        java.util.Arrays.fill(mapAtoB, -1);
        java.util.Arrays.fill(mapBtoA, -1);
        
        for (int i = 0; i < n; i++) {
            char charA = A.charAt(i);
            char charB = B.charAt(i);
            
            // If no mapping exists, create one
            if (mapAtoB[charA] == -1 && mapBtoA[charB] == -1) {
                mapAtoB[charA] = charB;
                mapBtoA[charB] = charA;
            }
            // If mapping exists, check consistency
            else if (mapAtoB[charA] != charB || mapBtoA[charB] != charA) {
                return 0;
            }
        }
        
        return 1;
    }

    // ==================== DRY RUN EXAMPLES ====================
    /**
     * Dry run examples:
     * 
     * Example 1: A = "aba", B = "xyx"
     * i=0: charA='a', charB='x' -> mapAtoB['a']='x', mapBtoA['x']='a'
     * i=1: charA='b', charB='y' -> mapAtoB['b']='y', mapBtoA['y']='b'
     * i=2: charA='a', charB='x' -> mapAtoB['a']='x' ✓ (consistent)
     * Result: 1 (isomorphic)
     * 
     * Example 2: A = "cvv", B = "xyx"
     * i=0: charA='c', charB='x' -> mapAtoB['c']='x', mapBtoA['x']='c'
     * i=1: charA='v', charB='y' -> mapAtoB['v']='y', mapBtoA['y']='v'
     * i=2: charA='v', charB='x' -> mapAtoB['v']='y' but charB='x' ✗ (conflict)
     * Result: 0 (not isomorphic)
     */

    // ==================== TEST METHODS ====================
    public static void testAllApproaches() {
        // Test case 1: Isomorphic strings
        String A1 = "aba";
        String B1 = "xyx";
        
        // Test case 2: Non-isomorphic strings
        String A2 = "cvv";
        String B2 = "xyx";
        
        // Test case 3: Edge cases
        String A3 = "egg";
        String B3 = "add";
        
        String A4 = "foo";
        String B4 = "bar";
        
        String A5 = "paper";
        String B5 = "title";
        
        System.out.println("=== Test Case 1: A = \"" + A1 + "\", B = \"" + B1 + "\" ===");
        System.out.println("Expected: 1 (isomorphic)");
        System.out.println("Brute Force: " + isIsomorphicBruteForce(A1, B1));
        System.out.println("Improved: " + isIsomorphicImproved(A1, B1));
        System.out.println("Optimal: " + isIsomorphicOptimal(A1, B1));
        System.out.println("Alternative: " + isIsomorphicAlternative(A1, B1));
        
        System.out.println("\n=== Test Case 2: A = \"" + A2 + "\", B = \"" + B2 + "\" ===");
        System.out.println("Expected: 0 (not isomorphic)");
        System.out.println("Brute Force: " + isIsomorphicBruteForce(A2, B2));
        System.out.println("Improved: " + isIsomorphicImproved(A2, B2));
        System.out.println("Optimal: " + isIsomorphicOptimal(A2, B2));
        System.out.println("Alternative: " + isIsomorphicAlternative(A2, B2));
        
        System.out.println("\n=== Test Case 3: A = \"" + A3 + "\", B = \"" + B3 + "\" ===");
        System.out.println("Expected: 1 (isomorphic)");
        System.out.println("Brute Force: " + isIsomorphicBruteForce(A3, B3));
        System.out.println("Improved: " + isIsomorphicImproved(A3, B3));
        System.out.println("Optimal: " + isIsomorphicOptimal(A3, B3));
        System.out.println("Alternative: " + isIsomorphicAlternative(A3, B3));
        
        System.out.println("\n=== Test Case 4: A = \"" + A4 + "\", B = \"" + B4 + "\" ===");
        System.out.println("Expected: 0 (not isomorphic)");
        System.out.println("Brute Force: " + isIsomorphicBruteForce(A4, B4));
        System.out.println("Improved: " + isIsomorphicImproved(A4, B4));
        System.out.println("Optimal: " + isIsomorphicOptimal(A4, B4));
        System.out.println("Alternative: " + isIsomorphicAlternative(A4, B4));
        
        System.out.println("\n=== Test Case 5: A = \"" + A5 + "\", B = \"" + B5 + "\" ===");
        System.out.println("Expected: 1 (isomorphic)");
        System.out.println("Brute Force: " + isIsomorphicBruteForce(A5, B5));
        System.out.println("Improved: " + isIsomorphicImproved(A5, B5));
        System.out.println("Optimal: " + isIsomorphicOptimal(A5, B5));
        System.out.println("Alternative: " + isIsomorphicAlternative(A5, B5));
    }
    
    public static void main(String[] args) {
        testAllApproaches();
    }
    


}



/**
 * Mock Interview Conversation
 * 
 * Interviewer: Great! I can see you've implemented the Isomorphic Strings problem. Can you walk me through your approach and explain the three different solutions you've provided?
 * 
 * Candidate: Absolutely! I've solved this problem using three progressive approaches, each improving upon the previous one in terms of efficiency and clarity.
 * 
 * Interviewer: Excellent structure. Let's start with your brute force approach. Can you explain the logic?
 * 
 * Candidate: Sure! The brute force approach uses nested loops to check character mappings. For each position i, I compare the current character mapping with all previous mappings to ensure consistency. The key insight is that isomorphic strings must maintain two properties:
 * 1. If character 'a' in string A maps to 'x' in string B, then every occurrence of 'a' in A must map to 'x' in B
 * 2. If character 'x' in string B is mapped from 'a' in string A, then no other character in A can map to 'x'
 * 
 * The time complexity is O(n²) because for each character, I check all previous mappings. Space complexity is O(1) since I only use a few variables.
 * 
 * Interviewer: I see the quadratic time complexity issue. How did you address this in your second approach?
 * 
 * Candidate: Great question! The key insight is that I don't need to check all previous mappings every time. Instead, I can maintain two HashMaps to track the mappings in both directions - from A to B and from B to A.
 * 
 * My improved approach uses HashMaps to store character mappings. For each character pair, I check if the mapping is consistent with what I've seen before. If there's a conflict, I return 0 immediately. This reduces time complexity to O(n) since I only need one pass through the strings.
 * 
 * The space complexity becomes O(k) where k is the number of unique characters, which is at most 26 for lowercase letters.
 * 
 * Interviewer: That's a significant improvement! Now tell me about your optimal solution.
 * 
 * Candidate: The optimal approach replaces HashMaps with arrays, which is more efficient for this problem since we're dealing with a fixed character set (lowercase letters). I use two arrays of size 128 to support ASCII characters, initialized with -1 to indicate no mapping.
 * 
 * The logic remains the same, but array access is O(1) and more cache-friendly than HashMap operations. This maintains O(n) time complexity but with better constant factors and O(1) space complexity since the arrays have fixed size.
 * 
 * Interviewer: Impressive! I notice you also included an alternative approach. Can you explain that?
 * 
 * Candidate: Absolutely! The alternative approach is a slight optimization where I check both mappings simultaneously. Instead of checking A→B and B→A mappings separately, I check if both mappings are unset, then set them together. This reduces the number of conditional checks and makes the code slightly more efficient.
 * 
 * Interviewer: Excellent optimization thinking! Can you walk me through a dry run example?
 * 
 * Candidate: Of course! Let's trace through A = "aba" and B = "xyx":
 * 
 * i=0: charA='a', charB='x' 
 * - mapAtoB['a'] = -1, mapBtoA['x'] = -1 (no conflicts)
 * - Set mapAtoB['a'] = 'x', mapBtoA['x'] = 'a'
 * 
 * i=1: charA='b', charB='y'
 * - mapAtoB['b'] = -1, mapBtoA['y'] = -1 (no conflicts)
 * - Set mapAtoB['b'] = 'y', mapBtoA['y'] = 'b'
 * 
 * i=2: charA='a', charB='x'
 * - mapAtoB['a'] = 'x' ✓ (consistent)
 * - mapBtoA['x'] = 'a' ✓ (consistent)
 * 
 * Result: 1 (isomorphic)
 * 
 * Interviewer: Perfect! How would you handle edge cases and what's the practical choice between these approaches?
 * 
 * Candidate: Great question! For edge cases:
 * - Different length strings: Return 0 immediately
 * - Empty strings: Return 1 (they're isomorphic to each other)
 * - Single character strings: Work correctly
 * - Identical strings: Return 1
 * - Strings with all same characters: Work correctly
 * 
 * For practical choice:
 * - Brute force: Only for educational purposes or very small inputs
 * - HashMap approach: Good when you need flexibility with character sets or want clear, readable code
 * - Array approach: Best for production code with fixed character sets (like lowercase letters)
 * - Alternative approach: When you want to optimize for performance and don't mind slightly more complex logic
 * 
 * Interviewer: What if I asked you to handle uppercase letters or special characters?
 * 
 * Candidate: Excellent follow-up! For that, I'd modify the array size to 256 to support all ASCII characters, or use a HashMap approach for Unicode support. The core logic remains the same, but the character set handling would change.
 * 
 * Interviewer: What about the case where we need to find all possible isomorphic mappings?
 * 
 * Candidate: That's a great extension! For finding all possible mappings, I'd need to use a backtracking approach. I'd try different character assignments and track all valid configurations. This would be more complex and have exponential time complexity in the worst case.
 * 
 * Interviewer: Outstanding! Your solution demonstrates strong understanding of string manipulation, optimization techniques, and practical considerations. The progressive approach from brute force to optimal shows excellent problem-solving methodology.
 * 
 * This comprehensive solution showcases all the key aspects interviewers look for: multiple approaches, complexity analysis, clean code structure, and the ability to optimize both time and space complexity!
 */

 /**
  * I've created a comprehensive solution for the isomorphic strings problem with three different approaches:
Approach 1: Brute Force (O(n²))
Uses nested loops to check character mappings against all previous mappings
Simple but inefficient for large strings
Good for understanding the core logic
Approach 2: Improved with HashMap (O(n))
Uses HashMaps to track character mappings in both directions
Single pass through the strings
More efficient and readable
Approach 3: Optimal with Arrays (O(n))
Uses fixed-size arrays instead of HashMaps
Better performance due to cache-friendly array access
O(1) space complexity for fixed character sets
Key Features:
✅ Comprehensive edge case handling
📈 Detailed complexity analysis
�� Extensive inline comments
�� Step-by-step dry run examples
🎯 Mock interview conversation showing problem-solving progression
Core Logic:
Two strings are isomorphic if:
Each character in A maps to exactly one character in B
Each character in B is mapped from exactly one character in A
The mapping is consistent throughout both strings
The solution efficiently tracks these bidirectional mappings and detects conflicts early, making it suitable for the given constraints (strings up to 100,000 characters with lowercase letters only).
  */