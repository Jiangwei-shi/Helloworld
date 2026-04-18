package LeetCode;

import java.util.*;

public class LeetCode399 {
    private static Map<String, Map<String, Double>> makeGraph(List<List<String>> e, double[] values){
        // build a graph
        // like a -> b = values[i]
        // and b -> a  = 1.0 / values[i];
        Map<String, Map<String, Double>> graph = new HashMap<>();
        String u, v;

        for(int i = 0; i < e.size(); i++){
            u = e.get(i).get(0);
            v = e.get(i).get(1);

            graph.putIfAbsent(u, new HashMap<>());
            graph.get(u).put(v, values[i]);

            graph.putIfAbsent(v, new HashMap<>());
            graph.get(v).put(u, 1/values[i]);

        }
        return graph;
    }


    public static double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = makeGraph(equations, values);

        double []ans = new double[queries.size()];

        // check for every Querie
        // store it in ans array;
        for(int i = 0; i < queries.size(); i++){
            ans[i] = dfs(queries.get(i).get(0) , queries.get(i).get(1) , new HashSet<>(), graph);
        }
        return ans;
    }

    public static double dfs(String src, String dest, Set<String> visited, Map<String, Map<String, Double>> graph){
        // check the terminated Case
        // if string is not present in graph return -1.0;
        // like [a, e] or [x, x] :)
        if(!graph.containsKey(src))
            return -1.0;

        // simply say check src and dest are equal :) then return dest
        // store it in weight varaible;
        //case like [a,a] also handle
        if(graph.get(src).containsKey(dest)){
            return graph.get(src).get(dest);
        }

        visited.add(src);

        for(Map.Entry<String, Double> nbr : graph.get(src).entrySet()){
            if(!visited.contains(nbr.getKey())){
                double weight = dfs(nbr.getKey(), dest, visited, graph);

                // if weight is not -1.0(terminate case)
                // then mutliply it
                // like in querie   a -> c => 2 * 3 = 6
                if(weight != -1.0){
                    return nbr.getValue() * weight;
                }
            }
        }
        return -1.0;
    }

    public static void main(String[] args) {
        List<List<String>> equations = new ArrayList<List<String>>() {{
            add(Arrays.asList("a", "b"));
            add(Arrays.asList("b", "c"));
        }};
        double[] values = new double[]{2.0,3.0};
        List<List<String>> queries = new ArrayList<List<String>>() {{
            add(Arrays.asList("a","c"));
            add(Arrays.asList("b","a"));
            add(Arrays.asList("a","e"));
            add(Arrays.asList("a","a"));
            add(Arrays.asList("x","x"));
        }};
        System.out.println(Arrays.toString(calcEquation(equations, values, queries)));
    }
}

