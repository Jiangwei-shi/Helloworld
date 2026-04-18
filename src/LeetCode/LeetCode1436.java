package LeetCode;

import java.util.*;

public class LeetCode1436 {
    public static String destCity(List<List<String>> paths) {
        String start =  paths.get(0).get(0);
        boolean arrived = false;
        while (!arrived){
            for (int i = 0; i < paths.size(); i++) {
                if(Objects.equals(paths.get(i).get(0), start)){
                    start = paths.get(i).get(1);
                    break;
                }
                if(i==paths.size()-1){
                    arrived = true;
                    break;
                }
            }
        }
        return start;
    }

    public static void main(String[] args) {
        List<List<String>> paths = new ArrayList<>();
        paths.add(Arrays.asList("London","New York"));
        paths.add(Arrays.asList("New York","Lima"));
        paths.add(Arrays.asList("Lima","Sao Paulo"));
        System.out.println(destCity( paths));
    }
}

