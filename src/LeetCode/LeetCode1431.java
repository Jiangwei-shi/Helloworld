package LeetCode;

import java.util.ArrayList;
import java.util.List;

public class LeetCode1431 {
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for (int candy : candies) {
            max = Math.max(max, candy);
        }
        List<Boolean> result = new ArrayList<>();
        for (int candy : candies){
            if(candy+extraCandies>=max){
                result.add(true);
            }
            else {
                result.add(false);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] candies = new int[]{2,3,5,1,3};
        int extraCandies = 3;
        List<Boolean> result = kidsWithCandies(candies,extraCandies);
        for (Boolean aBoolean : result) {
            System.out.println(aBoolean);
        }

    }
}

