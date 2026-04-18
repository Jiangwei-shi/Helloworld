package LeetCode;

import java.util.ArrayList;

public class LeetCode345 {
    public static String reverseVowels(String s) {
        char[] chars = s.toCharArray();
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < chars.length; i++) {
            if(chars[i]=='a'||chars[i]=='e'||chars[i]=='i'||chars[i]=='o'||chars[i]=='u'||chars[i]=='A'||chars[i]=='E'||chars[i]=='I'||chars[i]=='O'||chars[i]=='U'){
                arrayList.add(i);
            }
        }
        int i = 0;
        int j = arrayList.size()-1;
        while (j>i){
            char temp = chars[arrayList.get(i)];
            chars[arrayList.get(i)] = chars[arrayList.get(j)];
            chars[arrayList.get(j)] = temp;
            j--;
            i++;
        }
        StringBuilder result= new StringBuilder();
        for (char aChar : chars) {
            result.append(aChar);
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String s = "leetcode";
        System.out.println(reverseVowels(s));
    }
}

