package LeetCode;

public class LeetCode1544 {
    private static boolean isGood(String s){
        for (int i = 1; i < s.length(); i++) {
            int diff = s.charAt(i)-s.charAt(i-1);
            if(Math.abs(diff) == 32){
                return false;
            }
        }
        return true;
    }
    public static String makeGood(String s) {
        while (!isGood(s)){
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                if(i == s.length()-1){
                    stringBuilder.append(s.charAt(i));
                    break;
                }
                int diff = s.charAt(i+1)-s.charAt(i);
                if(Math.abs(diff) != 32){
                    stringBuilder.append(s.charAt(i));

                }else {
                    i++;
                }
            }
            s = stringBuilder.toString();
        }
        return s;
    }

    public static void main(String[] args) {
        String s = "RLlr";
        System.out.println(makeGood(s));
    }
}

