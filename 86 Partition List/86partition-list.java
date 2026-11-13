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
    public ListNode partition(ListNode head, int x) {
        // Dummy heads for the two partitions
        ListNode lessDummy = new ListNode(0);
        ListNode greaterDummy = new ListNode(0);
        
        // Pointers to track the current ends of the two partitions
        ListNode less = lessDummy;
        ListNode greater = greaterDummy;
        
        // Traverse the original list
        while (head != null) {
            if (head.val < x) {
                less.next = head;
                less = less.next;
            } else {
                greater.next = head;
                greater = greater.next;
            }
            head = head.next;
        }
        
        // Important: Terminate the greater list to prevent cycles
        greater.next = null;
        
        // Connect the 'less' list to the start of the 'greater' list
        less.next = greaterDummy.next;
        
        return lessDummy.next;
    }
}