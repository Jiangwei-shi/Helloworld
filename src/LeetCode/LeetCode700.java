package LeetCode;

public class LeetCode700 {

    public static TreeNode searchBST(TreeNode root, int val) {
        if (root== null)
            return null;
        if (root.val== val)
            return root;
        return val< root.val ? searchBST(root.left, val) : searchBST(root.right, val);
    }
    public static void main(String[] args) {
        Integer[] arr = {4,2,7,1,3};
        TreeNode root = TreeNode.buildTree(arr);
        int val = 2;
        TreeNode result = searchBST(root,val);
        System.out.println(result.val);
    }
}

