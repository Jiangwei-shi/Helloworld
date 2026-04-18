package LeetCode;

public class LeetCode1688 {
    public static int numberOfMatches(int n) {
        int result = 0;
        while (n!=1){
            result+=n/2;
            if(n%2==1){
                n = n/2+1;
            }else {
                n = n/2;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 14;
        System.out.println(numberOfMatches(n));
    }
}

