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
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even; // Save the start of the even list
        
        while (even != null && even.next != null) {
            odd.next = even.next; // Connect odd to the next odd node
            odd = odd.next;       // Advance odd pointer
            
            even.next = odd.next; // Connect even to the next even node
            even = even.next;     // Advance even pointer
        }
        odd.next = evenHead;
        
        return head;
    }
}