package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode1424 {
    public static int[] findDiagonalOrder(List<List<Integer>> nums) {
        int max =0;
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.size(); i++) {
            int tmp = i+nums.get(i).size()-1;
            max= Math.max(max,tmp);
        }
        for (int i = 0; i <= max; i++) {
            int row = i;
            int column = 0;
            while (row >= 0){
                if(nums.size()>=row+1 && nums.get(row).size()>=column+1){
                    int number = nums.get(row).get(column);
                    result.add(number);
                }
                row--;
                column++;
            }
        }
        int[] array = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            array[i] = result.get(i);
        }
        return array;
    }

    public static void main(String[] args) {
        List<List<Integer>> nums = new ArrayList<List<Integer>>() {{
            add(Arrays.asList(1,2,3));
            add(Arrays.asList(4,5,6));
            add(Arrays.asList(7,8,9));
        }};
        System.out.println(Arrays.toString(findDiagonalOrder(nums)));
    }
}

