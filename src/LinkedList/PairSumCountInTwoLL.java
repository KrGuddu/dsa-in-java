/* Question kya keh raha hai?
- Hame 2 sorted linked lists di gayi hain: head1 aur head2.
- Dono linked lists se aise pairs find karne hain jinka sum exactly x ke equal ho.
    Har pair mein:
    - Ek node head1 se select karna hai.
    - Ek node head2 se select karna hai.
    - Dono ki values ka sum x hona chahiye.
    - Aise total pairs ki count return karni hai.

Example:
List 1:  1 → 2 → 3 → 4 → null
List 2:  5 → 6 → 7 → 8 → null
x = 9

Possible pairs:
List1	List2	Sum
1	    8	    9
2	    7	    9
3	    6	    9
4	    5	    9

Total valid pairs = 4.
 */

package LinkedList;
import java.util.HashMap;

public class PairSumCountInTwoLL {
    //Incorrect code
    /*
        Mistake                         Problem                                                        Correction
        (i != null || j != null )       Ek pointer null hone par bhi loop continue ho sakta hai        Approach ke according loop condition lagao
        (i.data + j.data)               Null pointer exception aa sakta hai                            Null checks necessary hain
        (i = i.next; j = j.next)        Sirf same-position nodes compare honge                         Har possible pair consider karna hoga
        (return pair++)                 First match milte hi function return ho jayega                 Count increment karo, traversal continue rakho

        Ek important concept:
        return pair++;

        Iska matlab hai:
        1. Current pair return karo.
        2. Uske baad increment karo.
        Lekin function return hone ke baad increment ka koi use nahi hai.

        So, Correct counting: pair++;
     */
//    public int countPairs(Node head1, Node head2, int x) {
//        Node i=head1;
//        Node j=head2;
//        int pair=0;
//        while(i!=null || j!=null){
//            int sum=i.data + j.data;
//            if(sum==x) pair++;
//            i=i.next;
//            j=j.next;
//        }
//        return pair;
//    }


    //Correct approach: HashMap + Frequency Count   [TC: O(n + m) average, SC: O(n)]
    /* Ek linked list ki values HashMap mein store karenge aur doosri linked list traverse karke required complement find karenge.
        Steps:
        1. First linked list traverse karo.
        2. Har value ki frequency HashMap mein store karo.
        3. Second linked list traverse karo.
        4. Har node ke liye x - j.data calculate karo.
        5. HashMap mein required value ki frequency check karo.
        6. Frequency ko answer mein add karo.
        7. Total count return karo.

        # Important difference from wrong approach:
        - code dono lists ke same positions ke nodes compare kar raha tha. Lekin question kisi bhi node of List 1 ko kisi bhi node of List 2 ke saath pair banane ki permission deta hai.
        - Isliye HashMap mein frequency store karna useful hai. Ye duplicate values ko bhi correctly count karta hai.
     */
    public int countPairs(Node head1, Node head2, int x) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store frequency of first list
        Node i = head1;
        while (i != null) {
            map.put(i.data, map.getOrDefault(i.data, 0) + 1);
            i = i.next;
        }

        // Step 2: Find pairs using second list
        Node j = head2;
        int pair = 0;
        while (j != null) {
            int required = x - j.data;
            if (map.containsKey(required)) {
                pair += map.get(required);
            }
            j = j.next;
        }
        return pair;
    }
}