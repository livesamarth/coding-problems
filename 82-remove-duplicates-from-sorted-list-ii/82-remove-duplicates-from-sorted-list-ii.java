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
        // edge case
        if(head == null || head.next == null)
            return head;
        
        ListNode prev = head;
        ListNode current = head.next;
        ListNode next = head.next;
        
        // case when starting elements are duplicates
        if(prev.val == current.val) {
            while(prev != null && prev.val == current.val) {
                prev = prev.next;
            }
            if(prev != null) {
                return deleteDuplicates(prev);
            } else {
                return prev;
            }            
        }
        
        // rest of the cases
        while(current != null && current.next != null && next != null) {
            next = current.next;
            while(next != null && current.val == next.val) {
                next = next.next;
            }
            if(next != current.next) {
                // moved forward
                prev.next = next;
                current = next;
            } else {
                prev = current;
                current = current.next;
            }
        }
        
        return head;
        
    }
}