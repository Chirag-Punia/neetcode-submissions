class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        Map<Node, Node> cloneMap = new HashMap<>();
        Node temp = head;

        // Pass 1: create all cloned nodes
        while (temp != null) {
            cloneMap.put(temp, new Node(temp.val));
            temp = temp.next;
        }

        // Pass 2: wire next and random pointers using the map
        temp = head;
        while (temp != null) {
            Node copy = cloneMap.get(temp);
            copy.next = cloneMap.get(temp.next);       // null if temp.next is null
            copy.random = cloneMap.get(temp.random);   // null if temp.random is null
            temp = temp.next;
        }

        return cloneMap.get(head);
    }
}