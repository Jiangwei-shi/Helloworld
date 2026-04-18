package LeetCode;

public class LeetCode374 {
    static int pickNumber = 6;
    public static int guess(int n){
        return Integer.compare(pickNumber, n);
    }
    public static int guessNumber(int n) {
        return helper(n, 1, n);
    }
    public static int helper(int n, int min,int max){
        int guessNumber = min +(max-min)/2;
        int result = guess(guessNumber);
        if(result == 0){
            return guessNumber;
        }else if(result == -1){
            return helper(n,min,guessNumber-1);
        }else {
            return helper(n,guessNumber+1,max);
        }
    }
    public static void main(String[] args) {
        int n = 10;
        System.out.println(guessNumber(n));
    }
}

