package LeetCode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LeetCode199 {
    public static void helper(TreeNode root,List<Integer> list,int level){
        if(root == null){
            return;
        }
        if(list.size()<level){
            list.add(root.val);
        }
        helper(root.right,list,level+1);
        helper(root.left,list,level+1);

    }
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        helper(root,result,1);
        return result;
    }

    public static List<Integer> BFS(TreeNode root){
        List<Integer> result = new ArrayList<>();
        if (root == null){
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();

                // 濡傛灉鏄綋鍓嶅眰鐨勬渶鍚庝竴涓妭鐐癸紝鍔犲叆缁撴灉鍒楄〃
                if (i == levelSize - 1) {
                    result.add(currentNode.val);
                }

                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }

                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Integer[] arr = {1,2,3,null,5,null,4};
        TreeNode root = TreeNode.buildTree(arr);
        List<Integer> result = BFS(root);
        System.out.println(result);
    }
}

