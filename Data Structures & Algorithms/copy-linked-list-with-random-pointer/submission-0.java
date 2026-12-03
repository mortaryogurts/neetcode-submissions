/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node, Node> randomPointers = new HashMap<>();
        
        Node temp = head;
        while(temp!=null){
            randomPointers.put(temp, new Node(temp.val));
            temp = temp.next;
        }

        temp = head;
        
        while(temp!=null){
            Node copy = randomPointers.get(temp);
            copy.next = randomPointers.get(temp.next);
            copy.random = randomPointers.get(temp.random);
            temp = temp.next;
        }

        return randomPointers.get(head);







        
    }
}
