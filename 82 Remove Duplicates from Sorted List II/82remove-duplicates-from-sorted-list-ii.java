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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // Dummy node to handle cases where the head itself has duplicates
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {
            // Check if it's the start of a duplicate sequence
            boolean hasDuplicate = false;
            while (curr.next != null && curr.val == curr.next.val) {
                hasDuplicate = true;
                curr = curr.next; // Skip duplicates
            }

            if (hasDuplicate) {
                // Skip all nodes of the duplicate sequence
                prev.next = curr.next;
            } else {
                // No duplicate found, move prev forward
                prev = prev.next;
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}