package CitadelOA;

public class CitadelOAFirstLadyOfSoftware {
    public static int findNumberOfWays(int n_intervals, int n_processes){
        int result = n_processes;
        for (int i = 1; i < n_intervals; i++) {
            result *= n_processes-1;
        }
        return result % 1000000007;
    }

    public static void main(String[] args) {
        int n_intervals = 2;
        int n_processes = 3;
        System.out.println(findNumberOfWays(n_intervals,n_processes));
    }
}
