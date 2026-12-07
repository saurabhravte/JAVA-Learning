// Question "Flip the Linked List"

/* 


Easy
Linked list
Given the reference to the first node of a singly linked list, rearrange the list so that its order is reversed, and return the reference to the new first node.

Example:

Input: 1 → 2 → 3 → 4 → 5
Output: 5 → 4 → 3 → 2 → 1
Example:

Input: 10 → 20 → 30
Output: 30 → 20 → 10
Example:

Input: 7
Output: 7
The task requires adjusting the pointers of each node so that they point to the previous node in the original sequence, effectively flipping the direction of the list without creating new nodes.

Constraints

1 ≤ N ≤ 10^5 (where N is the number of nodes in the list)
Each node holds an integer value
Must reverse the list in O(N) time using O(1) auxiliary space
The list can be empty (head = null) or contain a single node
*/

class Solution {
    /**
     * Reverses the singly linked list.
     *
     * @param head the head node of the linked list (may be null for empty list)
     * @return the new head of the reversed list (null if the list was empty)
     */
    public ListNode flipLinkedList(ListNode head) {
        // Your implementation goes here.
        // Update each node's `next` reference to point to the previous node.
        // return null; // placeholder

        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}

// Definition for singly-linked list (provided by the testing environment).
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; }
}