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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>(k);
        findKthSmallestInBST(root, k, list);
        return list.get(k - 1);
    }
    
    public void findKthSmallestInBST(TreeNode root, int k, List<Integer> list) {
        if(list.size() == k || root == null)
            return;
        
        
        findKthSmallestInBST(root.left, k, list);
        list.add(root.val);
        findKthSmallestInBST(root.right, k, list);
        
    }
    
    
}