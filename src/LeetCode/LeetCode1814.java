package LeetCode;

import java.util.HashMap;
import java.util.Stack;

public class LeetCode1814 {
    public static int rev(int n){
        int temp = n;
        Stack<Integer> stack = new Stack<>();
        while (temp!=0){
            int number = temp%10;
            temp = temp/10;
            stack.push(number);
        }
        int bit = 1;
        int result = 0;
        while (!stack.empty()){
            result+=stack.pop()*bit;
            bit*=10;
        }
        return result;
    }
    public static int countNicePairs(int[] nums) {
        long result=0;
        int mod = 1000000007;
        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i]-rev(nums[i]);
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int n:nums) {
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for (int n:map.values()) {
            if(n>=2){
                result += ((long)(1+n-1)*(n-1)/2)% mod;
            }
        }
        return (int) result%(mod);
    }


    public static void main(String[] args) {
        int[] nums = new int[]{13,10,35,24,76};
        System.out.println(countNicePairs(nums));
    }
}

