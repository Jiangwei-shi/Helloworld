package LeetCode;

import java.util.HashMap;

public class LeetCode1287 {
    public static int findSpecialInteger(int[] arr) {
        int result=0;
        int aim  = arr.length/4;
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for (int key:map.keySet()) {
            if(map.get(key)>aim){
                result = key;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1,2,2,6,6,6,6,7,10};
        System.out.println(findSpecialInteger(arr));
    }
}

