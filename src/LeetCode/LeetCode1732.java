package LeetCode;

public class LeetCode1732 {
    public static int largestAltitude(int[] gain) {
        int result = 0;
        int temp = 0;
        for (int j : gain) {
            temp += j;
            result = Math.max(result, temp);
        }
        return  result;
    }
    public static void main(String[] args) {
        int[] gain = new int[]{-5,1,5,0,-7};
        System.out.println(largestAltitude(gain));
    }
}

