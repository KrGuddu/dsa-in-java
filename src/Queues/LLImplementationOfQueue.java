//Ye LL (jiski properties MyQueue.java class me hai) ki help se queue implement kar rha hai

package Queues;
public class LLImplementationOfQueue {
    public static void main(String[] args) {
        MyQueue q = new MyQueue();                      //MyQueue is a user-defined class not built-in class    [MyQueue → Name of Class (data type). q → Object/reference variable. new MyQueue() → MyQueue class ka object create karna.]
        q.add(10); q.add(20); q.add(30); q.add(40);
        q.display();
        System.out.println(q.remove());
        q.display();
    }
}
