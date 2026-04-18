package LeetCode;

public class LeetCode606 {
    static StringBuilder result= new StringBuilder();
    public static void DFS(TreeNode root){
        if (root == null){
            return;
        }
        result.append(root.val);
        if(root.left!=null){
            result.append("(");
            DFS(root.left);
            result.append(")");
            if(root.right!=null){
                result.append("(");
                DFS(root.right);
                result.append(")");
            }
        }else {
            if(root.right!=null){
                result.append("(");
                result.append(")");
                result.append("(");
                DFS(root.right);
                result.append(")");
            }
        }
    }
    public static String tree2str(TreeNode root) {
        DFS(root);
        return result.toString();
    }

    public static void main(String[] args) {
        Integer[] root = new Integer[]{1,2,3,null,4};
        TreeNode treeNode = TreeNode.buildTree(root);
        System.out.println(tree2str(treeNode));
    }
}

