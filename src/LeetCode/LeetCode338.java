package LeetCode;

import java.util.Arrays;

public class LeetCode338 {
    public static int help(int n){
        String string = Integer.toBinaryString(n);
        int result = 0;
        for (int i = 0; i < string.length(); i++) {
            if(string.charAt(i)=='1'){
                result++;
            }
        }
        return result;
    }
    public static int[] countBits(int n) {
        int[] result = new int[n+1];
        for (int i = 0; i < n+1; i++) {
            result[i] = help(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println(Arrays.toString(countBits(n)));
    }
}

