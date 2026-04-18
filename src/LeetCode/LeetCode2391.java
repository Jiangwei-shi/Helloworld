package LeetCode;

public class LeetCode2391 {
    public static int garbageCollection(String[] garbage, int[] travel) {
        int timeOfM = 0;
        int timeOfMtral = 0;
        for (int i = 0; i < garbage.length; i++) {
            if(garbage[i].contains("M")){
                timeOfM+=timeOfMtral;
                timeOfMtral = 0;
                for (int j = 0; j < garbage[i].length(); j++) {
                    if(garbage[i].charAt(j) == 'M'){
                        timeOfM++;
                    }
                }
            }
            if(i!=garbage.length-1){
                timeOfMtral+=travel[i];
            }
        }
        int timeOfP = 0;
        int timeOfPtral = 0;
        for (int i = 0; i < garbage.length; i++) {
            if(garbage[i].contains("P")){
                timeOfP+=timeOfPtral;
                timeOfPtral = 0;
                for (int j = 0; j < garbage[i].length(); j++) {
                    if(garbage[i].charAt(j) == 'P'){
                        timeOfP++;
                    }
                }
            }
            if(i!=garbage.length-1){
                timeOfPtral+=travel[i];
            }
        }
        int timeOfG = 0;
        int timeOfGtral = 0;
        for (int i = 0; i < garbage.length; i++) {
            if(garbage[i].contains("G")){
                timeOfG+=timeOfGtral;
                timeOfGtral = 0;
                for (int j = 0; j < garbage[i].length(); j++) {
                    if(garbage[i].charAt(j) == 'G'){
                        timeOfG++;
                    }
                }
            }
            if(i!=garbage.length-1){
                timeOfGtral+=travel[i];
            }
        }
        return timeOfM+timeOfP+timeOfG;
    }

    public static void main(String[] args) {
        String[] garbage = new String[]{"MMM","PGM","GP"};
        int[] travel = new int[]{3,10};
        System.out.println(garbageCollection(garbage,travel));
    }
}

