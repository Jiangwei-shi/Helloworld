package LeetCode;

import java.util.Arrays;

public class LeetCode1561 {
    public static int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int result = 0;
        for (int i = piles.length/3; i < piles.length; i=i+2) {
            result+=piles[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] piles = new int[]{2,4,1,2,7,8};
        System.out.println(maxCoins(piles));
    }
}

