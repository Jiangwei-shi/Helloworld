package CitadelOA;

public class CitadelOAMathWithLegoBlocks {
    public static int findMinimumEqualSum(int[] rowA, int[] rowB){
        int sumOfA = 0;
        int zeroOfA = 0;
        int sumOfB = 0;
        int zeroOfB = 0;
        for (int i = 0; i < rowA.length; i++) {
            if(rowA[i] == 0){
                zeroOfA++;
            }else {
             sumOfA += rowA[i];
            }
        }

        for (int i = 0; i < rowB.length; i++) {
            if(rowB[i] == 0){
                zeroOfB++;
            }else {
                sumOfB += rowB[i];
            }
        }
        int resultOfA =  sumOfA + zeroOfA;
        int resultOfB =  sumOfB + zeroOfB;
        if((resultOfA>resultOfB && zeroOfB == 0) || (resultOfB>resultOfA && zeroOfA == 0)){
            return -1;
        }
        return Math.max(resultOfA,resultOfB);
    }

    public static void main(String[] args) {
        int[] rowA = new int[]{1,0,2};
        int[] rowB = new int[]{1,3,0,0};
        System.out.println(findMinimumEqualSum(rowA,rowB));
    }
}
