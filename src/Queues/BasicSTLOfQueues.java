package Queues;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class BasicSTLOfQueues {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
//        Queue<Integer> q = new ArrayDeque<>();           //we can use linked-list or arraydeque interface to create a queue

        q.add(10); q.add(20); q.add(30); q.add(40);
        System.out.println(q+" "+q.peek());                // nakli printing => ye v allowed hai
//        q.remove();
//        System.out.println(q+" "+q.size());
//        System.out.println(q.remove()+" "+q);              //jo element remove ho rha hai wo and updated queues dono sath me print ho rha hai.
        System.out.println(q.add(q.remove()));             //o/p: true //b/q remove() returns the removed element, while add() returns a boolean (true or false).  //q.add() returns true if the element is successfully added. and final queue is [20, 30, 40, 10].
        System.out.println(q);                             //o/p: [20, 30, 40, 10]
    }
}


//Important: To create a queue need to use LinkedList or ArrayDeque interface.