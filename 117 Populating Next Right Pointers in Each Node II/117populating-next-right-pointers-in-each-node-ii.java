class Solution {
    public Node connect(Node root) {
        Node curr = root;
        
        while (curr != null) {
            Node dummyHead = new Node(0);
            Node tail = dummyHead;
            
            while (curr != null) {
                if (curr.left != null) {
                    tail.next = curr.left;
                    tail = tail.next;
                }
                if (curr.right != null) {
                    tail.next = curr.right;
                    tail = tail.next;
                }
                curr = curr.next; 
            }
            
            curr = dummyHead.next;
        }
        
        return root;
    }
}