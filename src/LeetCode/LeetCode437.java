package LeetCode;

import java.util.ArrayList;

public class LeetCode437 {
    public static int pathSum(TreeNode root, int targetSum) {
        return solve(root, targetSum, new ArrayList<>(), 0);
    }

    private static int solve(TreeNode root, int targetSum, ArrayList<TreeNode> path, long currentSum) {
        if (root == null) {
            return 0;
        }

        path.add(root);
        currentSum += root.val;

        int count = 0;
        long sum = 0;

        for (int i = path.size() - 1; i >= 0; i--) {
            sum += path.get(i).val;
            if (sum == targetSum) {
                count++;
            }
        }

        count += solve(root.left, targetSum, path, currentSum);
        count += solve(root.right, targetSum, path, currentSum);

        // Backtrack: Remove the current node from the path and subtract its value from currentSum
        path.remove(path.size() - 1);

        return count;
    }

    public static void main(String[] args) {
        TreeNode node8 = new TreeNode(1);
        TreeNode node7 = new TreeNode(-2);
        TreeNode node6 = new TreeNode(3);
        TreeNode node5 = new TreeNode(11);
        TreeNode node4 = new TreeNode(2,null,node8);
        TreeNode node3 = new TreeNode(3,node6,node7);
        TreeNode node2 = new TreeNode(-3,null,node5);
        TreeNode node1 = new TreeNode(5, node3, node4);
        TreeNode root = new TreeNode(10, node1, node2);
        int result = pathSum(root,8);
        System.out.println(result);
    }
}

