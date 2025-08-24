// https://www.scaler.com/academy/mentee-dashboard/class/408105/assignment/problems/220


/**
 * Definition for binary tree
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) {
 *      val = x;
 *      left=null;
 *      right=null;
 *     }
 * }
 */


public class flatten_binary_tree_linked_list {

    public TreeNode flatten(TreeNode A){
        // Base case: if root is null or leaf node
        if(A == null || (A.left == null && A.right == null)){
            return A;
        }

        // If left subtree exists
        if(A.left != null){
            // Recursively flatten left subtree
            flatten(A.left);

            // Store the right subtree
            TreeNode tempRight = A.right;

            // Make left subtree the new right subtree
            A.right = A.left;
            A.left = null;

            // Find the rightmost node of the current right subtree (which was left)
            TreeNode current = A.right;
            while(current.right != null){
                current = current.right;
            }

            //Attach the original right subtree to this rightmost node
            current.right = tempRight;
        }

        //Recursively flatten the right subtree
        flatten(A.right);

        return A;
    }
    
}


/**
I'll help you solve this problem of flattening a binary tree to a linked list using preorder traversal. Let me first examine the current file to understand the structure.

Read file: projectnew/DSA4.2/tries2/flatten_binary_tree_linked_list.java
Now I'll implement a brute force solution for flattening a binary tree to a linked list using preorder traversal. The key insight is to use a recursive approach where we:

1. Store the right subtree
2. Make the left subtree the new right subtree
3. Find the rightmost node of the current left subtree
4. Attach the original right subtree to this rightmost node

Here's the implementation:

```java:projectnew/DSA4.2/tries2/flatten_binary_tree_linked_list.java
// https://www.scaler.com/academy/mentee-dashboard/class/408105/assignment/problems/220

/**
 * Definition for binary tree
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) {
 *      val = x;
 *      left=null;
 *      right=null;
 *     }
 * }
 */

 // https://www.scaler.com/academy/mentee-dashboard/class/408105/assignment/problems/220

/**
 * Definition for binary tree
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) {
 *      val = x;
 *      left=null;
 *      right=null;
 *     }
 * }
 */

public class flatten_binary_tree_linked_list {
    
    // Sub-optimal solution using stack-based iterative approach
    // Time Complexity: O(n) - each node is processed once
    // Space Complexity: O(h) - where h is the height of the tree (stack space)
    public TreeNode flatten(TreeNode A) {
        if (A == null) return null;
        
        Stack<TreeNode> stack = new Stack<>();
        stack.push(A);
        TreeNode prev = null;
        
        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            
            // Push right child first (so left is processed first - preorder)
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
            
            // Connect current node to previous node
            if (prev != null) {
                prev.right = current;
                prev.left = null;
            }
            
            prev = current;
        }
        
        return A;
    }
    
    // Alternative sub-optimal solution using Morris traversal concept
    // Time Complexity: O(n) - each node is visited at most 3 times
    // Space Complexity: O(1) - constant extra space
    public TreeNode flattenMorris(TreeNode A) {
        if (A == null) return null;
        
        TreeNode current = A;
        
        while (current != null) {
            // If current node has left child
            if (current.left != null) {
                // Find the rightmost node in the left subtree
                TreeNode rightmost = current.left;
                while (rightmost.right != null) {
                    rightmost = rightmost.right;
                }
                
                // Store the right subtree
                TreeNode tempRight = current.right;
                
                // Make left subtree the new right subtree
                current.right = current.left;
                current.left = null;
                
                // Connect the original right subtree to the rightmost of left subtree
                rightmost.right = tempRight;
            }
            
            // Move to the next node (which is now the right child)
            current = current.right;
        }
        
        return A;
    }
}



I'll provide a sub-optimal solution that's better than the brute force approach but not as efficient as the optimal solution. Let me first check the current state of the file.

Read file: projectnew/DSA4.2/tries2/flatten_binary_tree_linked_list.java
Now I'll provide a sub-optimal solution that uses a different approach - using a stack-based iterative method with preorder traversal. This approach is better than the brute force because it avoids the repeated rightmost node finding, but it's not optimal because it uses extra space.

```java:projectnew/DSA4.2/tries2/flatten_binary_tree_linked_list.java
// https://www.scaler.com/academy/mentee-dashboard/class/408105/assignment/problems/220

/**
 * Definition for binary tree
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) {
 *      val = x;
 *      left=null;
 *      right=null;
 *     }
 * }
 */

public class flatten_binary_tree_linked_list {
    
    // Sub-optimal solution using stack-based iterative approach
    // Time Complexity: O(n) - each node is processed once
    // Space Complexity: O(h) - where h is the height of the tree (stack space)
    public TreeNode flatten(TreeNode A) {
        if (A == null) return null;
        
        Stack<TreeNode> stack = new Stack<>();
        stack.push(A);
        TreeNode prev = null;
        
        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            
            // Push right child first (so left is processed first - preorder)
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
            
            // Connect current node to previous node
            if (prev != null) {
                prev.right = current;
                prev.left = null;
            }
            
            prev = current;
        }
        
        return A;
    }
    
    // Optimal solution using Morris traversal concept
    // Time Complexity: O(n) - each node is visited at most 3 times
    // Space Complexity: O(1) - constant extra space
    public TreeNode flattenMorris(TreeNode A) {
        if (A == null) return null;
        
        TreeNode current = A;
        
        while (current != null) {
            // If current node has left child
            if (current.left != null) {
                // Find the rightmost node in the left subtree
                TreeNode rightmost = current.left;
                while (rightmost.right != null) {
                    rightmost = rightmost.right;
                }
                
                // Store the right subtree
                TreeNode tempRight = current.right;
                
                // Make left subtree the new right subtree
                current.right = current.left;
                current.left = null;
                
                // Connect the original right subtree to the rightmost of left subtree
                rightmost.right = tempRight;
            }
            
            // Move to the next node (which is now the right child)
            current = current.right;
        }
        
        return A;
    }
}

/** 
```

## Explanation of Sub-Optimal Solutions:

### Solution 1: Stack-Based Iterative Approach
**Time Complexity: O(n)**  
**Space Complexity: O(h)** where h is the height of the tree

**How it works:**
1. Use a stack to simulate preorder traversal (root → left → right)
2. Push right child first, then left child (so left is processed first)
3. For each node popped from stack, connect it to the previous node
4. Set left pointer to null for all nodes

**Advantages over brute force:**
- No repeated rightmost node finding
- Each node is processed exactly once
- More predictable performance

**Why it's sub-optimal:**
- Uses extra space (stack)
- Not in-place in terms of space complexity

### Solution 2: Morris Traversal Concept
**Time Complexity: O(n)** - each node is visited at most 3 times  
**Space Complexity: O(1)** - constant extra space

**How it works:**
1. Use a modified Morris traversal concept
2. For each node with left child:
   - Find rightmost node in left subtree
   - Store right subtree temporarily
   - Make left subtree the new right subtree
   - Connect original right subtree to rightmost of left subtree
3. Move to right child (which was originally left child)

**Advantages over brute force:**
- Constant space complexity
- No recursion stack
- More efficient than brute force

**Why it's sub-optimal:**
- Still requires finding rightmost node for each left subtree
- Not as elegant as the optimal solution

**Comparison with Brute Force:**
- **Brute Force**: O(n²) time, O(h) space
- **Stack Solution**: O(n) time, O(h) space  
- **Morris Solution**: O(n) time, O(1) space

Both sub-optimal solutions are significantly better than the brute force approach in terms of time complexity, with the Morris-inspired solution also achieving constant space complexity.
*/



