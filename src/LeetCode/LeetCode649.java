package LeetCode;

import java.util.LinkedList;
import java.util.Queue;

public class LeetCode649 {
    public static String predictPartyVictory(String senate) {
        char[] chars = senate.toCharArray();
        Queue<Character> queue = new LinkedList<>();
        for (char c : chars) {
            queue.add(c);
        }
        int NumberofR = 0;
        int NumberofD = 0;
        while (queue.contains('R')&&queue.contains('D')){
            char cur = queue.poll();
            if( cur == 'R'){
                if(NumberofD == 0){
                    NumberofR +=1;
                    queue.offer('R');
                }else {
                    NumberofD -=1;
                }
            }else {
                if(NumberofR == 0){
                    NumberofD +=1;
                    queue.offer('D');
                }else {
                    NumberofR -=1;
                }
            }
        }
        if (queue.poll() == 'R') {
            return "Radiant";
        }
        return "Dire";
    }

    public static void main(String[] args) {
        String senate = "DRRDRDRDRDDRDRDR";
        System.out.println(predictPartyVictory(senate));
    }
}

