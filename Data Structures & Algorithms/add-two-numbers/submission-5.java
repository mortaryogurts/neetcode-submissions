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
        ListNode t1 = l1;
        ListNode t2 = l2;
        ListNode lSum = new ListNode(0);
        ListNode tempSum = lSum;
        int carry = 0;
        while (t1 != null && t2 != null) {
            int sum = t1.val + t2.val;
            if (sum< 10) {
                tempSum.next = new ListNode(sum + carry);
                carry = 0;
            } else {
                tempSum.next = new ListNode((sum + carry)%10);
                carry = 1;
            }
            tempSum = tempSum.next;
            t1 = t1.next;
            t2 = t2.next;
        }
        
        while(t1!=null){
            tempSum.next = new ListNode((t1.val + carry)%10);
            if(t1.val + carry < 10) carry = 0;
            t1 = t1.next;
            tempSum = tempSum.next;
        }
        while(t2!=null){
            tempSum.next = new ListNode((t2.val+ carry)%10);
            if(t2.val + carry < 10) carry = 0;

            t2 = t2.next;
            tempSum = tempSum.next;
        } 
        if (carry != 0) {
            tempSum.next = new ListNode(carry);
        }
        return lSum.next;
    }
}
