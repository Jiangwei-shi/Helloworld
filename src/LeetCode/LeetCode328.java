package LeetCode;

public class LeetCode328 {

    public static ListNode oddEvenList(ListNode head) {
        if(head == null||head.next == null){
            return head;
        }
        ListNode point1 = head;
        ListNode point2 = head.next;
        ListNode point3 = head.next;
        while (point1.next!=null&&point2.next!=null){
            point1.next = point2.next;
            point1 = point1.next;
            point2.next=point1.next;
            point2 = point2.next;
        }
        point1.next = point3;
        return head;
    }
    public static void main(String[] args) {
        int[] values = {1,2,3,4,5};
        ListNode current = ListNode.createList(values);
        ListNode result = oddEvenList(current);
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

