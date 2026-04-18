package OnlineAssignment;
import java.util.Arrays;

public class OA1 {
    public static int solution(int[] A) {
        // Implement your solution here
        int n = A.length;
        boolean[] present = new boolean[n+1];
        System.out.println(Arrays.toString(present));
        for(int num:A){
            if(num>0 && num<=n){
                present[num] = true;
            }
        }
        System.out.println(Arrays.toString(present));
        for(int i=1;i<=n;i++){
            if(present[i]==false){
                return i;
            }
        }
        return n+1;
    }
    public static void main(String[] args) {
        int[] A = new int[]{1,3,10,4,1,2};
        System.out.println(solution(A));
    }
}
