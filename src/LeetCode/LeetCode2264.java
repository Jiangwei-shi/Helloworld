package LeetCode;

public class LeetCode2264 {
    public static String largestGoodInteger(String num) {
        String result = "";
        for (int i = 0; i < num.length()-2; i++) {
            if(num.charAt(i)==num.charAt(i+1)&&num.charAt(i)==num.charAt(i+2)){
                if (result.isEmpty()){
                    result = num.substring(i,i+3);
                }
                else {
                    if((num.charAt(i)>result.charAt(0))){
                        result = num.substring(i,i+3);
                    }
                }

            }
        }
        return result;
    }

    public static void main(String[] args) {
        String num = "42352338";
        System.out.println(largestGoodInteger(num));
    }
}

