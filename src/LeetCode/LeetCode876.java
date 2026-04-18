package LeetCode;

public class LeetCode876 {
    public static ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int i=0;
        int mid;
        while(temp!=null){
            i++;
            temp = temp.next;
        }
        mid = i/2+1;
        while(mid!=1){
            head = head.next;
            mid--;
        }
        return head;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};
        ListNode node = ListNode.createList(arr);
        System.out.println(middleNode(node).val);
    }
}

