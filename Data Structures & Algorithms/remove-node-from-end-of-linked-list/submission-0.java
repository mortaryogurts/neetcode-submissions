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
        int count = 0;

        while(temp!=null){
            count++;
            temp = temp.next;
        }

        int toRemove = count - n;
        if(toRemove == 0){
            return head.next;
        }
        count = 0;
        temp = head;
        while(count+1!=toRemove){
            count++;
            temp = temp.next;
        }

        temp.next = temp.next.next;

        return head;

    }
}
