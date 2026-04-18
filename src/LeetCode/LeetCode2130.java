package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class LeetCode2130 {
    public static int pairSum(ListNode head) {
        ArrayList<Integer> arrayList =new ArrayList<>();
        while (head!=null){
            arrayList.add(head.val);
            head = head.next;
        }
        int[] array = new int[arrayList.size()/2];
        for(int i=0;i<array.length;i++){
            array[i] = arrayList.get(i)+arrayList.get(arrayList.size()-1-i);
        }
        Arrays.sort(array);
        return array[array.length-1];
    }
    public static void main(String[] args) {
        int[] values = {1,100000};
        ListNode current = ListNode.createList(values);
        int result = pairSum(current);
        System.out.print(result);

    }
}

