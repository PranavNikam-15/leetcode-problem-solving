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
    public ListNode swapPairs(ListNode head) {

        ListNode node = new ListNode(0);
        node.next = head;

        ListNode prev = node;

        while(prev.next != null && prev.next.next != null) {

            ListNode first = prev.next;
            ListNode second = first.next;

            prev.next = second;
            first.next = second.next;
            second.next = first;

            prev = first;
        }

        return node.next;
    }
}


/*
    class Solution {
        public ListNode swapPairs(ListNode head) {

            if(head == null || head.next == null) {
                return head;
            }

            ListNode first = head;
            ListNode second = head.next;

            first.next = swapPairs(second.next);
            second.next = first;

            return second;
        }
    }

*/