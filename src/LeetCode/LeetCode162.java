package LeetCode;

public class LeetCode162 {
    public static int findPeakElement(int[] nums) {
        if(nums.length==1){
            return 0;
        } else if (nums.length == 2) {
            if(nums[0]>=nums[1]){
                return 0;
            }
            else return 1;
        }
        int start = 0;
        int end = nums.length-1;
        int mid = (end-start)/2;
        if(nums[mid]<=nums[mid+1]){
            while ((mid+1)<nums.length && nums[mid]<nums[mid+1]){
                mid = mid+1;
            }
            return mid;
        }else if(nums[mid]<=nums[mid-1]){
            while ((mid-1)>=0 && nums[mid]<nums[mid-1]){
                mid = mid-1;
            }
            return mid;
        }else {
            return mid;
        }

    }

    public static void main(String[] args) {
        int[] nums = new int[]{1,2,1};
        System.out.println(findPeakElement(nums));
    }
}

