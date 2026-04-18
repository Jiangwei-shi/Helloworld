package LeetCode;

public class LeetCode334 {
    public static boolean increasingTriplet(int[] nums) {
        int smallest = Integer.MAX_VALUE;
        int secSmall = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=smallest){
                smallest=nums[i];
            }else {
                if(nums[i]<=secSmall){
                    secSmall=nums[i];
                }
                else {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{6,7,1,2};
        System.out.println(increasingTriplet(nums));
    }
}

