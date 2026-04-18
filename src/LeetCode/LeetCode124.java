package LeetCode;

public class LeetCode124 {
    static int max = Integer.MIN_VALUE;
    public static  int dfs(TreeNode root)
    {
        if(root == null){
            return 0;
        }
        int leftMax = Math.max(dfs(root.left),0);
        int rightMax = Math.max(dfs(root.right),0);
        max = Math.max(max,leftMax+rightMax+root.val);
        return Math.max(leftMax,rightMax)+root.val;
    }
    public static int maxPathSum(TreeNode root) {
        dfs(root);
        return max;
    }

    public static void main(String[] args) {
        Integer[] arr = {-10,9,20,null,null,15,7};
        TreeNode treeNode = TreeNode.buildTree(arr);
        System.out.println(maxPathSum(treeNode));
    }
}

