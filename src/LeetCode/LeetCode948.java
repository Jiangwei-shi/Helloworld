package LeetCode;

import java.util.Arrays;

public class LeetCode948 {
    public static int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int s = 0;
        int maxi = 0;
        int l = 0, r = tokens.length - 1;

        while (l <= r) {
            if (power >= tokens[l]) {
                power -= tokens[l];
                s++;
                l++;
                maxi = Math.max(maxi, s);
            } else if (s > 0) {
                power += tokens[r];
                s--;
                r--;
            } else {
                break;
            }
        }

        return maxi;
    }
    public static void main(String[] args) {
        int[] tokens=new int[]{33,41,10,91,47,84,98,34,48,70};
        int power = 43;
        System.out.println(bagOfTokensScore(tokens,power));
    }
}

