package LeetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LeetCode2215 {
    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();
        for (int n : nums1) {
            map1.put(n,map1.getOrDefault(n,0)+1);
        }
        for (int n : nums2) {
            map2.put(n,map2.getOrDefault(n,0)+1);
        }
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        for (int i:nums1){
            if(!map2.containsKey(i) && !list1.contains(i)){
                list1.add(i);
            }
        }

        for (int i:nums2){
            if(!map1.containsKey(i) && !list2.contains(i)){
                list2.add(i);
            }
        }
        List<List<Integer>> result  = new ArrayList<>();
        result.add(list1);
        result.add(list2);
        return result;
    }
    public static void main(String[] args) {
        int[] nums1 = new int[]{1,2,3};
        int[] nums2 = new int[]{2,4,6};
        System.out.println(findDifference(nums1,nums2));
    }
}

