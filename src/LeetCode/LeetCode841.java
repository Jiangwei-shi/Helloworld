package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode841 {
    public static void dfs(int key, List<List<Integer>> rooms, boolean[] visited){
        if (visited[key]){
            return;
        }
        visited[key] = true;
        for (int i = 0; i < rooms.get(key).size(); i++) {
            dfs(rooms.get(key).get(i),rooms,visited);
        }
    }
    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        dfs(0,rooms,visited);
        for (boolean visit:visited){
            if(!visit){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(2));
        List<Integer> list3 = new ArrayList<>(Arrays.asList(3));
        List<Integer> list4 = new ArrayList<>(Arrays.asList());
        List<List<Integer>> rooms = new ArrayList<>();
        rooms.add(list1);
        rooms.add(list2);
        rooms.add(list3);
        rooms.add(list4);
        System.out.println(canVisitAllRooms(rooms));
    }
}

