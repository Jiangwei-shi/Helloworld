package LeetCode;

import java.util.Stack;

public class LeetCode236 {
    public static boolean helper(TreeNode treeNode, TreeNode aim,Stack<TreeNode> stack){
        if (treeNode == null){
            return false;
        }

        if(treeNode==aim){
            stack.push(treeNode);
            return true;
        } else if (helper(treeNode.left,aim,stack) || helper(treeNode.right,aim,stack)) {
            stack.push(treeNode);
            return true;
        }
        else {
            return false;
        }
    }
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();
        helper(root,p,stack1);
        helper(root,q,stack2);
        TreeNode tmp,target = null;
        while (!stack1.isEmpty() && !stack2.isEmpty()) {
            tmp = stack1.pop();
            if (tmp == stack2.pop())
                target = tmp;
            else
                break;
        }
        return target;
    }

    public static void main(String[] args) {
        TreeNode node8 = new TreeNode(4);
        TreeNode node7 = new TreeNode(7);
        TreeNode node6 = new TreeNode(8);
        TreeNode node5 = new TreeNode(0);
        TreeNode node4 = new TreeNode(2,node7,node8);
        TreeNode node3 = new TreeNode(6);
        TreeNode node2 = new TreeNode(1,node5,node6);
        TreeNode node1 = new TreeNode(5, node3, node4);
        TreeNode root = new TreeNode(3, node1, node2);
        TreeNode result = lowestCommonAncestor(root,node1,node2);
        System.out.println(result.val);
    }
}

