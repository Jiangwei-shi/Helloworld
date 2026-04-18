package LeetCode;

import java.util.Arrays;
import java.util.Comparator;

public class LeetCode1466 {
    public static int minReorder(int n, int[][] connections) {
        if(connections[0][0]!=0&&connections[0][1]!=0){
            Arrays.sort(connections, Comparator.comparingInt(row -> Arrays.stream(row).min().orElse(Integer.MAX_VALUE)));
        }
        System.out.println(Arrays.deepToString(connections));
        int result = 0;
        unionFind dsu = new unionFind(n);

        for (int i = 0; i < connections.length; i++) {
            if(dsu.find(connections[i][1])==0){
                dsu.union_set(connections[i][1],connections[i][0]);
            }else {
                dsu.union_set(connections[i][0],connections[i][1]);
                result++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] connections = new int[][]{{0,6},{6,3},{1,3},{2,1},{4,0},{4,5}};
        int n = 7;
        System.out.println(minReorder(n,connections));
    }
}

