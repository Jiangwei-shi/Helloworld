package LeetCode;

public class LeetCode58 {
    public static int lengthOfLastWord(String s) {
        String[] arrays = s.split(" ");
        return arrays[arrays.length-1].length();
    }

    public static void main(String[] args) {
        String s = "Hello World";
        System.out.println(lengthOfLastWord(s));
    }
}

