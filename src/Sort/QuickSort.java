package Sort;

import java.util.*;

public class QuickSort {

    public static void quickSort(int[] list) {
        if (list == null || list.length <= 1) {
            return;
        }
        quickSort(list, 0, list.length - 1);
    }
    
    public static void quickSort(int[] list, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(list, low, high);
        quickSort(list, low, pivotIndex - 1);
        quickSort(list, pivotIndex + 1, high);
    }
    public static int partition(int[] list, int low, int high) {
        int pivot = list[high];
        int left = low;

        for (int right = low; right < high; right++) {
            if (list[right] < pivot) {
                int temp = list[left];
                list[left] = list[right];
                list[right] = temp;
                left++;
            }
        }

        int temp = list[left];
        list[left] = list[high];
        list[high] = temp;

        return left;
    }
    public static void main(String[] args) {
        int[] list = {5, 3, 8, 4, 2};
        quickSort(list);
        System.out.println(Arrays.toString(list));
    }
}
