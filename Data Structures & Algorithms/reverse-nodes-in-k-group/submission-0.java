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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null) return null;

        ListNode newHead = null;
        ListNode prevNode = null;
        ListNode nextNode = null;
        ListNode kthNode = null;
        ListNode temp = head;

        while(temp!=null){
            kthNode = findKthNode(temp, k);

            if(kthNode==null){
                if(prevNode!=null) prevNode.next = temp;
                break;
            }

            nextNode = kthNode.next;
            kthNode.next = null;

            reverseList(temp);

            if(temp == head){
                newHead = kthNode;
            }else{
                prevNode.next = kthNode;
            }

            prevNode = temp;
            temp = nextNode;
        }

        return newHead;
    }


    ListNode reverseList(ListNode head){
        if (head == null) return null;
        if (head.next == null) return head;

        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    ListNode findKthNode(ListNode head, int k){
        var c = k - 1;
        var temp = head;
        while(temp!=null && c > 0){
            c--;
            temp = temp.next;
        }
        return temp;
    }


    
}
