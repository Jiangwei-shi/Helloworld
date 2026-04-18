package LeetCode;

import java.util.Objects;

public class LeetCode8 {
    public static int myAtoi(String s) {
        int point1 =0;
        int point2 =0;
        int temp =0;
        int sign = 1;
        if(Objects.equals(s, "")){
            return 0;
        }
        if(s.length()==1&&(s.charAt(temp)=='-'||s.charAt(temp)=='+')){
            return 0;
        }
        while(temp<s.length()){
            if(s.charAt(temp)=='-'){
                point1 = temp+1;
                point2 = temp+2;
                if(s.charAt(point1) == '-'||s.charAt(point1) == '+'){
                    return 0;
                }
                sign = -1;
                break;
            } else if (s.charAt(temp)=='+') {
                point1 = temp+1;
                point2 = temp+2;
                if(s.charAt(point1) == '-'||s.charAt(point1) == '+'){
                    return 0;
                }
                break;
            } else if (Character.isDigit(s.charAt(temp))) {
                point1 = temp;
                point2 = temp+1;
                if(s.charAt(point1) == '-'||s.charAt(point1) == '+'){
                    return 0;
                }
                break;
            }
            else if (s.charAt(temp)==' ') {
                temp++;
            }else {
                return 0;
            }
        }
        while (point2<s.length()){

            if(Character.isDigit(s.charAt(point2))){
                point2++;
            }
            else {
                break;
            }
        }
        int result;
        try{
           result = Integer.parseInt(s.substring(point1,point2));
        }
        catch (NumberFormatException e){
            if(!Character.isDigit(s.charAt(point1))){
                return 0;
            }
            if(sign ==-1){
                return -((int) (Math.pow(2,31))+1);
            }
            else {
                return (int)Math.pow(2,31);
            }
        }

       return sign*result;
    }
    public static void main(String[] args) {
        String s = "-abc";
        int a = myAtoi(s);
        System.out.println(a);
    }
}

