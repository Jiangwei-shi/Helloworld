package LeetCode;

public class LeetCode62 {
    public static int uniquePaths(int m, int n) {
        int[][] grid = new int[m][n];
        for (int i = 0; i <n-1 ; i++) {
            grid[m-1][i] = 1;
        }
        for (int i = 0; i < m-1; i++) {
            grid[i][n-1] = 1;
        }
        for (int i = m-2; i >=0 ; i--) {
            for (int j = n-2; j >=0 ; j--) {
                grid[i][j] = grid[i+1][j]+grid[i][j+1];
            }
        }
        return grid[0][0];
    }
    public static void main(String[] args) {
        int m=3;
        int n=7;
        System.out.println(uniquePaths(m,n));
    }
}

