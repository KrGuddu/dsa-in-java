//Inn tino ka T.C.: O(1) hai

package Queues;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}

public class MyQueue {
    Node head;
    Node tail;
    int size;
    int peek(){                                     // Return front element
        if(size==0){
            System.out.println("Queue is Empty!");
            return -1;
        }
        return head.val;
    }
    int remove(){                                   // Remove from front
        if(size==0){
            System.out.println("Queue is Empty!");
            return -1;
        }
        int front = head.val;
        head = head.next;
        size--;
        return front;
    }
    void add(int val){                              // Insert at rear
        Node temp = new Node(val);
        if(size==0) head = tail = temp;             //size==0 and tail==null same thing
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void display(){                                 // Display all elements
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
}
