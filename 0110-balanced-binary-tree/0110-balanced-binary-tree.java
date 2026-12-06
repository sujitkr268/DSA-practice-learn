class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    public int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        if (left == -1) {
            return -1;
        }

        int right = height(root.right);
        if (right == -1) {
            return -1;
        }

        int diff = Math.abs(left - right);

        if (diff > 1) {
            return -1;
        }

        return 1 + Math.max(left, right);
    }
}