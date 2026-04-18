package CitadelOA;

import java.util.*;

public class CitadelOASpecialNodes {
    public static List<Integer> isSpecial(int treeNodes, List<Integer> treeFrom, List<Integer> treeTo) {
        List<Set<Integer>> list = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        if (treeNodes == 1){
            result.add(0);
            return result;
        }
        for(int i=0;i<=treeNodes;i++){
            list.add(new HashSet<>());
        }
        for (int i = 0; i < treeFrom.size(); i++) {
            list.get(treeFrom.get(i)).add(treeTo.get(i));
            list.get(treeTo.get(i)).add(treeFrom.get(i));
        }
        for (int i = 1; i <list.size() ; i++) {
            if(list.get(i).size() == 1){
                result.add(1);
            }else {
                result.add(0);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int treeNodes = 7;
        List<Integer> treeFrom = new ArrayList<>(Arrays.asList(1,2,3,3,1,1));
        List<Integer> treeTo = new ArrayList<>(Arrays.asList(2,3,4,5,6,7));
        System.out.println(isSpecial(treeNodes, treeFrom, treeTo));
    }
}
