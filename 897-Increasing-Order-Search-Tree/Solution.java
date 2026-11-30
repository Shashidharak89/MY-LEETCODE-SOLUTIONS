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
    List<TreeNode> list = new ArrayList<>();

    public TreeNode increasingBST(TreeNode root) {
        inorder(root);
        TreeNode t = new TreeNode(list.get(0).val);
        TreeNode temp = t;
        for (int i = 1; i < list.size(); i++) {
            TreeNode curr = list.get(i);
            temp.right = new TreeNode(curr.val);
            temp = temp.right;
        }
        return t;
    }

    void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            list.add(root);
            inorder(root.right);
        }
    }

}