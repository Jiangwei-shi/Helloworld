package LeetCode;

public class LeetCode21 {
    public  static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode node = new ListNode();
        ListNode index = node;
        while (list1 != null || list2 != null) {
            if(list1 == null){
                index.next = list2;
                break;
            }
            if(list2 == null){
                index.next = list1;
                break;
            }
            if(list1.val<=list2.val){
                index.next = list1;
                list1 = list1.next;
            }else{
                index.next = list2;
                list2 = list2.next;
            }
            index = index.next;
        }
        return node.next;
    }
    public static void main(String[] args) {
        ListNode list1 = ListNode.createList(new int[]{1,2,4});
        ListNode list2 = ListNode.createList(new int[]{1,3,4});
        System.out.println(mergeTwoLists(list1, list2).toString());
    }
    
}
