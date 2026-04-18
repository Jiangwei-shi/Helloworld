package LeetCode;

import java.util.*;

public class LeetCode310 {
    public static List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> result = new ArrayList<>();
        if(n == 1){
            result.add(0);
            return result;
        }
        List<Set<Integer>> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new HashSet<>());
        }
        for (int[] edge: edges) {
            list.get(edge[0]).add(edge[1]);
            list.get(edge[1]).add(edge[0]);
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).size()==1){
                queue.add(i);
            }
        }
        while (!queue.isEmpty()){
            result = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int cur = queue.poll();
                result.add(cur);
                for (int p : list.get(cur)) {
                    list.get(p).remove(cur);
                    if(list.get(p).size() ==1){
                        queue.add(p);
                    }
                }
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[][] edges = new int[][]{{3,0},{3,1},{3,2},{3,4},{5,4}};
        int n = 6;
        for (int number : findMinHeightTrees(n,edges)) {
            System.out.println(number);
        }
    }
}

