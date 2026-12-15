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
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode secondHead = slow.next;
        slow.next = null;
        ListNode prev = null, curr = secondHead;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        secondHead = prev;
        ListNode p1 = head, p2 = secondHead;
        while (p2 != null) {
            ListNode tmp1 = p1.next, tmp2 = p2.next;
            p1.next = p2;
            if (tmp1 != null) {
                p2.next = tmp1;
            }
            p1 = tmp1;
            p2 = tmp2;
        }
    }
}