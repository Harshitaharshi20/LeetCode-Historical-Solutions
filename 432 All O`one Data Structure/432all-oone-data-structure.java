import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {

    private static class Node {
        int count;
        Set<String> keys;
        Node prev;
        Node next;

        Node(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    private final Map<String, Node> keyToNode;
    private final Node head; // dummy head: head.next is min count node
    private final Node tail; // dummy tail: tail.prev is max count node

    public AllOne() {
        keyToNode = new HashMap<>();
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        if (!keyToNode.containsKey(key)) {
            Node target;
            if (head.next != tail && head.next.count == 1) {
                target = head.next;
            } else {
                target = new Node(1);
                insertAfter(head, target);
            }
            target.keys.add(key);
            keyToNode.put(key, target);
            return;
        }

        Node curr = keyToNode.get(key);
        int nextCount = curr.count + 1;
        Node target;

        if (curr.next != tail && curr.next.count == nextCount) {
            target = curr.next;
        } else {
            target = new Node(nextCount);
            insertAfter(curr, target);
        }

        target.keys.add(key);
        keyToNode.put(key, target);
        removeKeyFromNode(curr, key);
    }

    public void dec(String key) {
        Node curr = keyToNode.get(key);
        int newCount = curr.count - 1;

        if (newCount == 0) {
            keyToNode.remove(key);
        } else {
            Node target;
            if (curr.prev != head && curr.prev.count == newCount) {
                target = curr.prev;
            } else {
                target = new Node(newCount);
                insertAfter(curr.prev, target);
            }
            target.keys.add(key);
            keyToNode.put(key, target);
        }

        removeKeyFromNode(curr, key);
    }

    public String getMaxKey() {
        if (tail.prev == head) {
            return "";
        }
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) {
            return "";
        }
        return head.next.keys.iterator().next();
    }

    private void insertAfter(Node prevNode, Node newNode) {
        Node nextNode = prevNode.next;
        newNode.prev = prevNode;
        newNode.next = nextNode;
        prevNode.next = newNode;
        nextNode.prev = newNode;
    }

    private void removeKeyFromNode(Node node, String key) {
        node.keys.remove(key);
        if (node.keys.isEmpty()) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }
}