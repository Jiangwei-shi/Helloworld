package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode1630 {
    public static List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> result = new ArrayList<>();
        for (int i = 0; i < l.length; i++) {
            int length = r[i]-l[i]+1;
            int[] temp = new int[length];
            int pointer = 0;
            for (int j = l[i]; j < l[i]+length ; j++) {
                temp[pointer] = nums[j];
                pointer++;
            }
            Arrays.sort(temp);
            if(temp.length<3){
                result.add(true);
            }
            for (int j = 1; j < temp.length-1; j++) {
                if(temp[j]-temp[j-1] != temp[j+1]-temp[j]){
                    result.add(false);
                    break;
                }
                if(j == temp.length-2){
                    result.add(true);
                }
            }

        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{-12,-9,-3,-12,-6,15,20,-25,-20,-15,-10};
        int[] l = new int[]{0,1,6,4,8,7};
        int[] r = new int[]{4,4,9,7,9,10};
        System.out.println(checkArithmeticSubarrays(nums, l, r));
    }
}

