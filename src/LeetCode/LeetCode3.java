package LeetCode;
public class LeetCode3 {
    public static int lengthOfLongestSubstring(String s) {
        int point1 = 0;
        int point2 = 1;
        int count = 0;
        while(point2<s.length()){
            if(s.substring(point1,point2).contains(s.substring(point2,point2+1))){
                point1++;
            }else {
                point2++;
                count = Math.max(count,(point2-point1));
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String s="abcabcbb";
        int a = lengthOfLongestSubstring(s);
        System.out.println(a);
    }
}
