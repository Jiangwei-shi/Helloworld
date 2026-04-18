package LeetCode;

import java.util.Arrays;

public class LeetCode2706 {
    public static int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        if(prices[0]+prices[1]>money){
            return money;
        }else {
            return money-prices[0]-prices[1];
        }
    }

    public static void main(String[] args) {
        int[] prices = new int[]{1,2,2};
        int money = 3;
        System.out.println(buyChoco(prices,money));
    }
}

