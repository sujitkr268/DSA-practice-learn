class Solution {
    int diamter=0;
    public int height(TreeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        else
        {
         int left=height(root.left);
         int right=height(root.right);
         diamter=Math.max(diamter,right+left);
         return 1+Math.max(left,right);
        }
    }
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diamter;
    }
}