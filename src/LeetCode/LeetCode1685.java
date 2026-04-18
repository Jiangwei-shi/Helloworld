package LeetCode;

import java.util.Arrays;

public class LeetCode1685 {
    public static int[] getSumAbsoluteDifferences(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0;
        int right = 0;
        for (int i = 0; i < nums.length; i++) {
            left = left + nums[i];
            result[i] = (i+1)*nums[i]-left;
        }
        for (int i = nums.length-1; i >=0 ; i--) {
            right = right + nums[i];
            result[i] = result[i] + right - (nums.length-i)*nums[i];
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{2,3,5};
        System.out.println(Arrays.toString(getSumAbsoluteDifferences(nums)));
    }
}

