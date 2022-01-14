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
    public boolean isPalindrome(ListNode head) {
        // Approach 1: using stack to check
//         Stack<Integer> stack = new Stack<>();
        
//         ListNode current = head;
//         while(current != null) {
//             stack.push(current.val);
//             current = current.next;
//         }
        
//         current = head;
//         while(current != null) {
//             if(stack.peek() == current.val) {
//                 stack.pop();
//                 current = current.next;
//             } else {
//                 return false;
//             }
//         }
        
//         return true;
        // Approach 2: Find middle, divide LL, traverse and check
        
        // edge case
        if(head == null || head.next == null)
            return true;
        
        ListNode prev = null;
        ListNode slow = head;
        ListNode fast = head;
        
        // find middle node
        while(fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        
        // divide LL1
        prev.next = null;
        
        // reverse LL2
        ListNode current1 = head;
        ListNode current2 = reverse(slow);
        
        // check both LL for dissimilarities
        while(current1 != null && current2 != null) {
            if(current1.val != current2.val)
                return false;
            current1 = current1.next;
            current2 = current2.next;
        }
        
        return true;
        
        
        
    }
    
    public ListNode reverse(ListNode head) {
        // edge case
        if(head == null || head.next == null)
            return head;
        
        ListNode current = head;
        ListNode next = head;
        ListNode prev = null;
        
        while(current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        
        return prev;
    }
}