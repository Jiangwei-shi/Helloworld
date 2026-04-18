package LeetCode;

public class LeetCode1716 {
    public static int totalMoney(int n) {
        int week = n/7;
        int result=((week-1)*7+28+28)*week/2;
        for (int i = 0; i < n%7; i++) {
            result+=week+1+i;
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 20;
        System.out.println(totalMoney(n));
    }
}

