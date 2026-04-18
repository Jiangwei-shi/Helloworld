package LeetCode;

public class LeetCode141 {
    public static boolean hasCycle(ListNode head) {
        if(head == null || head.next == null){
            return false;
        }
        ListNode slowindex = head;
        ListNode fastindex = head;
        while (fastindex.next!=null && fastindex.next.next!=null) {
            slowindex = slowindex.next;
            fastindex = fastindex.next.next;
            if(fastindex == slowindex){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ListNode node = ListNode.createList(new int[]{1,2});
        // node.next.next.next = node.next;
        System.out.println(hasCycle(node));
    }
}
