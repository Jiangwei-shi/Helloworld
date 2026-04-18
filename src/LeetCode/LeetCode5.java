package LeetCode;

public class LeetCode5 {
    public static String longestPalindrome(String s) {
        int length = s.length();
        if (length == 1) {
            return s;
        }
        int Max = 0;
        int start = 0;
        int end = 0;
        for (int i = 0; i < length - 1; i++) {
            int len1 = longestSubString(s, i, i);
            int len2 = longestSubString(s, i, i + 1);
            int Cur = Math.max(len1, len2);
            if (Cur > Max) {
                Max = Cur;
                if (Max % 2 == 0) {
                    start = i - Max / 2 + 1;
                    end = i + Max / 2;
                } else {
                    start = i - Max / 2;
                    end = i + Max / 2;
                }
            }
        }
        return s.substring(start, end + 1);
    }
    public static int longestSubString(String s, int left, int right){
        int result= 0;
        while(left>=0&& right<s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
            result = right-left+1;
        }
        return result;
    }

    public static void main(String[] args) {
        String s = "babad";
        String result= longestPalindrome(s);
        System.out.println(result);
    }
}

