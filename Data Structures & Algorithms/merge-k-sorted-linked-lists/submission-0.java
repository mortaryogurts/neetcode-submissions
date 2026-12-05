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
    public ListNode mergeKLists(ListNode[] lists) {
        // if(lists.isEmpty() || lists == null) return lists;

        ListNode dummy = new ListNode(0);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int i = 0; i<lists.length; i++){
            ListNode curr = lists[i];
            while(curr!=null){
                minHeap.offer(curr.val);
                curr = curr.next;
            }
        }
        ListNode temp = dummy;
        while(!minHeap.isEmpty()){
            temp.next = new ListNode(minHeap.poll());
            temp = temp.next;
        }

        return dummy.next;
    }
}
