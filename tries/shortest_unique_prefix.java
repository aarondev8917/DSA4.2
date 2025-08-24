// https://www.scaler.com/academy/mentee-dashboard/class/407991/assignment/problems/277

// https://www.scaler.com/academy/mentee-dashboard/class/407991/assignment/problems/277

import java.util.*;

public class shortest_unique_prefix {
    
    // ==========================================
    // APPROACH 1: BRUTE FORCE
    // ==========================================
    /**
     * Brute Force Approach
     * Time Complexity: O(N * L * N * L) = O(N² * L²) where N = number of words, L = average length
     * Space Complexity: O(1) excluding output array
     * 
     * For each word, try prefixes of increasing length until we find one that's unique
     */
    public static String[] shortestUniquePrefixBruteForce(String[] words) {
        int n = words.length;
        String[] result = new String[n];
        
        for (int i = 0; i < n; i++) {
            String currentWord = words[i];
            int prefixLength = 1;
            
            // Try prefixes of increasing length
            while (prefixLength <= currentWord.length()) {
                String currentPrefix = currentWord.substring(0, prefixLength);
                boolean isUnique = true;
                
                // Check if this prefix is unique among all other words
                for (int j = 0; j < n; j++) {
                    if (i != j && words[j].startsWith(currentPrefix)) {
                        isUnique = false;
                        break;
                    }
                }
                
                if (isUnique) {
                    result[i] = currentPrefix;
                    break;
                }
                prefixLength++;
            }
        }
        
        return result;
    }
    
    // ==========================================
    // APPROACH 2: IMPROVED (SORTING + COMPARISON)
    // ==========================================
    /**
     * Improved Approach using Sorting
     * Time Complexity: O(N * L * log N) where N = number of words, L = average length
     * Space Complexity: O(N * L) for storing sorted words
     * 
     * Sort words and compare each word with its neighbors to find unique prefix
     */
    public static String[] shortestUniquePrefixImproved(String[] words) {
        int n = words.length;
        String[] result = new String[n];
        
        // Create array of indices to maintain original order
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        
        // Sort indices based on words
        Arrays.sort(indices, (a, b) -> words[a].compareTo(words[b]));
        
        // Find unique prefix for each word by comparing with neighbors
        for (int i = 0; i < n; i++) {
            int originalIndex = indices[i];
            String currentWord = words[originalIndex];
            
            int maxPrefixLength = 1;
            
            // Compare with previous word
            if (i > 0) {
                String prevWord = words[indices[i - 1]];
                int commonPrefixLength = getCommonPrefixLength(currentWord, prevWord);
                maxPrefixLength = Math.max(maxPrefixLength, commonPrefixLength + 1);
            }
            
            // Compare with next word
            if (i < n - 1) {
                String nextWord = words[indices[i + 1]];
                int commonPrefixLength = getCommonPrefixLength(currentWord, nextWord);
                maxPrefixLength = Math.max(maxPrefixLength, commonPrefixLength + 1);
            }
            
            // Ensure we don't exceed word length
            maxPrefixLength = Math.min(maxPrefixLength, currentWord.length());
            result[originalIndex] = currentWord.substring(0, maxPrefixLength);
        }
        
        return result;
    }
    
    // Helper method to find common prefix length between two strings
    private static int getCommonPrefixLength(String s1, String s2) {
        int minLength = Math.min(s1.length(), s2.length());
        int commonLength = 0;
        
        for (int i = 0; i < minLength; i++) {
            if (s1.charAt(i) == s2.charAt(i)) {
                commonLength++;
            } else {
                break;
            }
        }
        
        return commonLength;
    }
    
    // ==========================================
    // APPROACH 3: OPTIMAL (TRIE DATA STRUCTURE)
    // ==========================================
    /**
     * Optimal Approach using Trie
     * Time Complexity: O(N * L) where N = number of words, L = average length
     * Space Complexity: O(N * L) for trie structure
     * 
     * Build a trie and traverse to find the shortest unique prefix for each word
     */
    public static String[] shortestUniquePrefixOptimal(String[] words) {
        // Build trie
        TrieNode root = buildTrie(words);
        
        // Find shortest unique prefix for each word
        String[] result = new String[words.length];
        for (int i = 0; i < words.length; i++) {
            result[i] = findShortestUniquePrefix(root, words[i]);
        }
        
        return result;
    }
    
    // Trie Node class
    static class TrieNode {
        Map<Character, TrieNode> children;
        int count; // Number of words that pass through this node
        
        TrieNode() {
            children = new HashMap<>();
            count = 0;
        }
    }
    
    // Build trie from words
    private static TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        
        for (String word : words) {
            TrieNode current = root;
            for (char c : word.toCharArray()) {
                // Fixed: Use containsKey check instead of putIfAbsent
                if (!current.children.containsKey(c)) {
                    current.children.put(c, new TrieNode());
                }
                current = current.children.get(c);
                current.count++;
            }
        }
        
        return root;
    }
    
    // Find shortest unique prefix for a word
    private static String findShortestUniquePrefix(TrieNode root, String word) {
        TrieNode current = root;
        StringBuilder prefix = new StringBuilder(); // Fixed: Capital S in StringBuilder
        
        for (char c : word.toCharArray()) {
            current = current.children.get(c);
            prefix.append(c);
            
            // If this node has count 1, it's unique
            if (current.count == 1) {
                break;
            }
        }
        
        return prefix.toString();
    }
    
    // ==========================================
    // TESTING AND DRY RUN
    // ==========================================
    public static void main(String[] args) {
        // Test cases
        String[] test1 = {"zebra", "dog", "duck", "dove"};
        String[] test2 = {"apple", "ball", "cat"};
        
        System.out.println("=== BRUTE FORCE APPROACH ===");
        System.out.println("Test 1: " + Arrays.toString(shortestUniquePrefixBruteForce(test1)));
        System.out.println("Test 2: " + Arrays.toString(shortestUniquePrefixBruteForce(test2)));
        
        System.out.println("\n=== IMPROVED APPROACH ===");
        System.out.println("Test 1: " + Arrays.toString(shortestUniquePrefixImproved(test1)));
        System.out.println("Test 2: " + Arrays.toString(shortestUniquePrefixImproved(test2)));
        
        System.out.println("\n=== OPTIMAL APPROACH ===");
        System.out.println("Test 1: " + Arrays.toString(shortestUniquePrefixOptimal(test1)));
        System.out.println("Test 2: " + Arrays.toString(shortestUniquePrefixOptimal(test2)));
        
        // Dry run example
        System.out.println("\n=== DRY RUN EXAMPLE ===");
        dryRunExample();
    }
    
    // Dry run with step-by-step explanation
    private static void dryRunExample() {
        String[] words = {"zebra", "dog", "duck", "dove"};
        System.out.println("Input: " + Arrays.toString(words));
        
        // Build trie step by step
        System.out.println("\nBuilding Trie:");
        TrieNode root = new TrieNode();
        
        // Insert "zebra"
        System.out.println("1. Insert 'zebra':");
        insertWord(root, "zebra", 0);
        printTrie(root, "", 0);
        
        // Insert "dog"
        System.out.println("\n2. Insert 'dog':");
        insertWord(root, "dog", 0);
        printTrie(root, "", 0);
        
        // Insert "duck"
        System.out.println("\n3. Insert 'duck':");
        insertWord(root, "duck", 0);
        printTrie(root, "", 0);
        
        // Insert "dove"
        System.out.println("\n4. Insert 'dove':");
        insertWord(root, "dove", 0);
        printTrie(root, "", 0);
        
        // Find prefixes
        System.out.println("\nFinding shortest unique prefixes:");
        String[] result = shortestUniquePrefixOptimal(words);
        System.out.println("Result: " + Arrays.toString(result));
    }
    
    private static void insertWord(TrieNode node, String word, int index) {
        if (index == word.length()) return;
        
        char c = word.charAt(index);
        // Fixed: Use containsKey check instead of putIfAbsent
        if (!node.children.containsKey(c)) {
            node.children.put(c, new TrieNode());
        }
        node.children.get(c).count++;
        insertWord(node.children.get(c), word, index + 1);
    }
    
    private static void printTrie(TrieNode node, String prefix, int depth) {
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            System.out.println(prefix + "├─ " + entry.getKey() + " (count: " + entry.getValue().count + ")");
            printTrie(entry.getValue(), prefix + "│  ", depth + 1);
        }
    }
}

// ==========================================
// MOCK INTERVIEW CONVERSATION
// ==========================================

/*
INTERVIEWER: "Can you solve the shortest unique prefix problem? Given a list of words, find the shortest unique prefix for each word."

CANDIDATE: "I'll start with a brute force approach and then optimize it. Let me break this down:

1. For each word, I need to find the shortest prefix that's not a prefix of any other word
2. I can try prefixes of increasing length until I find a unique one

Let me implement the brute force first..."

INTERVIEWER: "What's the time complexity of your brute force solution?"

CANDIDATE: "For each word, I'm trying prefixes of length 1 to L, and for each prefix, I'm checking all N words. So it's O(N * L * N * L) = O(N² * L²). This is quite inefficient."

INTERVIEWER: "Can you optimize this?"

CANDIDATE: "Yes! I can use sorting. If I sort the words, I only need to compare each word with its immediate neighbors to find the unique prefix. This reduces complexity to O(N * L * log N)."

INTERVIEWER: "Good thinking! Can you do even better?"

CANDIDATE: "Absolutely! I can use a Trie data structure. I'll build a trie from all words, keeping track of how many words pass through each node. Then for each word, I traverse the trie until I find a node with count 1. This gives me O(N * L) time complexity."

INTERVIEWER: "Excellent! Can you explain how the trie approach works with an example?"

CANDIDATE: "Sure! Let's take ['zebra', 'dog', 'duck', 'dove']:

1. Build trie: 'z' has count 1 (unique), 'd' has count 3 (shared by dog, duck, dove)
2. For 'zebra': traverse to 'z' → count is 1 → return 'z'
3. For 'dog': traverse 'd' (count=3) → 'o' (count=1) → return 'do'
4. For 'duck': traverse 'd' (count=3) → 'u' (count=1) → return 'du'
5. For 'dove': traverse 'd' (count=3) → 'o' (count=2) → 'v' (count=1) → return 'dov'

The key insight is that a node with count 1 means only one word passes through it, making it unique."

INTERVIEWER: "Perfect! You've shown excellent problem-solving progression from naive to optimal. What are the trade-offs?"

CANDIDATE: "The trade-offs are:
- Brute Force: Simple to implement but very slow O(N² * L²)
- Sorting: Better performance O(N * L * log N) but more complex logic
- Trie: Optimal O(N * L) but requires more space O(N * L) and more complex implementation

For production, I'd choose the trie approach unless memory is extremely constrained."

INTERVIEWER: "Great work! You've demonstrated systematic thinking and optimization skills."
*/


// ==========================================
// MOCK INTERVIEW CONVERSATION
// ==========================================

/*
INTERVIEWER: "Can you solve the shortest unique prefix problem? Given a list of words, find the shortest unique prefix for each word."

CANDIDATE: "I'll start with a brute force approach and then optimize it. Let me break this down:

1. For each word, I need to find the shortest prefix that's not a prefix of any other word
2. I can try prefixes of increasing length until I find a unique one

Let me implement the brute force first..."

INTERVIEWER: "What's the time complexity of your brute force solution?"

CANDIDATE: "For each word, I'm trying prefixes of length 1 to L, and for each prefix, I'm checking all N words. So it's O(N * L * N * L) = O(N² * L²). This is quite inefficient."

INTERVIEWER: "Can you optimize this?"

CANDIDATE: "Yes! I can use sorting. If I sort the words, I only need to compare each word with its immediate neighbors to find the unique prefix. This reduces complexity to O(N * L * log N)."

INTERVIEWER: "Good thinking! Can you do even better?"

CANDIDATE: "Absolutely! I can use a Trie data structure. I'll build a trie from all words, keeping track of how many words pass through each node. Then for each word, I traverse the trie until I find a node with count 1. This gives me O(N * L) time complexity."

INTERVIEWER: "Excellent! Can you explain how the trie approach works with an example?"

CANDIDATE: "Sure! Let's take ['zebra', 'dog', 'duck', 'dove']:

1. Build trie: 'z' has count 1 (unique), 'd' has count 3 (shared by dog, duck, dove)
2. For 'zebra': traverse to 'z' → count is 1 → return 'z'
3. For 'dog': traverse 'd' (count=3) → 'o' (count=1) → return 'do'
4. For 'duck': traverse 'd' (count=3) → 'u' (count=1) → return 'du'
5. For 'dove': traverse 'd' (count=3) → 'o' (count=2) → 'v' (count=1) → return 'dov'

The key insight is that a node with count 1 means only one word passes through it, making it unique."

INTERVIEWER: "Perfect! You've shown excellent problem-solving progression from naive to optimal. What are the trade-offs?"

CANDIDATE: "The trade-offs are:
- Brute Force: Simple to implement but very slow O(N² * L²)
- Sorting: Better performance O(N * L * log N) but more complex logic
- Trie: Optimal O(N * L) but requires more space O(N * L) and more complex implementation

For production, I'd choose the trie approach unless memory is extremely constrained."

INTERVIEWER: "Great work! You've demonstrated systematic thinking and optimization skills."
*/

/**
 * Summary
I've implemented three approaches to solve the shortest unique prefix problem:
1. Brute Force Approach
Time Complexity: O(N² * L²)
Space Complexity: O(1)
Simple but inefficient - checks each prefix against all other words
2. Improved Approach (Sorting)
Time Complexity: O(N * L * log N)
Space Complexity: O(N * L)
Uses sorting to reduce comparisons to neighbors only
3. Optimal Approach (Trie)
Time Complexity: O(N * L)
Space Complexity: O(N * L)
Uses trie data structure for optimal performance
Key Features:
✅ Well-structured code with clear separation of approaches
📈 Complexity analysis for each method
💬 Comprehensive comments explaining the logic
🔁 Dry run example with step-by-step trie construction
🎯 Mock interview conversation showing problem-solving progression
The trie approach is the most efficient because it builds a prefix tree and uses node counts to identify unique prefixes in a single pass through each word.
 */