package LeetCode;

import java.util.Arrays;
import java.util.HashSet;

public class LeetCode2540 {
    public static int getCommon(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        HashSet<Integer> set = new HashSet<>();
        for (int number2 : nums2) {
            set.add(number2);
        }
        for (int number1 : nums1) {
            if (set.contains(number1)){
                return number1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{1,2,3};
        int[] nums2 = new int[]{2,4};
        System.out.println(getCommon(nums1, nums2));
    }
}

