package LeetCode;

import java.util.Stack;

public class LeetCode1614 {
    public static int maxDepth(String s) {
        Stack<Character> stack = new Stack<>();
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '('){
                stack.push(s.charAt(i));
                result = Math.max(result,stack.size());
            }
            if (s.charAt(i) == ')'){
                stack.pop();
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String s = "(1+(2*3)+((8)/4))+1";
        System.out.println(maxDepth(s));
    }
}

