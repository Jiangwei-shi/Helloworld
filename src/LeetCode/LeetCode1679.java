package LeetCode;


import java.util.Arrays;

public class LeetCode1679 {
    public static int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        int result = 0;
        while (left<right){
            if(nums[left]+nums[right]==k){
                left++;
                right--;
                result+=1;
            } else if (nums[left]+nums[right]>k) {
                right--;
            }else {
                left++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,4};
        int k = 5;
        System.out.println(maxOperations(nums,k));
    }
}

