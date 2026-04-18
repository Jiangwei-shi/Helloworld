package LeetCode;

public class LeetCode206 {
    public static ListNode reverseList(ListNode head) {
        ListNode pre = null;
        while (head!=null) {
            ListNode next = head.next;
            head.next = pre;
            pre = head;
            head = next;
        }
        return pre;
    }
    public static void main(String[] args) {
        ListNode current = ListNode.createList(new int[]{1,2,3,4,5});
        ListNode result = reverseList(current);
        System.out.println(result.toString());
    }
}

