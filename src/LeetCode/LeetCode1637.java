package LeetCode;

import java.util.Arrays;

public class LeetCode1637 {
    public static int maxWidthOfVerticalArea(int[][] points) {
        int[] array = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            array[i] = points[i][0];
        }
        Arrays.sort(array);
        int max = 0;
        for (int i = 0; i < array.length-1; i++) {
            int temp = array[i + 1] - array[i];
            if(temp >max){
                max = temp;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] points = new int[][]{{8,7},{9,9},{7,4},{9,7}};
        System.out.println(maxWidthOfVerticalArea(points));
    }
}

