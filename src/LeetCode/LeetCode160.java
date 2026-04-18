package LeetCode;

public class LeetCode160 {
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode curA = headA;
        ListNode curB = headB;
        while (curA!=curB) {
            curA = curA != null?curA.next:headB;
            curB = curB != null?curB.next:headA;
        }
        return curA;
    }
    public static void main(String[] args) {
        ListNode headA = ListNode.createList(new int[]{4,3,6});
        ListNode headB = ListNode.createList(new int[]{3,9,6});
        ListNode connect = ListNode.createList(new int[]{2,5,7});
        headA.next = connect;
        headB.next = connect;
        System.out.println(getIntersectionNode(headA,headB).val);
    }
}
