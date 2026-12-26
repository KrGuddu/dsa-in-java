/*
### Circular Queue using Array implementation
Means: Circular Queue using Array Implementation = Array ki help se Circular Queue data structure banana aur uske operations(add, remove, peek, display) implement karna.

# Circular Queue kya hai?
- Queue ek linear data structure hai jo FIFO (First In First Out) principle follow karta hai.
- Matlab jo element sabse pehle insert hua, woh sabse pehle remove hoga.
- Circular Queue mein array ke last index par pahunchne ke baad hum wapas index 0 par aa sakte hain.


Normal Queue (FIFO) mein insertion rear se aur deletion front se hota hai. Circular Queue mein bhi same FIFO principle follow hota hai, lekin array ke last index par pahunchne ke baad hum wapas index 0 par aa sakte hain.
Isse array ki empty spaces reuse ho jaati hain.

## Role of Variables
Variable	    Meaning
arr	            Elements store karta hai
f	            Front element ka index
r	            Next insertion ka index
size	        Total elements currently present

Important: r rear element ka index nahi, balki next insertion position ka index hai.

# Role for Remember
- f = Front element ka index.
- r = Next element insert hone ka index.
- size = Queue mein currently kitne elements hain.
- arr.length = Total capacity.
- r aur f array ke end par pahunchne ke baad wapas 0 par aa jaate hain.

Example ke liye capacity = 4 rakhenge.
Array Index:     0      1      2      3
               +------+------+------+------+
Array:         |      |      |      |      |
               +------+------+------+------+
                  ↑
                f, r
f = 0
r = 0
size = 0

*/


/*
1. add(int val) – Element insert karna
Example: q.add(10)

Step 1: Check condition: if (size == arr.length)
    size = 0
    arr.length = 4
    0 == 4  --> false

    Queue full nahi hai, aage execute hoga.

Step 2: Execute: arr[r++] = val;
    Is line ko do parts mein samjho:
    1. arr[r] = val → Current rear index par value insert hogi.
    2. r++ → Rear index 1 se increment hoga.

    Initially:
    r = 0
    val = 10

    Insertion: arr[0] = 10

    Before: r = 0
    After:  r = 1


Diagram:
    Index:           0      1      2      3
                   +------+------+------+------+
    Array:         |  10  |      |      |      |
                   +------+------+------+------+
                      ^       ^
                      |       |
                      f       r
    f = 0
    r = 1
    size = 0


Step 3: Check: if (r == arr.length) r = 0;
    r = 1
    arr.length = 4
    1 == 4 --> false


Step 4: size++;
    size = 0 + 1 = 1

    Final state:
    Array: [10, _, _, _]

    f = 0
    r = 1
    size = 1


Ab next insertion: q.add(20)
    Same code execute hoga: arr[r++] = val;

    Currently r = 1, so:
    arr[1] = 20
    r = 2
    size = 2

    Index:           0      1      2      3
                   +------+------+------+------+
    Array:         |  10  |  20  |      |      |
                   +------+------+------+------+
                      ^      ^
                      |      |
                      f      r (next insertion)

    f = 0
    r = 2
    size = 2

Ab q.add(30)
    arr[2] = 30
    r = 3
    size = 3

    Index:           0      1      2      3
                   +------+------+------+------+
    Array:         |  10  |  20  |  30  |      |
                   +------+------+------+------+
                      ^                    ^
                      |                    |
                      f                    r
    f = 0
    r = 3
    size = 3


Ab q.add(40)
    arr[r++] = val;

    Currently r = 3.
    arr[3] = 40

    r = 3 + 1 = 4

    Ab ye condition check hogi: if (r == arr.length) r = 0;

    r = 4
    arr.length = 4
    4 == 4 --> true
    r = 0

    Then: size++; // 4

    Diagram:
    Index:           0      1      2      3
                   +------+------+------+------+
    Array:         |  10  |  20  |  30  |  40  |
                   +------+------+------+------+
                      ^      |
                      |      |
                      f      +------------------+
                                                 |
                      r <------------------------+

    f = 0
    r = 0
    size = 4

Important: r = 0 hone ka matlab ye nahi ki Queue empty hai. Queue full hai.

Agar ab q.add(50) karoge: if (size == arr.length)
    4 == 4 --> true
    Output: Queue is FULL!
    Koi insertion nahi hoga.

# add() ka complete summary
Insertion	    Insert index	    New r	    New size
add(10)	        0	                1	        1
add(20)	        1	                2	        2
add(30)	        2	                3	        3
add(40)	        3	                0	        4

Circular movement: 0 → 1 → 2 → 3 → 0 → 1 ...
*/


/*
2. remove() – Front se element delete karna
Is method ko samajhne ke liye maan lo Queue mein ye elements hain:
Index:           0      1      2      3
               +------+------+------+------+
Array:         |  10  |  20  |  30  |  40  |
               +------+------+------+------+

f = 0
r = 0
size = 4

Step 1: Check Queue empty hai ya nahi
        if (size == 0)

        size = 4
        4 == 0 --> false
        Aage execute hoga.

Step 2: Front element ko store karna
        int frontVal = arr[f];

        Currently: f = 0
        frontVal = arr[0]
        frontVal = 10

        Diagram:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |  40  |
                       +------+------+------+------+
                          ^
                          |
                          f
        frontVal = 10

        Dhyan do: Is line se array ka element physically delete nahi hota. Sirf uski value frontVal variable mein store hoti hai.


Step 3: Front ko next index par move karna: f++;
        Before: f = 0
        After:  f = 1

        Diagram:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |  40  |
                       +------+------+------+------+
                                 ^
                                 |
                                 f
        frontVal = 10
        Ab Queue ka logical front 20 ho gaya.

Step 4: Circular condition check karna
        if (f == arr.length) f = 0;

        f = 1
        arr.length = 4
        1 == 4 --> false

Step 5: Size decrease karna
        size--;

        size = 4 - 1 = 3


Step 6: Return value
        return frontVal;
        Output: 10

        Final logical Queue:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |  40  |
                       +------+------+------+------+
                                 ^
                                 |
                                 f
        f = 1
        r = 0
        size = 3

        Queue = 20 -> 30 -> 40
        Notice: Array mein 10 abhi bhi present hai, lekin woh Queue ka part nahi hai.

Ab ek aur remove() karo
        Currently:
        f = 1
        r = 0
        size = 3

        Execution: frontVal = arr[f];
        frontVal = arr[1] = 20

        Then:
        f++;       // f = 2
        size--;    // size = 2

        Return: 20

        Final:
            Array: [10, 20, 30, 40]
            f = 2
            r = 0
            size = 2
            Queue = 30 -> 40


Circular movement in remove()
        Ab ek important situation dekho.

        Maan lo:
            Array: [10, 20, 30, 40]
            f = 3
            r = 3
            size = 4

        Remove call:
        int frontVal = arr[f];
        frontVal = arr[3] = 40

        Then: f++;
        f = 4

        But array ka last valid index 3 hai.
        Isliye: if (f == arr.length) f = 0;
        Now: f = 0
        Then: size--; // size = 3

        Diagram:
        Before remove:

        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |  40  |
                       +------+------+------+------+
                                                     ^
                                                     |
                                                     f
        After remove:

        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |  40  |
                       +------+------+------+------+
                          ^
                          |
                          f

        Removed element = 40
        f = 0
        size = 3

        remove() ka main logic: Element ko return karo, front ko aage move karo aur size decrease karo. Physical array shifting nahi hoti.
*/


/*
3. peek() – Front element ko dekhna
        Maan lo:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  50  |  20  |  30  |  40  |
                       +------+------+------+------+
                                 ^
                                 |
                                 f
        f = 1
        r = 1
        size = 4

Step 1: Check empty condition:
        if (size == 0)
        4 == 0 --> false


Step 2: Execute
        return arr[f];
        f = 1
        arr[f] = arr[1] = 20
        Output: 20


Important: peek() ke baad koi variable change nahi hota.
        Before peek:
            f = 1
            r = 1
            size = 4

        After peek:
            f = 1
            r = 1
            size = 4


        Array bhi same rahega:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  50  |  20  |  30  |  40  |
                       +------+------+------+------+
                                 ^
                                 |
                                 f

## remove() vs peek()
        remove()	                                    peek()
        Front element return karta hai	                Front element return karta hai
        f change hota hai	                            f same rehta hai
        size-- hota hai	                                Size same rehta hai
        Element logically remove hota hai	            Element remove nahi hota
*/


/*
4. display() – Queue ke saare elements print karna
Is method mein hum array ko modify nahi karte. Sirf Queue ke elements print karte hain.

Iske 2 cases hain.
Case 1: f < r (Continuous elements)
        Maan lo: q.add(10); q.add(20); q.add(30);

        Current state:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |      |
                       +------+------+------+------+
                          ^                    ^
                          |                    |
                          f                    r

        f = 0
        r = 3
        size = 3

        Condition:
        if (f >= r)
        0 >= 3 --> false

        Isliye else execute hoga.

Step 1: For loop execute hoga
        Initially: i = f = 0

        Ab har iteration dekho:
        Iteration 1:
            i = 0

            0 < 3 --> true

            arr[0] = 10

            Print: 10
            i++ --> 1


        Iteration 2:
            i = 1

            1 < 3 --> true

            arr[1] = 20

            Print: 20
            i++ --> 2


        Iteration 3:
            i = 2

            2 < 3 --> true

            arr[2] = 30

            Print: 30
            i++ --> 3


        Iteration 4:
        i = 3
        3 < 3 --> false
        Loop stop!


Output: 10 20 30


Diagram – Loop traversal
        Array:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  10  |  20  |  30  |      |
                       +------+------+------+------+
                          ^      ^      ^
                          |      |      |
                          1      2      3
                          |      |      |
                          +------+------+
                             Traversal
        f = 0
        r = 3

        Loop: i = 0 to 2


Yahan i < r kyun use kiya?
Because r next insertion position hai, Queue ka last element nahi.

Last element ka index r - 1 hai.


Case 2: f >= r (Circular elements)
        Ab maan lo Queue mein pehle 10, 20, 30 insert kiye, phir 10 aur 20 remove kiye aur 40, 50 insert kiye.

        Operations: q.add(10); q.add(20); q.add(30);
                    q.remove(); // 10 remove        q.remove(); // 20 remove
                    q.add(40); q.add(50);


        Current array:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  50  |  30  |  40  |      |
                       +------+------+------+------+
                          ^             ^
                          |             |
                          r             f

        f = 2
        r = 1
        size = 3

        Logical Queue: 30 -> 40 -> 50

        Notice:
        - f = 2
        - r = 1

        Condition: if (f >= r)
                   2 >= 1 --> true

        Ab if ke andar ke dono loops execute honge.

First for loop: Front to array end
        for (int i = f; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }


        Initially:
        i = f = 2
        arr.length = 4


        Iteration 1:
            i = 2

            2 < 4 --> true

            arr[2] = 40

            Print: 40
            i++ --> 3


        Iteration 2:
            i = 3

            3 < 4 --> true

            arr[3] = Empty slot

            i++ --> 4


        Yahan ek correction important hai: is particular example mein array index 3 empty hai, jabki Queue ka logical front 30 hai at index 1? Nahi, is example ka state inconsistent hoga because after two removals, front 2; after add 40 and 50, positions 3 and 0 fill honge.
        Correct state is:
        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  50  |  20  |  30  |  40  |
                       +------+------+------+------+
                          ^             ^
                          |             |
                          r             f

        f = 2
        r = 1
        size = 3
        Logical Queue = 30 -> 40 -> 50


        Ab first loop:
        i = 2

        arr[2] = 30
        Print: 30

        i = 3

        arr[3] = 40
        Print: 40

        i = 4

        4 < 4 --> false
        Stop!


        Output so far: 30 40


Second for loop: Array beginning to rear - 1
        for (int i = 0; i < r; i++) {
            System.out.print(arr[i] + " ");
        }


        Initially:
            i = 0
            r = 1


        Iteration 1:
            i = 0

            0 < 1 --> true

            arr[0] = 50

            Print: 50

            i++ --> 1


        Iteration 2:
            i = 1

            1 < 1 --> false

            Loop stop!


Final output: 30 40 50
*/


/*
### Complete circular traversal diagram
        Array:

        Index:           0      1      2      3
                       +------+------+------+------+
        Array:         |  50  |  20  |  30  |  40  |
                       +------+------+------+------+
                          ^             ^
                          |             |
                          r             f

        Logical traversal:
                         +------------------+
                         |                  |
                         v                  |
                       [50]               [30]
                                          |
                                          v
                                        [40]
                                          |
                                          +-----> Back to [50]

        Correct Queue Order:
        [30] -----> [40] -----> [50]

        First Loop:
        i = 2 -> arr[2] = 30
        i = 3 -> arr[3] = 40

        Second Loop:
        i = 0 -> arr[0] = 50

        Final Output:
        30 40 50


Note: Array mein index 1 par 20 purani value hai, lekin woh Queue ka part nahi hai. Isliye print nahi hoga.


### Complete execution trace of main() method
Operation	        Array	                f	    r	    size
Initially	        [_, _, _, _]	        0	    0	    0
add(10)	            [10, _, _, _]	        0	    1	    1
add(20)	            [10, 20, _, _]	        0	    2	    2
add(30)	            [10, 20, 30, _]	        0	    3	    3
remove()	        [10, 20, 30, _]	        1	    3	    2
add(40)	            [10, 20, 30, 40]	    1	    0	    3
add(50)	            [50, 20, 30, 40]	    1	    1	    4


### Final Queue
    Physical Array:

    Index:           0      1      2      3
                   +------+------+------+------+
    Array:         |  50  |  20  |  30  |  40  |
                   +------+------+------+------+
                             ^      ^      ^
                             |      |      |
                             f      |      |
                                    +------+

    r = 1
    f = 1
    size = 4

    Logical Queue:
    20 -> 30 -> 40 -> 50

    Output:
    10 20 30
    10
    20 30
    20 30 40 50


### Interview Notes
Method	            Main working
add()	            arr[r++] = val
remove()	        frontVal = arr[f], then f++
peek()	            return arr[f]
display()	        f se r-1 tak logical elements print


Aur yaad rakho: Circular Queue mein elements ko shift nahi karna padta. Sirf front aur rear indexes move karte hain. Isi wajah se add() aur remove() dono O(1) hain.

 */


package Queues;

class CircularQueue {
    private int[] arr;                                  // Queue elements store karne ke liye array
    private int f;                                      // Front index: jahan se element remove/peek hoga
    private int r;                                      // Rear index: jahan next element insert hoga
    private int size;                                   // Queue mein currently kitne elements hain
    CircularQueue(int capacity) {                       // Constructor: Queue ki capacity set karta hai
        arr = new int[capacity];
    }

    void add(int val) {                                 // Insert element at rear
        if (size == arr.length) {                       // Check whether queue is full
            System.out.println("Queue is FULL!");
            return;
        }
        arr[r++] = val;                                 // Element insert karo, then rear ko increment karo
        if (r == arr.length) r = 0;                     // Agar rear array ke end par pahunch gaya, toh wapas index 0 par le aao
        size++;                                         // Queue ka size increase karo
    }
    int remove() {                                      // Remove element from front
        if (size == 0) {                                // Check whether queue is empty
            System.out.println("Queue is EMPTY!");
            return -1;
        }
        int frontVal = arr[f];                          // Front element store karo
        f++;                                            // Front ko next index par move karo
        if (f == arr.length) f = 0;                     // Agar front array ke end par pahunch gaya, toh wapas index 0 par le aao
        size--;                                         // Queue ka size decrease karo
        return frontVal;
    }
    int peek() {                                        // Return front element without removing it
        if (size == 0) {
            System.out.println("Queue is EMPTY!");
            return -1;
        }
        return arr[f];                                  // Front element return karo
    }
    void display() {                                    // Display queue elements from front to rear
        if (size == 0) return;                          // Empty queue mein kuch print nahi hoga
        if (f >= r) {                                   // Case 1: Queue circular ho chuki hai, Elements array ke end aur beginning dono jagah ho sakte hain
            for (int i=f; i<arr.length; i++) {          // Front se array ke last index tak print karo
                System.out.print(arr[i] + " ");
            }
            for (int i=0; i<r; i++) {                   // Array ke beginning se rear - 1 tak print karo
                System.out.print(arr[i] + " ");
            }
        }
        else {                                          // Case 2: Elements continuous hain
            for (int i=f; i<r; i++) {                   // Front se rear - 1 tak print karo
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }
}

public class CircularArray {
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(4);
        q.add(10);
        q.add(20);
        q.add(30);

        q.display();
        System.out.println(q.remove());
        q.display();

        q.add(40);
        q.add(50);
        q.display();

//        int[] a = q.arr;          //This is for verification   //Isme ek a name ka array banaya and uske under q array ka acess de diya and for each loop se harek elements ko print kar diya.
//        for(int ele : a) System.out.print(ele+" ");
    }
}

