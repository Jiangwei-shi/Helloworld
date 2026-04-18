package LeetCode;

public class LeetCode443 {
    public static int compress(char[] chars) {
        StringBuilder string = new StringBuilder();
        int number = 1;
        for(int i=0;i<chars.length;i++){
            if(i!=chars.length-1&&chars[i] == chars[i+1]){
                number++;
            }
            else {
                if(number==1){
                    string.append(chars[i]);
                }
                else {
                    string.append(chars[i]);
                    string.append(number);
                    number=1;
                }
            }
        }
        for(int i=0;i<string.length();i++){
            chars[i]=string.charAt(i);
        }
        return string.length();
    }
    public static void main(String[] args) {
        char[] chars = new char[]{'a','b','b','b','b','b','b','b','b','b','b','b','b'};
        System.out.println(compress(chars));
    }
}

