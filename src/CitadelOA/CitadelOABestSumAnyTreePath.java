package CitadelOA;

import java.util.ArrayList;
import java.util.List;

public class CitadelOABestSumAnyTreePath {
    private static int ans;

    public static void getMaxSum(List<List<Integer>> adj, int[] values, int root, int prev) {
        List<Integer> nxt = adj.get(root);
        int firstMaxSubtreeSum = 0, secondMaxSubtreeSum = 0;
        for (int i : nxt) {
            if (i == prev) {
                continue;
            }
            getMaxSum(adj, values, i, root);
            if (values[i] > firstMaxSubtreeSum) {
                secondMaxSubtreeSum = firstMaxSubtreeSum;
                firstMaxSubtreeSum = values[i];
            } else {
                secondMaxSubtreeSum = Math.max(secondMaxSubtreeSum, values[i]);
            }
        }
        ans = Math.max(ans, values[root] + firstMaxSubtreeSum + secondMaxSubtreeSum);
        values[root] += firstMaxSubtreeSum;
    }

    public static int bestSumAnyTreePath(int[] parent, int[] values) {
        ans = Integer.MIN_VALUE;

        int N = parent.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }

        int root = -1;
        for (int i = 0; i < N; i++) {
            if (parent[i] == -1) {
                root = i;
            } else {
                adj.get(parent[i]).add(i);
            }
        }
        getMaxSum(adj, values, root, -1);
        return ans;
    }

    public static void main(String[] args) {
        int[] parent = new int[]{-1,0,1,2,0};
        int[] values = new int[]{5,7,-10,4,15};
        System.out.println(bestSumAnyTreePath(parent,values));
    }
}

