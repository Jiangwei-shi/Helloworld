package LeetCode;

public class LeetCode1493 {
    public static int longestSubarray(int[] nums) {
        int count = 0;
        int left = 0;
        int right =0;
        int temp=0;
        if(nums[right]==1){
            temp = 1;
        }else {
            count++;
        }
        int max = temp;
        while(right<nums.length){
            if(count<=1){
                if(right==nums.length-1){
                    if(count==0){
                        return max-1;
                    }
                    return max;
                }
                else {
                    right++;
                    if(nums[right]==0){
                        count++;
                    }else {
                        temp++;
                        max = Integer.max(max,temp);
                    }
                }
            }else {
                if(nums[left]==0){
                    count--;
                }else {
                    temp--;
                }
                left++;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1,1,1};
        System.out.println(longestSubarray(nums));
    }
}

