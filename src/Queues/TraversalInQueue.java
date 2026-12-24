/* ====================== Display  [TC = O(N), SC = O(1)] ==============================
## Print queue without changing the original Queue order.
Queue mein directly index-based traversal nahi kar sakte, jaise ArrayList mein karte hain (q.get(i)).
Queue mein mainly:
- peek() → Sirf front element ko access karta hai.
- remove() → Front element ko remove karta hai.
- add() → Rear mein element insert karta hai.

Isliye saare elements Display karne ke liye:
1. Front element ko peek() se print karo.
2. remove() se front element remove karo.
3. add() se removed element ko rear mein insert karo.
4. Ye process Queue ke original size (n) jitni baar repeat karo.

Isse har element ek baar print ho jayega aur Queue ka original order bhi restore ho jayega.

Summary: Print the front element, remove it from the front, and add it back to the rear. Repeat this process for the initial size of the Queue to display all elements without changing their original order.
Complexity: TC = O(N), SC = O(1).


======================== Add At Index  [TC = O(N), SC = O(1)] =========================
## Insert a new element on given index in a Queue, without using an ArrayList.       =>Queue mein direct index access nahi hota, isliye hum remove() aur add() ki help se elements ko rotate karenge.

## Visual Dry Run
Suppose:
    Queue<Integer> q = new LinkedList<>();
    q.add(10);
    q.add(20);
    q.add(30);
    q.add(40);
    q.add(50);
    addAtIndex(q, 2, 99);

Input:
    - Queue = [10, 20, 30, 40, 50]
    - idx = 2
    - val = 99
    - n = 5

Target: Index 2 par 99 insert karna hai.
Expected result: 10  20  99  30  40  50


## Solution Logic
1. Validation: Check karo ki index valid hai ya nahi (0 to n).
2. Step 1: idx elements ko front se rear mein shift karo.
3. Step 2: New value ko Queue ke rear mein add karo.
4. Step 3: Remaining n - idx elements ko rotate karo, taaki original order restore ho aur new value correct index par aa jaye.

Sabse important concept: Queue mein direct index par insert nahi kar sakte. Isliye pehle idx elements ko rotate karke target position front par laate hain, phir new element insert karke remaining elements rotate kar dete hain.


====================== Peek & Remove  [TC = O(N), SC = O(1)] ==============================
Remember:
- peek() → Remove → Check → Add back (every element).
- remove() → Remove → Check → Add back only if index doesn't match.

Important: Dono methods mein loop n times hi chalta hai, kyunki hum original Queue ke har element ko process kar rahe hain.
 */


package Queues;
import java.util.LinkedList;
import java.util.Queue;

public class TraversalInQueue {
    //Print queue without changing the original Queue order.
    private static void display(Queue<Integer> q){
        int n = q.size();                       // Store the initial size of Queue
        for(int i=1;i<=n;i++){
            System.out.print(q.peek()+" ");     // Print front element
            q.add(q.remove());                  // Move front element to the rear  //directly queue ko display nhi kar skte hai sirf front element ko hi display kar skte hai jo ki ek single element ko display karega to savi elements ko display karne ke liye bari-bari se front se element remove karege and rear me add karege. [Means: Print the front element, remove it from the front, and add it back to the rear. Repeat this process for the initial size of the Queue to display all elements without changing their original order.]
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10); q.add(20); q.add(30); q.add(40); q.add(50);
        display(q);
        addAtIndex(q,2,60);
        display(q);
    }

    //Insert a new element on given index in a Queue, without using an ArrayList.       =>Queue mein direct index access nahi hota, isliye hum remove() aur add() ki help se elements ko rotate karenge.
    private static void addAtIndex(Queue<Integer> q, int idx, int val) {
        if(idx<0 || idx> q.size()) {                //Base case
            System.out.println("Invalid Index!");
            return;
        }
        int n = q.size();
        if(idx<n){                                  // Step 1: Move elements before the given index to the rear.    //Checkmark =>agr index n se chota hai tavi ye kam karege
            for(int i=1; i<=idx; i++){
                q.add(q.remove());
            }
        }
        q.add(val);                                 // Step 2: Insert new element
        for(int i=1; i<=n-idx; i++){                // Step 3: Restore the remaining elements' order
            q.add(q.remove());
        }
    }

    //peek() – Get element at index
    private static int peek(Queue<Integer> q, int idx) {
        if(idx < 0 || idx >= q.size()) {
            System.out.println("Invalid Index!");
            return -1;
        }
        int n = q.size();
        int ans = -1;
        for(int i = 0; i < n; i++) {
            int temp = q.remove();
            if(i == idx) ans = temp;
            q.add(temp);
        }
        return ans;
    }

    //remove() – Remove element at index
    private static int remove(Queue<Integer> q, int idx) {
        if(idx < 0 || idx >= q.size()) {
            System.out.println("Invalid Index!");
            return -1;
        }
        int n = q.size();
        int ans = -1;
        for(int i = 0; i < n; i++) {
            int temp = q.remove();
            if(i == idx) ans = temp;        // Store element, don't add it back
            else q.add(temp);               // Add remaining elements back
        }
        return ans;
    }
}
