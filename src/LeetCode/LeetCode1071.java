package LeetCode;

public class LeetCode1071 {
    public static int gcd(int a,int b){
        while (a!=0 && b!=0){
            if(a>=b){
                a = a-b;
                gcd(a,b);
            }
            else {
                b = b-a;
                gcd(a,b);
            }
        }
        if(a==0){
            return b;
        }
        else {
            return a;
        }
    }
    public static String gcdOfStrings(String str1, String str2) {
        if(!(str1 + str2).equals(str2 + str1)){
            return "";
        }
        return str1.substring(0,gcd(str1.length(),str2.length()));
    }
    public static void main(String[] args) {
        String string1 = "ABCABC";
        String string2 = "ABC";
        System.out.println(gcdOfStrings(string1,string2));
    }
}

