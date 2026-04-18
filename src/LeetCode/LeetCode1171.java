package LeetCode;

import java.util.HashMap;

public class LeetCode1171 {
    public static ListNode removeZeroSumSublists(ListNode head) {
        ListNode newHead=new ListNode(0);
        newHead.next=head;
        HashMap<Integer,ListNode> map=new HashMap<>();
        int sum=0;
        map.put(sum,newHead);
        ListNode temp=newHead;
        while(temp!=null){
            sum+=temp.val;
            map.put(sum,temp);
            temp=temp.next;
        }
        sum=0;
        temp=newHead;
        while(temp!=null){
            sum+=temp.val;
            temp.next=map.get(sum).next;
            temp=temp.next;
        }
        return newHead.next;
    }

    public static void main(String[] args) {
        int[] ary = new int[]{1,2,-3,3,1};
        ListNode node = ListNode.createList(ary);
        System.out.println(removeZeroSumSublists(node).val);
    }
}

