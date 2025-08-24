// https://www.scaler.com/academy/mentee-dashboard/class/407991/assignment/problems/9366

public class spelling_checker {
    // ==========================================
    // APPROACH 1: BRUTE FORCE
    // ==========================================
    /**
     * Brute Force Approach
     * Time Complexity: O(n*m) where n = |B|, m = |A|
     * Space Complexity: O(1) - only output array
     * 
     * For each word in B, we linearly search through the entire dictionary A
     */
    public int[] solveBruteForce(String[] A, String[] B){
        int[] result = new int[B.length];

        // For each word in array B
        for(int i = 0; i < B.length; i++){
            String word = B[i];
            boolean found = false;

            // Check if word exists in dictionary A
            for(int j = 0; j < A.length; j++){
                if(A[j].equals(word)){
                    found = true;
                    break; // Found the word, no need to continue searching
                }
            }

            result[i] = found ? 1 : 0;
        }
        return result;
    }

    // ==========================================
    // APPROACH 2: IMPROVED (USING HASH SET)
    // ==========================================
    /**
     * Improved Approach using HashSet
     * Time Complexity: O(n + m) where n = |A|, m = |B|
     * Space Complexity: O(n) for storing dictionary in HashSet
     * 
     * Convert dictionary to HashSet for O(1) lookup time
     */
    public int[] solveImproved(String[] A, String[] B){
        //Convert dictionary to HashSet for O(1) lookup
        Set<String> dictionary = new HashSet<>();
        for(String word : A){
            dictionary.add(word);
        }

        int[] result = new int[B.length];

        // Check each word in B against the HashSet
        for(int i = 0; i < B.length; i++){
            result[i] = dictionary.contains(B[i]) ? 1 : 0;
        }

        return result;
    }

// ==========================================
    // APPROACH 3: OPTIMAL (USING TRIE)
    // ==========================================
    /**
     * Optimal Approach using Trie Data Structure
     * Time Complexity: O(n*k + m*k) where n = |A|, m = |B|, k = average word length
     * Space Complexity: O(n*k) for storing trie
     * 
     * Build a trie from dictionary and search each word
     * More efficient for large dictionaries with common prefixes
     */

     private int[] solveOptimal(String[] A, String[] B){
        // Build simple trie from dictionary
        TrieNode root = buildSimpleTrie(A);

        int[] result = new int[B.length];

        // Check each word in B using trie
        for(int i = 0; i < B.length; i++){
            result[i] = searchInSimpleTrie(root, B[i]) ? 1 : 0;
        }

        return result;
     }


     // Simplified Trie Node - just use array of 26 characters
     private static class TrieNode {
        TrieNode[] children;
        boolean isEnd;

        TrieNode(){
            children = new TrieNode[26]; // Assuming lowercase letters only
            isEnd = false;
        }
     }

     // Build Trie - much simpler implementation
     private TrieNode buildSimpleTrie(String[] dictionary){
        TrieNode root = new TrieNode();

        for(String word : dictionary){
            TrieNode current = root;

            for(char ch : word.toCharArray()){
                int index = ch - 'a'; //Convert char to 0-25 index

                if(current.children[index] == null){
                    current.children[index] = new TrieNode();
                }
                current = current.children[index];
            }

            current.isEnd = true; // Mark end of word
        }

        return root;
     }

     // Search in trie - straightforward implementation
     private boolean searchInSimpleTrie(TrieNode root, String word){
        TrieNode current = root;

        for(char ch : word.toCharArray()){
            int index = ch - 'a';

            if(current.children[index] == null){
                return false;
            }
            current = current.children[index];
        }

        return current.isEnd;
     }


    
}


/**
 * 
Given an array of words A (dictionary) and another array B (which contain some words).












You have to return the binary array (of length |B|) as the answer where 1 denotes that the word is present in the dictionary and 0 denotes it is not present.

Formally, for each word in B, you need to return 1 if it is present in Dictionary and 0 if not.

Such problems can be seen in real life when we work on any online editor (like Google Documnet), if the word is not valid it is underlined by a red line.

NOTE: Try to do this in O(n) time complexity.




Problem Constraints

1 <= |A| <= 1000

1 <= sum of all strings in A <= 50000

1 <= |B| <= 1000



Input Format

First argument is array of strings A.

First argument is array of strings B.



Output Format

Return the binary array of integers according to the given format.



Example Input

Input 1:

A = [ "hat", "cat", "rat" ]
B = [ "cat", "ball" ]
Input 2:

A = [ "tape", "bcci" ]
B = [ "table", "cci" ]


Example Output

Output 1:

[1, 0]
Output 2:

[0, 0]


Example Explanation

Explanation 1:

Only "cat" is present in the dictionary.
Explanation 2:

None of the words are present in the dictionary.


## 🛠️ Interview-Oriented Engineering Prompt

Solve this coding problem in Java using three approaches:

1. **Brute Force**
2. **Improved/Suboptimal**
3. **Optimal**

### For Each Version:
- ✅ Follow best practices in **code structure**, **variable naming**, and **function design**
- 📈 Annotate with **time and space complexity**
- 💬 Add **inline comments** explaining the logic
- 🔁 Include **dry-run examples** with step-by-step walkthroughs

### Final Output:
Simulate a **mock interview conversation** between:
- An **interviewer** evaluating the solution and asking insightful follow-up questions
- A **candidate** clearly explaining their reasoning, improvements, and trade-offs

🎯 The interviewer should be impressed with the candidate’s structured approach, clarity of thought, and progression from naive to optimized solution.


I'll help you solve this spelling checker problem using three different approaches in Java. Let me first examine the current file and then implement the solutions.
Now I'll implement the three approaches for the spelling checker problem:
Apply to spelling_che...
�� DRY-RUN EXAMPLES
Test Case 1: A = ["hat", "cat", "rat"], B = ["cat", "ball"]
Brute Force Approach:
Check "cat":
Compare "cat" with "hat" → false
Compare "cat" with "cat" → true → result[0] = 1
Check "ball":
Compare "ball" with "hat" → false
Compare "ball" with "cat" → false
Compare "ball" with "rat" → false → result[1] = 0
Result: [1, 0]
Improved Approach (HashSet):
Build HashSet: {"hat", "cat", "rat"}
Check "cat": HashSet.contains("cat") → true → result[0] = 1
Check "ball": HashSet.contains("ball") → false → result[1] = 0
Result: [1, 0]
Optimal Approach (Trie):
Build Trie:
Apply to spelling_che...
Search "cat": Follow path c→a→t, isEndOfWord = true → result[0] = 1
Search "ball": Follow path b→a, no 'l' child → result[1] = 0
Result: [1, 0]
🎭 MOCK INTERVIEW CONVERSATION
Interviewer: "Can you solve this spelling checker problem? We have a dictionary and need to check if words exist in it."
Candidate: "I'll approach this step by step. Let me start with a brute force solution and then optimize it."
Interviewer: "Good approach. What's your brute force solution?"
Candidate: "For each word in array B, I'll linearly search through the entire dictionary A. Time complexity is O(nm) where n is the size of B and m is the size of A. Space complexity is O(1) since I only need the output array."### Interviewer: "Can you optimize this?"### Candidate: "Yes! I can use a HashSet to store the dictionary. Building the HashSet takes O(n) time, and each lookup is O(1). So overall time complexity becomes O(n + m), and space complexity is O(n) for the HashSet."### Interviewer: "Excellent! What if the dictionary is very large with many common prefixes?"### Candidate: "Ah, for that scenario, I'd use a Trie data structure. Building the trie takes O(nk) where k is average word length, and searching takes O(mk). While the time complexity might be similar to HashSet, Trie is more space-efficient for words with common prefixes and allows for prefix-based operations."### Interviewer: "Great thinking! What are the trade-offs between these approaches?"### Candidate: "Brute force is simple but inefficient. HashSet gives the best average-case performance and is easy to implement. Trie is optimal for large dictionaries with common prefixes and enables additional operations like prefix matching, but has more complex implementation and might be overkill for simple spell checking."### Interviewer: "Perfect! You've shown excellent problem-solving skills and understanding of data structures. Well done!"---## 📊 COMPLEXITY COMPARISON| Approach | Time Complexity | Space Complexity | Best For | |----------|----------------|------------------|----------| | Brute Force | O(nm) | O(1) | Small datasets, simple implementation |
HashSet	O(n + m)	O(n)	General purpose, best average 
 */