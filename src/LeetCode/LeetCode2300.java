package LeetCode;

import java.util.Arrays;

public class LeetCode2300 {
    public static int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int[] result = new int[spells.length];
        for (int i = 0;i<spells.length;i++) {
            long target = (success + spells[i] - 1) / spells[i];
            int left = 0;
            int right = potions.length - 1;
            while (left < right) {
                int mid = (right + left) / 2;
                if (potions[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            if(potions[right] < target) right++;
            result[i] = potions.length - right;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] spells = new int[]{3,1,2};
        int[] potions = new int[]{8,5,8};
        long success = 16;
        System.out.println(Arrays.toString(successfulPairs(spells, potions, success)));
    }
}

