package LeetCode;

import java.util.Arrays;

public class LeetCode1877 {
    public static int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int length = nums.length/2;
        int max = 0;
        for (int i = 0; i <length ; i++) {
            int sum = nums[i]+nums[nums.length-1-i];
            max = Math.max(max,sum);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{3,5,4,2,4,6};
        System.out.println(minPairSum(nums));
    }
}

