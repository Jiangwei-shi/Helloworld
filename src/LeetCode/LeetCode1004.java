package LeetCode;

public class LeetCode1004 {
    public static int longestOnes(int[] nums, int k) {
        int count = 0;
        int left = 0;
        int right = 0;
        int result = 0;
        if(nums[left]==1){
            result = 1;
        }else {
            count++;
        }
        int max = result;
        while(right<nums.length-1) {
            if (count<=k) {
                right++;
                if(nums[right]==1){
                    result++;
                    max=Integer.max(max,result);
                }
                else {
                    count++;
                }
            }else {
                if(nums[left]==1){
                    result--;
                }
                else {
                    count--;
                }
                left++;
            }

        }
        if(max+k>nums.length){
            return nums.length;
        }
        else {
            return max+k;
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        int k = 3;
        System.out.println(longestOnes(nums,k));
    }
}

