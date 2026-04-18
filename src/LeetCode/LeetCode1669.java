package LeetCode;

public class LeetCode1669 {
    public static ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode start = list1;
        for (int i = 0; i < a-1; i++) {
            list1 = list1.next;
        }
        ListNode breakPoint = list1;
        for (int i = a-1; i <=b ; i++) {
            breakPoint = breakPoint.next;
        }
        list1.next = list2;
        while (list2.next!=null){
            list2=list2.next;
        }
        list2.next=breakPoint;
        return start;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{10,1,13,6,9,5};
        ListNode list1 =ListNode.createList(arr);
        int[] arr2 = new int[]{1000000,1000001,1000002};
        ListNode list2 =ListNode.createList(arr2);
        int a = 3;
        int b = 4;
        ListNode result = mergeInBetween(list1, a, b, list2);
        while (result!=null){
            System.out.println(result.val);
            result = result.next;
        }

    }
}

