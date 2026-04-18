package LeetCode;

import java.util.HashMap;

public class LeetCode1897 {
    public static boolean makeEqual(String[] words) {
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                map.put(words[i].charAt(j),map.getOrDefault(words[i].charAt(j),0)+1);
            }
        }
        for(int c:map.values()){
            if (c% words.length!=0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] words = new String[]{"ab","a"};
        System.out.println(makeEqual(words));
    }
}

