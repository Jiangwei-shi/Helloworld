package LeetCode;

public class LeetCode1448 {
    static int result=0;
    static void helper(TreeNode root, int max){
        if(root==null){
            return;
        }
        if(root.val>=max){
            result++;
        }
        max = Math.max(max, root.val);
        helper(root.left,max);
        helper(root.right,max);
    }

    public static int goodNodes(TreeNode root) {
        helper(root,root.val);
        return result;
    }

    public static void main(String[] args) {
        TreeNode node5 = new TreeNode(5);
        TreeNode node4 = new TreeNode(1);
        TreeNode node3 = new TreeNode(3);
        TreeNode node2 = new TreeNode(4,node4,node5);
        TreeNode node1 = new TreeNode(2, node3, null);
        TreeNode root = new TreeNode(3, node1, node2);
        int result = goodNodes(root);
        System.out.println(result);
    }
}

