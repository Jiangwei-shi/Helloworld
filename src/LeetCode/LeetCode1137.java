package LeetCode;

import java.util.Arrays;

public class LeetCode1137 {
    public static int tribonacci(int n) {
        int[] array = new int[n+1];
        if(n==0){
            return 0;
        }else if(n==1||n==2){
            return 1;
        }else {
            array[0]=0;
            array[1]=1;
            array[2]=1;
            for (int i = 3; i <n+1 ; i++) {
                array[i] = array[i-1]+array[i-2]+array[i-3];
            }
            System.out.println(Arrays.toString(array));
        }
        return array[n];
    }

    public static void main(String[] args) {
        int n = 25;
        System.out.println(tribonacci(n));
    }
}

