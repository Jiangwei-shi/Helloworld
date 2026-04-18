package LeetCode;

import java.util.Stack;

public class LeetCode1249 {
    public static String minRemoveToMakeValid(String s) {
        Stack<Character> stack1 = new Stack<>();
        StringBuilder stringBuilder1 = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)!='(' && s.charAt(i) != ')'){
                stringBuilder1.append(s.charAt(i));
            } else if (s.charAt(i) == ')') {
                if(!stack1.empty()){
                    stack1.pop();
                    stringBuilder1.append(')');
                }
            } else {
                stack1.push('(');
                stringBuilder1.append('(');
            }
        }
        Stack<Character> stack2 = new Stack<>();
        StringBuilder stringBuilder2 = new StringBuilder();
        for (int i = stringBuilder1.length()-1; i >=0 ; i--) {
            if(stringBuilder1.charAt(i)!='(' && stringBuilder1.charAt(i) != ')'){
                stringBuilder2.append(stringBuilder1.charAt(i));
            } else if (stringBuilder1.charAt(i) == '(') {
                if(!stack2.empty()){
                    stack2.pop();
                    stringBuilder2.append('(');
                }
            } else {
                stack2.push(')');
                stringBuilder2.append(')');
            }
        }
        return stringBuilder2.reverse().toString();
    }

    public static void main(String[] args) {
        String s = "())()(((";
        System.out.println(minRemoveToMakeValid(s));
    }
}

