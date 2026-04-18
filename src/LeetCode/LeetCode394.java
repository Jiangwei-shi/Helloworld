package LeetCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class LeetCode394 {
    public static String decodeString(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=']'){
                stack.push(s.charAt(i));
            }else {
                StringBuilder tempStringBuilder = new StringBuilder();
                while (stack.peek()!='['){
                    tempStringBuilder.append(stack.pop());
                }
                tempStringBuilder.reverse();
                stack.pop();
                int number = Character.getNumericValue(stack.pop());
                int bit = 1;
                while (!stack.empty()&&Character.isDigit(stack.peek())){
                    number = number+Character.getNumericValue(stack.pop())*(int)Math.pow(10,bit);
                    bit++;
                }
            StringBuilder stringBuilder = new StringBuilder();
            for(int j=0;j<number;j++){
                stringBuilder.append(tempStringBuilder);
            }
            for(int k=0;k<stringBuilder.length();k++){
                stack.push(stringBuilder.charAt(k));
            }
            }
        }
        List<Character> list = new ArrayList<>(stack);
        StringBuilder result = new StringBuilder();
        for(char c:list){
            result.append(c);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String s = "100[leetcode]";
        System.out.println(decodeString(s));
    }
}

