class MyLinkedList {
    
    public class Node {
        Node next;
        int data;
        
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    
    public Node head;

    public MyLinkedList() {
        head = null;
    }
    
    public int get(int index) {
        Node current = head;
        
        while(current != null && index > 0) {
            index--;
            current = current.next;
        }
        
        if(current != null)
            return current.data;
        return -1;
    }
    
    public void addAtHead(int val) {
        if(head == null) {
            head = new Node(val);
        } else {
            Node newNode = new Node(val);
            newNode.next = head;
            head = newNode;
        }
    }
    
    public void addAtTail(int val) {
        if(head == null) {
            head = new Node(val);
        } else {
            Node current = head;
            
            while(current.next != null) {
                current = current.next;
            }
            
            Node newNode = new Node(val);
            current.next = newNode;
        }
    }
    
    public void addAtIndex(int index, int val) {
        Node newNode = new Node(val);
        Node current = head;
        
        // edge case: when head is null and other index push is call
        if(index == 0)
            addAtHead(val);
        else if(head == null)
            return;
        
        while(current != null && index > 1) {
            index--;
            current = current.next;
        }
        
        if(current != null) {
            newNode.next = current.next;
            current.next = newNode;
        }
    }
    
    public void deleteAtIndex(int index) {
        // edge case: when index is 0
        if(index == 0) {
            head = head.next;
            return;
        }
        
        Node current = head;
        Node next = head;
        int count = index;
        
        while(current != null && count > 1) {
            count--;
            current = current.next;
        }
        count = index;
        while(next != null && count > 0) {
            count--;
            next = next.next;
        }
        
        if(current != null && next != null)
            current.next = next.next;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */