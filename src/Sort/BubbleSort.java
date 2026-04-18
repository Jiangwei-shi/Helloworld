package Sort;

import java.util.*;

public class BubbleSort {
    public static void bubbleSort(int[] list){
        int length = list.length;
        for(int i = 0;i<length-1;i++){
            Boolean isChange = false;
            for(int j=0;j<length-1-i;j++){
                if(list[j]>list[j+1]){
                    int temp = list[j];
                    list[j] = list[j+1];
                    list[j+1] = temp;
                    isChange  = true;
                }
                if(!isChange){
                    return;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}