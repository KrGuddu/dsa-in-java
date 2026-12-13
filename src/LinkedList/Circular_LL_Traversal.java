/* Question Requirement: Ek circular linked list ka head diya hai. Hame linked list ke saare nodes ko traverse karke unka data print karna hai.
Simple words mein:
- Linked List ke first node se traversal start karna hai.
- Har node ka data print karna hai.
- Last node ke baad null nahi hota, balki last node ka next dobara head ko point karta hai.
- Isliye traversal tab stop karna hai jab hum dobara head par pahunch jaayein.

# Circular Linked List kya hoti hai?
Example:    head
             |
             v
            10 -> 20 -> 30 -> 40
            ^                 |
            |_________________|

Yahan:
- Node 10 ka next = 20
- Node 20 ka next = 30
- Node 30 ka next = 40
- Node 40 ka next = 10 (head)
Important: Circular Linked List mein last node ka next = null nahi hota.

# Expected Output kya hai?
Suppose input linked list:     10 -> 20 -> 30 -> 40
                                ^                 |
                                |_________________|

Then, Expected output: 10 20 30 40
Question ye expect nahi karta: 10 20 30 40 10 20 30 ...

Matlab har node ko exactly ek baar print karna hai.

## Logic of both method
Method 1: First node ko separately print karo
Logic:
    1. Sabse pehle head.data print karo.
    2. temp = head.next se second node par jao.
    3. Jab tak temp != head hai:
       - Current node print karo.
       - temp ko next node par move karo.
    4. Jaise hi temp == head ho, loop stop.

Dry run:
    Step	temp	    Print	                    Condition
    1	    20	        10 already printed	        20 != 10
    2	    20	        20	                        20 != 10
    3	    30	        30	                        30 != 10
    4	    40	        40	                        40 != 10
    5	    10	        Nothing	                    10 == 10, stop

Method 2: Last node ko separately print karo
Logic:
    1. temp = head se first node par start karo.
    2. Jab tak current node ka next, head ke equal nahi hota:
       - Current node print karo.
       - Next node par move karo.
    3. Jab last node par pahunch jao, loop stop.
    4. Last node ko separately print karo.

Dry run:
    Step	temp	    temp.next	        Action
    1	    10	        20	                Print 10
    2	    20	        30	                Print 20
    3	    30	        40	                Print 30
    4	    40	        10	                Stop loop
    5	    40	        -	                Print 40


## Dono methods mein difference
    Point	                Method 1	                Method 2
    Starting point	        head.next	                head
    First node	            Separately print	        Loop mein print
    Last node	            Loop mein print	            Separately print
    Stop condition	        temp != head	            temp.next != head
    Traversal	            One complete cycle	        One complete cycle

- Dono methods correct hain.

## Edge Cases
    Input	                Output
    10 → 10	                10
    10 → 20 → 10	        10 20
    10 → 20 → 30 → 10	    10 20 30

Single-node circular linked list mein head.next=head hota hai. Dono methods correctly ek hi node print karenge.

## Complexity Analysis
TC: O(N)	=>Har node exactly once visit hota hai
AS: O(1)	=>Sirf ek extra pointer temp use ho raha hai

## Interview mein main concept kya yaad rakhna hai?
Circular Linked List traversal ka sabse important concept:
- Normal Linked List: while (temp != null)
- Circular Linked List: while (temp != head)
  Ya: while (temp.next != head)


Normal Linked List mein termination null se hota hai, jabki Circular Linked List mein termination wapas head par pahunchne se hota hai.
My recommendation: Method 1 yaad rakho. Iska logic simple hai: first node print karo, phir baaki nodes ko tab tak print karo jab tak dobara head na mil jaaye.
 */


/* ============================ Circular Linked-List ===============================================
--------------------------- Mathematical formula ------------------------------
Circular Linked List: Circular Linked List ke questions solve karte waqt kuch important rules yaad rakho. Ye traversal, insertion, deletion, searching aur reversing sab mein kaam aayenge.

1. Basic Structure:
head → node → node → node → ... → node → node → tail
               ↑                                  |
               |__________________________________|

- Last node ka next = head hota hai.
- Kisi bhi node ka next normally null nahi hota (valid non-empty circular list mein).
- head first node ko point karta hai.
- Traversal ek complete cycle ke baad dobara head par aata hai.

2. Most Important Conditions
    Purpose	                    Condition
    Check empty list	        head == null
    Check single node	        head.next == head
    Traversal	                temp != head
    Reach last node	            temp.next == head
    Last node	                last.next == head
    Single node deletion	    head.next == head


3. Traversal: 2-Methods
Method 1: First node separately print
Method 2: Last node separately print

4. Find Last Node: Circular Linked List mein last node find karne ke liye temp.next == head condition use hoti hai.

5. Important Edge Cases
Har operation likhte waqt in cases ko consider karo:
    Case	                Linked List
    Empty	                head = null
    Single node	            10 → 10
    Two nodes	            10 → 20 → 10
    Multiple nodes	        10 → 20 → 30 → 10


6. Circular vs Normal Linked List
    Feature	                    Singly Linked List	        Circular Linked List
    Last node next	            null	                    head
    Traversal stop	            temp == null	            temp == head
    Last node condition	        temp.next == null	        temp.next == head
    Infinite loop risk	        Low	                        High
    Single node	                next = null	                next = head


7. Common Coding Mistakes
Mistake 1: Using normal linked list condition
           while (temp != null)            =>Circular list mein ye infinite loop kar sakta hai.

Mistake 2: Forgetting empty list
           if (head == null) return;       =>head.data access karne se pehle check karo.

Mistake 3: Infinite traversal
           Har traversal mein termination condition carefully likho. head par wapas aane ke baad loop stop hona chahiye.


## Quick Revision Cheat Sheet
1. Empty list       [head == null]
2. Single node      [head.next == head]
3. Traverse complete list
    Node temp = head;
    do {
        // Process current node
        temp = temp.next;
    } while (temp != head);


4. Find last node
    Node temp = head;
    while (temp.next != head) {
        temp = temp.next;
    }

5. Last node     [temp.next == head]

Important: do-while Circular Linked List traversal ke liye particularly useful hai, kyunki ye body ko at least ek baar execute karta hai. Isliye single-node list bhi correctly handle hoti hai (empty list ka check phir bhi zaroori hai).

-----------
## Traversal ka universal formula
    if (head == null) return;
    Node temp = head;
    do {
        // Process current node
        temp = temp.next;
    } while (temp != head);


## Most important concept
Normal Linked List                  => [temp != null]
Circular Linked List                => [temp != head]
Circular Linked List - Last node    => [temp.next == head]


---------------- Circular linked-list -----------
1. Number of Nodes (N) : Agar head se traversal karke dobara head par pahunchte hain, toh jitne nodes visit hue wahi total nodes hain.
N = Total nodes visited

2. Circular Traversal – Position Formula
Agar starting position 1 hai aur hame k steps move karna hai:
New Position = ((i-1+k) mod N)+1

Where:
- i = Current position
- k = Number of steps
- N = Total nodes

Example: 5 nodes hain, position 4 se 3 steps aage jaana hai.
New position = ((4-1+3) mod 5)+1
             = 2
3. Circular Linked List – Important Modulo Formula
Position = (k modN)

Zero-based indexing mein k steps move karne ke liye.

Example: N = 5, k = 12
12 mod 5 = 2

Matlab 12 steps move karna aur 2 steps move karna equivalent hai.

4. Circular Linked List Coding Cheat Sheet
    Operation	                                Important formula / condition
    Empty list	                                head == null
    Single node	                                head.next == head
    Last node	                                temp.next == head
    Traversal stop	                            temp == head
    Position after k steps (0-based)	        k % N
    Next position (1-based)	                    (i % N) + 1
    Previous position (1-based)	                ((i - 2 + N) % N) + 1

Note: Ye modulo formulas circular indexing ke liye hain. Normal insertion/deletion mein pointer manipulation bhi karna hota hai.

5. Ek important question
Kya tumne jo formula suna tha, woh Josephus Problem wala tha?
J(n,k) = (J(n-1,k)+k)\bmod n


Ye Circular Linked List ka famous application hai, jisme har k-th person eliminate hota hai.

 */


package LinkedList;
public class Circular_LL_Traversal {
    public void printList(Node head) {
        //1st method    [Firstly print 1st-node separately then print remaining all nodes]      [TC: O(N), AS: O(1)]
//         System.out.print(head.data+" ");       //print 1st-node
//         Node temp = head.next;
//         while(temp!=head){
//             System.out.print(temp.data+" ");   //print remaining all nodes
//             temp = temp.next;
//         }

        //2nd method    [Firstly print all nodes(exclude last node) then print last node separately]    [TC: O(N), AS: O(1)]
//        Node temp = head;
//        while(temp.next!=head){
//            System.out.print(temp.data+" ");    //print all nodes(exclude last node)
//            temp = temp.next;
//        }
//        System.out.print(temp.data+" ");        //print last node
    }
}



//Ref: [https://www.nxtwave.in/blog/articles/circular-linked-list-in-data-structure]