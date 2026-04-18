package LeetCode;

public class LeetCode724 {
    public static int pivotIndex(int[] nums) {
        int pivotIndex = 0;
        while (pivotIndex<nums.length){
            int left = 0;
            int right = 0;
            for (int i = 0; i < pivotIndex; i++) {
                left+=nums[i];
            }
            for(int i=pivotIndex+1;i<nums.length;i++){
                right +=nums[i];
            }
            if (left==right){
                return  pivotIndex;
            }
            pivotIndex++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{-5,1,5,0,-7};
        System.out.println(pivotIndex(nums));
    }
}

