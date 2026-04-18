package LeetCode;

import java.util.Arrays;

public class LeetCode1464 {
    public static int maxProduct(int[] nums) {
        Arrays.sort(nums);
        return (nums[nums.length-1]-1)*(nums[nums.length-2]-1);
    }

    public static void main(String[] args) {
        int[] nums = new int[]{3,4,5,2};
        System.out.println(maxProduct(nums));
    }
}

