package LeetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LeetCode2352 {
    public static int equalPairs(int[][] grid) {
        HashMap<List<Integer>, Integer> map = new HashMap<>();
        for (int i = 0; i < grid.length; i++) {
            List<Integer> list = new ArrayList<>();
            for (int[] ints : grid) {
                list.add(ints[i]);
            }
            map.put(list, map.getOrDefault(list, 0) + 1);
        }
        int result = 0;
        for (int[] ints : grid) {
            List<Integer> currentList = new ArrayList<>();
            for (int anInt : ints) {
                currentList.add(anInt);
            }
            if (map.containsKey(currentList)) {
                result += map.get(currentList);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[][] grid = new int[][]{{3,2,1},{1,7,6},{2,7,7}};
        System.out.println(equalPairs(grid));
    }
}

