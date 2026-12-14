/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        Stack<ListNode> s = new Stack<>();
        while (head != null) {
            s.push(head);
            head = head.next;
        }
        ListNode reversed = s.pop();
        ListNode cursor = reversed;
        while (!s.isEmpty()) {
            cursor.next = s.pop();
            cursor = cursor.next;
        }
        cursor.next = null;
        return reversed;
    }
}
