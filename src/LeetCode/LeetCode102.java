package LeetCode;

import java.util.*;

public class LeetCode102 {
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        if (root == null){
            return result;
        }
        queue.offer(root);
        while (!queue.isEmpty()){
            int size = queue.size();
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode temp = queue.poll();
                list.add(temp.val);
                if (temp.left!=null){
                    queue.add(temp.left);
                }
                if (temp.right!=null){
                    queue.add(temp.right);
                }
            }
            result.add(list);
        }
        return result;
    }
    public static void main(String[] args) {
        Integer[] root = new Integer[]{};
        TreeNode treeNode = TreeNode.buildTree(root);
        List<List<Integer>> result = levelOrder(treeNode);
        for (List<Integer> list : result) {
            System.out.println(list);
        }

    }
}

