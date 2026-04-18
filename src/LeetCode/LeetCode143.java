package LeetCode;


public class LeetCode143 {
    public static void reorderList(ListNode head) {
        ListNode listNode1 = head;
        ListNode listNode2 = head;
        ListNode listNode3;
        int length = 0;
        while (listNode1!=null){
            length++;
            listNode1 = listNode1.next;
        }
        listNode1 = head;
        int size;
        if (length % 2 == 1){
            size = length/2+1;
        }else {
            size = length/2;
        }
        for (int i = 0; i <size; i++) {
            listNode2 = listNode2.next;
        }
        for (int i = 0; i < size-1; i++) {
            listNode1 = listNode1.next;
        }
        listNode1.next = null;
        listNode1 = head;
        ListNode result = reverseLinkedList(listNode2);
        ListNode listNode4;
        while (listNode1!=null){
            listNode3 = listNode1.next;
            listNode1.next = result;
            if(result == null){
                break;
            }
            listNode4 = result.next;
            result.next = listNode3;
//            if(listNode3 == null){
//                break;
//            }
            listNode1 = listNode3;
            result = listNode4;
        }
    }

    public static ListNode reverseLinkedList(ListNode listNode){
        ListNode pre = null;
        while (listNode != null){
            ListNode next = listNode.next;
            listNode.next = pre;
            pre = listNode;
            listNode = next;
        }
        return pre;
    }


    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4};
        ListNode head = ListNode.createList(arr);
        reorderList(head);
        while (head!=null){
            System.out.println(head.val);
            head = head.next;
        }
    }
}

