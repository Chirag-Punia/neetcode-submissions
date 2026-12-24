/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        int linked_len = 0;
        while (temp != null) {
            linked_len++;
            temp = temp.next;
        }
        int abc = linked_len - n;
        ListNode prev = null;
        ListNode curr = head;
        int i = 0;
        while (curr != null) {
            ListNode next = curr.next;
            if (i == abc) {
                curr.next = null;
                if(prev == null){
                    return next;
                }
                prev.next = next;
                return head;
            }
            prev = curr;

            curr = next;
            i++;
        }
        return head;
    }
}
