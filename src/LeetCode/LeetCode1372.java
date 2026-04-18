package LeetCode;

public class LeetCode1372 {
    static int max=0; // to store max
    public static int longestZigZag(TreeNode root) {
        if(root.left!=null){
            helper(root.left,true,1);
        }
        if(root.right!=null){
            helper(root.right,false,1);
        }
        return max;
    }

    public static void helper(TreeNode root,Boolean left,int val){
        if(root.left==null && root.right==null){
            //LEAF NODE return val
            max=Math.max(val,max);
            return;
        }
        if(left){
            //if arrived from left then right node should be included
            if(root.right!=null){
                helper(root.right,false,val+1);  //+1 node as right node is present
            }else{
                max=Math.max(val,max);    //if right node not present compare the val to max
            }
            if(root.left!=null){
                helper(root.left,true,1);   // starting as 1st node as it has already arrived from left so going left would be starting a new chain

            }
        }else{

            if(root.right!=null){
                helper(root.right,false,1);
            }
            //if arrived from right then left node should be included
            if(root.left!=null){
                helper(root.left,true,val+1); //+1 node as right node is present

            }
            else{
                max=Math.max(val,max);    //if left node not present compare the val to max
            }

        }

    }

    public static void main(String[] args) {
        TreeNode node6 = new TreeNode(1);
        TreeNode node5 = new TreeNode(1);
        TreeNode node4 = new TreeNode(1,null,node6);
        TreeNode node3 = new TreeNode(1,node4,node5);
        TreeNode node2 = new TreeNode(1);
        TreeNode node1 = new TreeNode(1, null, node3);
        TreeNode root = new TreeNode(1, node1, node2);
        int result = longestZigZag(root);
        System.out.println(result);
    }
}

