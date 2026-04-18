package LeetCode;

import java.util.*;

public class LeetCode17 {
    public static List<String> letterCombinations(String digits) {
        HashMap<Integer,char[]> map = new HashMap<>();
        map.put(2,new char[]{'a','b','c'});
        map.put(3,new char[]{'d','e','f'});
        map.put(4,new char[]{'g','h','i'});
        map.put(5,new char[]{'j','k','l'});
        map.put(6,new char[]{'m','n','o'});
        map.put(7,new char[]{'p','q','r','s'});
        map.put(8,new char[]{'t','u','v'});
        map.put(9,new char[]{'w','x','y','z'});
        Queue<Integer> queue = new LinkedList<>();
        char[] chars = digits.toCharArray();
        for (char c: chars) {
            int number = Integer.parseInt(String.valueOf(c));
            queue.offer(number);
        }
        List<String> result = new ArrayList<>();
        if(!queue.isEmpty()){
            int firstLetter = queue.poll();
            for (char c: map.get(firstLetter)) {
                result.add(String.valueOf(c));
            }
        }


        while (!queue.isEmpty()){
            int cur = queue.poll();
            List<String> temp = new ArrayList<>();
            for (char c: map.get(cur)) {
                for (String s : result) {
                    String n = s+c;
                    temp.add(n);
                }
            }
            result.clear();
            result.addAll(temp);
        }
        return result;
    }

    public static void main(String[] args) {
        String digits = "23";
        System.out.println(letterCombinations(digits));
    }
}

