package LeetCode;

import java.util.ArrayList;
import java.util.List;

public class LeetCode234 {
    public static boolean isPalindrome(ListNode head) {
        List<Integer> list = new ArrayList<>();
        while (head!=null) {
            list.add(head.val);
            head = head.next;
        }
        int i = 0;
        int j = list.size()-1;
        while (i<j) {
            if(list.get(i)!=list.get(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        ListNode node = ListNode.createList(new int[]{1, 2});
        System.out.println(isPalindrome(node));
    }
}
