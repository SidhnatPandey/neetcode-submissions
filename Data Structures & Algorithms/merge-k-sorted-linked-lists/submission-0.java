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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dummy = new ListNode(-1);
        if (lists.length == 0) return dummy.next;
        PriorityQueue<ListNode> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.val));
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null)  pq.add(lists[i]);
        }
        ListNode temp = dummy;
        while (!pq.isEmpty()) {
            ListNode top = pq.poll();
            temp.next = top;
            temp = temp.next;
            top = top.next;
            if (top != null) {
                pq.add(top);
            }
        }
        return dummy.next;
    }
}
