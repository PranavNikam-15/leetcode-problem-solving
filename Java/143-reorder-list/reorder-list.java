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
    public void reorderList(ListNode head) {

        if(head == null || head.next == null) {
            return;
        }

        // find middle
        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Separate the second half
        ListNode second = slow.next;
        slow.next = null;

        // Reverse the second half
        ListNode prev = null;
        ListNode curr = second;

        while(curr != null) {
            
            ListNode next = curr.next;

            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode first = head;
        second = prev;

        // merge
        while(second != null) {

            ListNode n1 = first.next;
            ListNode n2 = second.next;

            first.next = second;
            second.next = n1;

            first = n1;
            second = n2;
        }
    }
}