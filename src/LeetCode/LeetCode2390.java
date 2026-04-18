package LeetCode;

import java.util.ArrayList;
import java.util.Stack;

public class LeetCode2390 {
    public static String removeStars(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i=0;i<s.length();i++){
            if(s.charAt(i)!='*'){
                stack.push(s.charAt(i));
            }
            else{
                stack.pop();
            }

        }
        ArrayList<Character> result =  new ArrayList<>(stack);
        StringBuilder a = new StringBuilder();
        for (int i = 0; i < result.size(); i++) {
            a.append(result.get(i));
        }

        return a.toString();
    }
    public static void main(String[] args) {
        String s = "leet**cod*e";
        System.out.println(removeStars(s));
    }
}

