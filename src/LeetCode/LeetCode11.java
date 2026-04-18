package LeetCode;

public class LeetCode11 {
    public static int maxArea(int[] height) {
        int result = 0;
        int left = 0;
        int right = height.length-1;
        while(left<right){
            int high = Integer.min(height[left],height[right]);
            int width = right-left;
            int water = high*width;
            result = Integer.max(water,result);
            if(height[right]>=height[left]){
                left++;
            }
            else {
                right--;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{2,3,4,5,18,17,6};
        System.out.println(maxArea(nums));
    }
}
