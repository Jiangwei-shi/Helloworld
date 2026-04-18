package LeetCode;

public class ListNode {
    int val;
    ListNode next;

    // Default constructor
    ListNode() {}

    // Constructor that initializes the value
    ListNode(int val) {
        this.val = val;
    }

    // Constructor that initializes the value and the next node
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
    public static ListNode createList(int[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode current = this;
        while (current != null) {
            sb.append(current.val);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        return sb.toString();
    }
}

