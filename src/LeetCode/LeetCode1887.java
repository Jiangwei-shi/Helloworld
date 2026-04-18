package LeetCode;

import java.util.Arrays;

public class LeetCode1887 {
    public static int reductionOperations(int[] nums) {
        Arrays.sort(nums);
        int times = 0;
        int result = 0;
        for (int i = 1; i < nums.length; i++) {
            if(nums[i]!=nums[i-1]){
                times++;
            }
            result +=times;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{5,1,3};
        System.out.println(reductionOperations(nums));
    }
}

