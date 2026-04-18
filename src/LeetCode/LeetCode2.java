package LeetCode;

public class LeetCode2 {
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(0);
        ListNode temp = result;
        int carry = 0;
        while (l1!=null || l2!=null || carry!=0) {
            int sum = 0;
            if(l1!=null){
                sum += l1.val;
                l1 = l1.next;
            }    
            if(l2!=null){
                sum += l2.val;
                l2 = l2.next;
            }
            sum+=carry;
            carry = sum/10;
            temp.next = new ListNode(sum%10);
            temp = temp.next;
        }
        return result.next;
    }
    public static void main(String[] args) {
        ListNode A = ListNode.createList(new int[]{2,4,3});
        ListNode B = ListNode.createList(new int[]{5,6,4});
        System.out.println(addTwoNumbers(A,B).toString());
    }
}
