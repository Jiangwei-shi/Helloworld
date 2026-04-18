package LeetCode;

public class LeetCode746 {
    public static int minCostClimbingStairs(int[] cost) {
        int[] minStep = new int[cost.length];
        minStep[cost.length-1] = cost[cost.length-1];
        minStep[cost.length-2] = cost[cost.length-2];
        int index = cost.length-3;
        while (index>=0){
            minStep[index] = Math.min(cost[index]+minStep[index+1],cost[index]+minStep[index+2]);
            index--;
        }
        return Math.min(minStep[0],minStep[1]);
    }

    public static void main(String[] args) {
        int[] cost = new int[]{1,100,1,1,1,100,1,1,100,1};
        System.out.println(minCostClimbingStairs(cost));
    }
}

