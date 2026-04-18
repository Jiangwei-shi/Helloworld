package LeetCode;

import java.util.Arrays;

public class LeetCode283 {
    public static void moveZeroes(int[] nums) {
        int point1=0;
        int point2=1;
        while (point1<nums.length&&point2<nums.length){
            if(nums[point1] == 0){
                while (point2<nums.length  &&  nums[point2] == 0){
                    point2++;
                }
                if(point2==nums.length){
                    break;
                }
                nums[point1] = nums[point2];
                nums[point2] = 0;
            }else {
                point1++;
                point2 = Math.max(point2,point1);
            }
        }
    }
    public static void main(String[] args) {
        int[] nums = new int[]{4,2,4,0,0,3,0,5,1,0};
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}

