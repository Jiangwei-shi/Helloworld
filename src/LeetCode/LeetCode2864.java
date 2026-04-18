package LeetCode;

public class LeetCode2864 {
    public static String maximumOddBinaryNumber(String s) {
        int numberOfZero = 0;
        int numberOfOne = 0;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '0'){
                numberOfZero++;
            }else {
                numberOfOne++;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        while (numberOfOne!=1){
            stringBuilder.append(1);
            numberOfOne--;
        }
        while (numberOfZero!=0){
            stringBuilder.append(0);
            numberOfZero--;
        }
        stringBuilder.append(1);
        return stringBuilder.toString();
    }
    public static void main(String[] args) {
        String string = "0101";
        System.out.println(maximumOddBinaryNumber(string));
    }
}

