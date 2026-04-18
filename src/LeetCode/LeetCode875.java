package LeetCode;

import java.util.Arrays;

public class LeetCode875 {
    public static int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);

        int left = 1;
        int right = piles[piles.length - 1];

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long times = 0; // using long to prevent integer overflow

            for (int pile : piles) {
                times += (pile + mid - 1) / mid;
            }

            if (times > h) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] piles = new int[]{3,6,7,11};
        int h = 8;
        System.out.println(minEatingSpeed(piles,h));
    }
}

