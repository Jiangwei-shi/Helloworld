package LeetCode;

public class LeetCode1456 {
    public static int maxVowels(String s, int k) {
        String start = s.substring(0,k);
        int result = maxVowels(start);
        int max = result;
        int i =k;
        while (i<s.length()){
            if(maxVowels(s.charAt(i))){
                result++;
            }
            if(maxVowels(s.charAt(i-k))){
                result--;
            }
            max = Integer.max(max,result);
            i++;
        }
        return max;
    }
    public static int maxVowels(String s) {
        int result = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                result++;
            }
        }
        return result;
    }
    public static boolean maxVowels(char c) {

        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
            return true;
        }
        return false;
    }


    public static void main(String[] args) {
        String string = "ibpbhixfiouhdljnjfflpapptrxgcomvnb";
        int k = 33;
        System.out.println(maxVowels(string,k));
    }
}

