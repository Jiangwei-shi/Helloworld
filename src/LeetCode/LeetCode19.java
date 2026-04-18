package LeetCode;

public class LeetCode19 {
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode getSize = head;
        int size = 0;
        while (getSize!=null){
            getSize = getSize.next;
            size++;
        }
        if(size == n){
            return head.next;
        }
        ListNode deleteNode = head;
        for (int i = 1; i < size-n; i++) {
            deleteNode = deleteNode.next;
        }
        deleteNode.next = deleteNode.next.next;
        return head;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1,2};
        ListNode listNode = ListNode.createList(arr);
        ListNode result = removeNthFromEnd(listNode,2);
        while (result!=null){
            System.out.println(result.val);
            result=result.next;
        }
    }
}

