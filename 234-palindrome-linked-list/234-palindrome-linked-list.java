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
        Stack<Integer> stack = new Stack<>();
        
        ListNode current = head;
        while(current != null) {
            stack.push(current.val);
            current = current.next;
        }
        
        current = head;
        while(current != null) {
            if(stack.peek() == current.val) {
                stack.pop();
                current = current.next;
            } else {
                return false;
            }
        }
        
        return true;
    }
}