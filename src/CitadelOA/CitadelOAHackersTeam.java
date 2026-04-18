package CitadelOA;

import java.util.Arrays;

public class CitadelOAHackersTeam {
    public static int getMaxSubarrayLen(int[] teamA, int[] teamB){
        int[] dpA = new int[teamA.length];
        int[] dpB = new int[teamB.length];
        dpA[0] = 1;
        dpB[0] = 1;
        for (int i = 1; i < teamA.length; i++) {
            int maxA;
            int maxB;
            if(teamA[i]>=teamA[i-1] && teamA[i]>=teamB[i-1]){
                maxA = Math.max(dpA[i-1],dpB[i-1]);
            } else if (teamA[i]>=teamA[i-1]) {
                maxA = dpA[i-1];
            } else if (teamA[i]>=teamB[i-1]) {
                maxA = dpB[i-1];
            } else {
                maxA = 0;
            }
            if(teamB[i]>=teamA[i-1] && teamB[i]>=teamB[i-1]){
                maxB = Math.max(dpA[i-1],dpB[i-1]);
            } else if (teamB[i]>=teamA[i-1]) {
                maxB = dpA[i-1];
            } else if (teamB[i]>=teamB[i-1]) {
                maxB = dpB[i-1];
            } else {
                maxB = 0;
            }
            dpA[i] = maxA+1;
            dpB[i] = maxB+1;
        }
        Arrays.sort(dpA);
        Arrays.sort(dpB);
        return Math.max(dpA[dpA.length-1],dpB[dpB.length-1]);
    }

    public static void main(String[] args) {
        int[] teamA = new int[]{4,2};
        int[] teamB = new int[]{10,4};
        System.out.println(getMaxSubarrayLen(teamA,teamB));
    }
}
