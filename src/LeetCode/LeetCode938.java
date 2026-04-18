package LeetCode;

import java.util.ArrayList;

public class LeetCode938 {
    public static void helpDFS(TreeNode root, ArrayList<Integer> arrayList){
        if (root == null){
            return;
        }
        arrayList.add(root.val);
        helpDFS(root.left,arrayList);
        helpDFS(root.right,arrayList);
    }
    public static int rangeSumBST(TreeNode root, int low, int high) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        helpDFS(root,arrayList);
        int result = 0;
        for (Integer integer : arrayList) {
            if (integer >= low && integer <= high) {
                result += integer;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Integer[] arr = new Integer[]{10,5,15,3,7,null,18};
        TreeNode root = TreeNode.buildTree(arr);
        int low = 7;
        int high = 15;
        System.out.println(rangeSumBST(root,low,high));
    }
}

