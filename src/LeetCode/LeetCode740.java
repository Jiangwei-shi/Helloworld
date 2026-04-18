package LeetCode;

import java.util.Arrays;
import java.util.HashMap;

public class LeetCode740 {
    public static int deleteAndEarn(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int[] list = new int[map.size()];
        int k=0;
        for (int number:map.keySet()){
            list[k] = number;
            k++;
        }
        Arrays.sort(list);
        int[] result = new int[list.length];
        result[result.length-1] = list[list.length-1]*map.get(list[list.length-1]);

        for (int i = list.length-2; i >=0 ; i--) {
            int cur;
            int max = 0;
            if(list[i+1]-list[i]==1){
                for (int j = i+2; j <list.length ; j++) {
                    cur = result[j];
                    max = Math.max(max,cur);
                }
            }else {
                for (int j = i+1; j <list.length ; j++) {
                    cur = result[j];
                    max = Math.max(max,cur);
                }
            }
            result[i] = max+ list[i]*map.get(list[i]);
        }
        Arrays.sort(result);
        return result[result.length-1];
    }
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,15,16,17,18};
        System.out.println(deleteAndEarn(nums));
    }
}

