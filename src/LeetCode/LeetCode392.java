package LeetCode;

import java.util.Objects;

public class LeetCode392 {
    public static boolean isSubsequence(String s, String t) {
        int point1 = 0;
        int point2 = 0;
        if(Objects.equals(s, "")){
            return true;
        }
        while (point1<s.length()){
            if(point2 == t.length()){
                return false;
            }
            if(s.charAt(point1)!=t.charAt(point2)){
                point2++;
            }else {
                point1++;
                point2++;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String string1 = "axc";
        String string2 = "ahbgdc";
        System.out.println(isSubsequence(string1,string2));
    }
}

