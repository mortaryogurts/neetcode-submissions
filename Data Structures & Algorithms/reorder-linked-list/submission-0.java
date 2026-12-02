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
    public void reorderList(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        ListNode rev = reverseList(slow.next);
        slow.next = null;
        ListNode temp1 = head;
        ListNode temp2 = rev;

        while(temp2!=null){
            ListNode nxt1 = temp1.next;
            ListNode nxt2 = temp2.next;

            temp1.next = temp2;
            temp2.next = nxt1;
            temp1 = nxt1;
            temp2 = nxt2;
        }

        
    }

    ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        
        
        while(curr!=null){
            ListNode nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
            
        }

        return prev;
    }

    
}
