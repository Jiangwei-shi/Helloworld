package LeetCode;

import java.util.Arrays;

public class LeetCode2482 {
    public static int[][] onesMinusZeros(int[][] grid) {
        int[][] result = new int[grid.length][grid[0].length];
        int[] oneRow = new int[grid.length];
        int[] oneCol = new int[grid[0].length];
        for (int i = 0; i < grid.length ; i++) {
            int numberOfOne = 0;
            for (int j = 0; j < grid[0].length; j++) {
                if(grid[i][j]==1){
                    numberOfOne++;
                }
            }
            oneRow[i] = numberOfOne;
        }
        for (int i = 0; i < grid[0].length ; i++) {
            int numberOfOne = 0;
            for (int j = 0; j < grid.length; j++) {
                if(grid[j][i]==1){
                    numberOfOne++;
                }
            }
            oneCol[i] = numberOfOne;
        }
        for (int i = 0; i < grid.length ; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                result[i][j] = oneRow[i]+oneCol[j]-(grid[0].length-oneRow[i])-(grid.length-oneCol[j]);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] grid = new int[][]{{0,1,1},{1,0,1},{0,0,1}};
        System.out.println(Arrays.deepToString(onesMinusZeros(grid)));
    }
}

