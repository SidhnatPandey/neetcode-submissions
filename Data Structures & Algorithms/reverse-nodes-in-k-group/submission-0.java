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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        int len = 0;
        while (temp != null) {
            len++;
            temp = temp.next;
        }
        if (len < k) return head;
        ListNode dummy = new ListNode(-1);
        temp = dummy;
        ListNode tail = head, front = head;
        while (len >= k) {
            int p = k;
            ListNode prev = tail;
            while (p-- > 0 && tail != null) {
                prev = tail;
                tail = tail.next;
            }
            prev.next = null;
            front = reverse(front);
            temp.next = front;
            while (front != null) {
                temp = front;
                front = front.next;
            }
            front = tail;
            len = len-k;
        }
        if (front != null) {
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = front;
        }
        return dummy.next;
    }

    public ListNode reverse(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode nex = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nex;
        }
        return prev;
    }
}
