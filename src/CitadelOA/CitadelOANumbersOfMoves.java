package CitadelOA;

import java.util.LinkedList;
import java.util.Queue;

public class CitadelOANumbersOfMoves {
    public static int minMoves(int n, int startRow, int startCol, int endRow, int endCol){
        int[][] directions = {{2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {1, -2}, {-1, 2}, {-1, -2}};
        boolean[][] visited = new boolean[n][n];
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startRow, startCol});
        visited[startRow][startCol] = true;
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                for (int[] dir : directions) {
                    int x = cur[0] + dir[0];
                    int y = cur[1] + dir[1];

                    if (x < 0 || x >= n || y < 0 || y >= n || visited[x][y]) {
                        continue;
                    }

                    if (x == endRow && y == endCol) {
                        return steps + 1;
                    }

                    visited[x][y] = true;
                    queue.offer(new int[]{x, y});
                }
            }
            steps++;
        }

        return -1;
    }

    public static void main(String[] args) {
        int n = 9;
        int startRow = 0;
        int startCol = 0;
        int endRow = 0;
        int endCol = 2;
        System.out.println(minMoves(n,startRow,startCol,endRow,endCol));
    }
}
