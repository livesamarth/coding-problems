// { Driver Code Starts
//

import java.io.*;
import java.util.*;

class Node 
{
    int data;
    Node next;
    
    Node(int a)
        {
            data = a;
            next = null;
        }
}

class GfG
{
    static Scanner sc = new Scanner(System.in);
    
    public static Node inputList(int size)
    {
        Node head, tail;
        int val;
        
        val = sc.nextInt();
        head = tail = new Node(val);
        
        size--;
        while(size-->0)
        {
            val = sc.nextInt();
            tail.next = new Node(val);
            tail = tail.next;
        }
        
        return head;
    }
    
    public static void printList(Node n)
    {
        while(n!=null)
        {
            System.out.print(n.data + " ");
            n = n.next;
        }
    }
    
    public static void main(String args[])
    {
        int t = sc.nextInt();
        while(t-->0)
        {
            int n , m;
            
            n = sc.nextInt();
            Node head1 = inputList(n);
            
            m = sc.nextInt();
            Node head2 = inputList(m);
            
            Solution obj = new Solution();
            
            Node result = obj.findIntersection(head1, head2);
            
            printList(result);
            System.out.println();
        }
    }
}
// } Driver Code Ends


//User function Template for Java

/* structure of list Node:

class Node 
{
    int data;
    Node next;
    
    Node(int a)
        {
            data = a;
            next = null;
        }
}

*/

class Solution
{
    public static Node findIntersection(Node head1, Node head2)
    {
        HashSet<Integer> set = new HashSet<>();
        
        Node current1 = head1;
        Node current2 = head2;
        
        // add elements to set
        while(current2 != null) {
            set.add(current2.data);
            current2 = current2.next;
        }
        
        // remove starting elements form LL1 which are not intersecting
        while(current1 != null && !set.contains(current1.data)) {
            head1 = current1.next;
            current1 = current1.next;
        }
        
        // remove rest elements from LL1 which are not intersecting
        while(current1 != null && current1.next != null) {
            while(current1.next != null && !set.contains(current1.next.data)) {
                current1.next = current1.next.next;
            }
            current1 = current1.next;
        }
        
        return head1;
    }
}