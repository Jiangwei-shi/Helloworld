package LeetCode;

public class LeetCode1750 {
    public static int minimumLength(String s) {
        int point1 = 0;
        int point2 = s.length()-1;
        while (point2>=point1){
            if(point2 == point1){
                return 1;
            }
            if(s.charAt(point2)!=s.charAt(point1)){
                return point2-point1+1;
            }
            if(point1+1<point2 && s.charAt(point1)==s.charAt(point1+1)){
                point1++;
            } else if (point2-1>point1 && s.charAt(point2)==s.charAt(point2-1)) {
                point2--;
            } else {
                point1++;
                point2--;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        String s = "ca";
        System.out.println(minimumLength(s));
    }
}

