package OnlineAssignment;
import java.util.ArrayList;

public class thirdbridgeOA {    
    public static ArrayList<Integer> findArmStrongNumber(int from,int to){
        ArrayList<Integer> result = new ArrayList<>();
        for(int i= from;i<=to;i++){
            if(isArmstrong(i)){
                result.add(i);
            }
        }
        return result;
    }
    public static boolean isArmstrong(int num){
        String s = String.valueOf(num);
        int n = s.length();
        int sum = 0;
        for(char c : s.toCharArray()){
            int digit = c-'0';
            sum += Math.pow(digit, n);
        }
        if(sum == num){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> result  = findArmStrongNumber(1000, 9999);
        System.out.println(result);
    }
    
}
