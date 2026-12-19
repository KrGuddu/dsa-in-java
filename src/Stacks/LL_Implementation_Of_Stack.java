//We can also create stack data structure using Linked-list
//Why linked-list? 1:27:00

/*
## Why LinkedList for Stack?
ArrayList/Array-based Stack mein capacity management ki zarurat ho sakti hai, whereas LinkedList dynamically nodes create karti hai.

LinkedList mein:
- push() → Insert at Head.
- pop() → Delete at Head.
- peek() → Return Head value.
- size() → Return number of nodes.

Important concept: LinkedList-based Stack mein Head hi Stack ka Top hota hai. Isliye Push aur Pop dono O(1) mein perform hote hain.

## Complexity
    Operation	    Time
    Push	        O(1)
    Pop	            O(1)
    Peek	        O(1)
    Size	        O(1)
 */

package Stacks;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class MyStack{
    Node head;
    int len;
    int peek() throws Exception{
        if(head==null){
            throw new Exception("Stack Underflow Error");
        }
        return head.val;
    }
    int pop() throws Exception{ // deleteAtHead
        if(head==null){
            throw new Exception("Stack Underflow Error");
        }
        int x = head.val;
        head = head.next;
        len--;
        return x;
    }
    void push(int ele){ // addAtHead
        Node temp = new Node(ele);
        if(len==0) head = temp;
        else{
            temp.next = head;
            head = temp;
        }
        len++;
    }
    int size(){
        return len;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.val);
            temp = temp.next;
        }
        System.out.println();
    }
}


public class LL_Implementation_Of_Stack {
    public static void main(String[] args) throws Exception {
        MyStack st = new MyStack();
//        st.pop();           //Stack Underflow Error
        st.push(10); st.push(20); st.push(30); st.push(40);
        st.display();

        System.out.println("===============");
        st.pop();
        st.display();
    }
}
