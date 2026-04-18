package Sort;

import java.util.Arrays;

public class SelectionSort {
    public static void selectionSort(int[] list){
        for(int i=0;i<list.length-1;i++){
            int index = i;
            for(int j = i+1;j<list.length;j++){
                if(list[index]>list[j]){
                    index = j;
                }
            }
            if(index != i){
                int temp = list[i];
                list[i] = list[index];
                list[index] = temp;
            }
        }
    }
    public static void main(String[] args) {
        int[] list= {5, 3, 8, 4, 2};
        selectionSort(list);
        System.out.println(Arrays.toString(list));
        Arrays.sort(list);
    }
}
