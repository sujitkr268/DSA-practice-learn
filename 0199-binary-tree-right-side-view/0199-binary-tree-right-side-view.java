
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> l = new ArrayList<>();
        dfs(root, 0, l);
        return l;
    }

    public void dfs(TreeNode root, int level, List<Integer> l) {
        if (root == null) {
            return;
        }

        if (level == l.size()) {
            l.add(root.val);
        }

        dfs(root.right, level + 1, l);
        dfs(root.left, level + 1, l);
    }
}
