package LeetCode;

import java.util.LinkedList;
import java.util.Queue;


public class LeetCode935 {
    public static int knightDialer(int n) {
        int mod = (int) 1e9 + 7;
        int[][] cell = new int[][]{{1,2,3},{4,5,6},{7,8,9},{10,0,10}};
        int[][] ways = new int[][]{{1,2},{1,-2},{2,1},{2,-1},{-1,2},{-1,-2},{-2,1},{-2,-1}};
        int result=0;
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < cell.length; i++) {
            for (int j = 0; j < cell[0].length; j++) {
                int x=i;
                int y=j;
                int time=n-1;
                if(!(x==3 && y==0) && !(x==3 && y==2)){
                    queue.offer(new int[]{x,y});
                }

                while (!queue.isEmpty() && time!=0){
                    int size = queue.size();
                    for (int k = 0; k < size; k++) { // 浠呭鐞嗗凡缁忓瓨鍦ㄧ殑鍏冪礌
                        int[] cur = queue.poll();
                        for (int[] way : ways) {
                            x = cur[0] + way[0];
                            y = cur[1] + way[1];
                            if (0 <= x && x <= 3 && 0 <= y && y <= 2 && !(x == 3 && y == 0) && !(x == 3 && y == 2)) {
                                queue.offer(new int[]{x, y});
                            }
                        }
                    }
                    time--;
                }
                result+=queue.size()%mod;
                queue.clear();
            }
        }

        return result%mod;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(knightDialer(n));
    }
}

