package LeetCode;

import java.util.ArrayList;
import java.util.List;

public class LeetCode94 {
    static List<Integer> result= new ArrayList<>();
    public static void DFS(TreeNode root){
        if(root == null){
            return;
        }
        if(root.left!=null){
            DFS(root.left);
        }
        result.add(root.val);
        if(root.right!=null){
            DFS(root.right);
        }
    }
    public static List<Integer> inorderTraversal(TreeNode root) {
        DFS(root);
        return result;
    }
    public static void main(String[] args) {
        Integer[] root = new Integer[]{1};
        TreeNode treeNode = TreeNode.buildTree(root);
        System.out.println(inorderTraversal(treeNode));
    }
}

