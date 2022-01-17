/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode current = root;
        TreeNode parent = null;
        
        while(current != null && current.val != key) {
            parent = current;
            current = key < current.val ? current.left : current.right;
        }
        
        if(current == null) return root;
        
        // case1: leaf node
        if(current.left == null && current.right == null) {
            if(current == root) {
                root = null;
                return root;
            }
            
            if(current.val < parent.val) {
                parent.left = null;
                return root;
            }
            
            if(current.val > parent.val) {
                parent.right = null;
                return root;
            }
        }
        // case2: one child node
        else if(current.left == null) {
            if(current == root) {
                root = current.right;
                return root;
            }
            
            if(current.val < parent.val) {
                parent.left = current.right;
                return root;
            }
            
            if(current.val > parent.val) {
                parent.right = current.right;
                return root;
            }
        }
        else if(current.right == null) {
            if(current == root) {
                root = current.left;
                return root;
            }
            
            if(current.val < parent.val) {
                parent.left = current.left;
                return root;
            }
            
            if(current.val > parent.val) {
                parent.right = current.left;
                return root;
            }
        }
        // case3: two child node
        else {
            TreeNode leftmost = current.right;
            while(leftmost.left != null) {
                leftmost = leftmost.left;
            }
            
            deleteNode(root, leftmost.val);
            current.val = leftmost.val;
            return root;
        }
        
        return root;
    }
}