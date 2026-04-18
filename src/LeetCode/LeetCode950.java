package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class LeetCode950 {
    public static int[] deckRevealedIncreasing(int[] deck) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < deck.length; i++) {
            queue.add(i);
        }
        ArrayList<Integer> res = new ArrayList<>();
        while (!queue.isEmpty()) {
            res.add(queue.poll());
            if(!queue.isEmpty()){
                int next = queue.poll();
                queue.add(next);
            }
        }
        Arrays.sort(deck);
        int[] resArr = new int[deck.length];
        for (int i = 0; i < res.size() ; i++) {
            resArr[res.get(i)] = deck[i];
        }
        return resArr;
    }

    public static void main(String[] args) {
        int[] deck = new int[]{17,13,11,2,3,5,7};
        System.out.println(Arrays.toString(deckRevealedIncreasing(deck)));
    }
}

