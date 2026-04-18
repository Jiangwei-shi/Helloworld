package LeetCode;

import java.util.Arrays;

public class LeetCode198 {
    public static int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int[] dp = new int[nums.length];
        dp[nums.length-1] = nums[nums.length-1];
        dp[nums.length-2] = nums[nums.length-2];
        int index = nums.length-3;
        while (index>=0){
            int max = 0;
            int cur;
            for (int i = index+2; i <dp.length ; i++) {
                cur = dp[i];
                max = Math.max(max,cur);
            }
            dp[index] = nums[index]+max;
            index--;
        }
        Arrays.sort(dp);
        return dp[dp.length-1];
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2,1,1,2};
        System.out.println(rob(nums));
    }
}

