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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode iterator_l1 = l1;
        ListNode iterator_l2 = l2;
        ListNode ans = new ListNode(-1);
        ListNode temp = ans;
        int carry = 0;
        ListNode n = new ListNode(-1);
        while(iterator_l1 != null && iterator_l2 != null){
            int sum = iterator_l1.val + iterator_l2.val + carry;
            carry = 0;
            if(sum <= 9){
                n = new ListNode(sum);
            }
            else{
                n = new ListNode(sum%10);
                carry = sum / 10;
            }
            ans.next = n;
            ans = ans.next;
            iterator_l1 = iterator_l1.next;
            iterator_l2 = iterator_l2.next;
        }

        while(iterator_l1 != null){
            int sum = iterator_l1.val + carry;
            carry = 0;
            if(sum <= 9){
                n = new ListNode(sum);
            }
            else{
                n = new ListNode(sum%10);
                carry = sum / 10;
            }
            ans.next = n;
            ans = ans.next;
            iterator_l1 = iterator_l1.next;
        }
        while(iterator_l2 != null){
            int sum = iterator_l2.val + carry;
            carry = 0;
            if(sum <= 9){
                n = new ListNode(sum);
            }
            else{
                n = new ListNode(sum%10);
                carry = sum / 10;
            }
            ans.next = n;
            ans = ans.next;
            iterator_l2 = iterator_l2.next;
        }
        if(carry != 0){
            n = new ListNode(carry);
            ans.next = n;
        }

        return temp.next;
    }
}
