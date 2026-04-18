package LeetCode;

public class LeetCode104 {
    static int result=0;
    public static void help(TreeNode root,int depth) {
        if(root==null){
            result = Math.max(result,depth);
            return;
        }else {
            depth++;
        }

        help(root.left,depth);
        help(root.right,depth);
    }

    public static int maxDepth(TreeNode root) {
        help(root,0);
        return result;
    }

    public static void main(String[] args) {
        TreeNode node1 = new TreeNode(2);
        TreeNode root = new TreeNode(1, null, node1);
        int result = maxDepth(root);
        System.out.println(result);
    }
}

