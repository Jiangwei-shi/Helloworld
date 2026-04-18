package LeetCode;

public class LeetCode2385 {
    public static int amountOfTime(TreeNode root, int start) {

        return start;
    }

    public static void main(String[] args) {
        Integer[] integer = new Integer[]{1,5,3,null,4,10,6,9,2};
        TreeNode treeNode = TreeNode.buildTree(integer);
        int start = 3;
        System.out.println(amountOfTime(treeNode, start) );
    }
}

