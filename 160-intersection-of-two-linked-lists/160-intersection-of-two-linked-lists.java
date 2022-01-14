/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // Approach 1: Using set
//         HashSet<ListNode> set = new HashSet<>();
//         ListNode currentA = headA;
//         ListNode currentB = headB;
        
//         while(currentA != null) {
//             set.add(currentA);
//             currentA = currentA.next;
//         }
        
//         while(currentB != null) {
//             if(set.contains(currentB)) {
//                 return currentB;
//             } 
//             currentB = currentB.next;
//         }
        
//         return null;
        
        // Approach 2: Find length of both LL and traverse the absolute difference in the longer LL, then start traversing both when both become equals, that's intersection.
        
        // Approach 3: Similar to approach 2 but using Floyd algo.
        ListNode currentA = headA;
        ListNode currentB = headB;
        
        while(currentA != currentB) {
            currentA = currentA == null ? headB : currentA.next;
            currentB = currentB == null ? headA : currentB.next;
        }
        
        return currentA;
    }
}