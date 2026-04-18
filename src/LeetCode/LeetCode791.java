package LeetCode;

import java.util.HashMap;

public class LeetCode791 {
    public static String customSortString(String order, String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        System.out.println(map);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < order.length(); i++) {
            if (map.containsKey(order.charAt(i))){
                for (int j = map.get(order.charAt(i)); j >0 ; j--) {
                    stringBuilder.append(order.charAt(i));
                }
                map.remove(order.charAt(i));
            }
        }
        for(Character c :map.keySet()){
            for (int i = map.get(c); i >0 ; i--) {
                stringBuilder.append(c);
            }
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        String order = "bcafg";
        String s = "abcd";
        System.out.println(customSortString(order, s));
    }
}

