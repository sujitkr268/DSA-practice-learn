class Solution {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true; // Fixed: added 'n' to return
        } else {
            return helper(root.left, root.right); // Fixed: added 'return' and ';'
        }
    }

    boolean helper(TreeNode r1, TreeNode r2) {
        if (r1 == null && r2 == null) {
            return true;
        } else if (r1 == null || r2 == null) { // Fixed: changed '=' to '=='
            return false;
        } else 
        { 
            if (r1.val != r2.val) return false;
            boolean outerMirror = helper(r1.left, r2.right);
            if (!outerMirror) return false;
            boolean innerMirror = helper(r1.right, r2.left);
            if (!innerMirror) return false;
            return true;
        }
    }
}
