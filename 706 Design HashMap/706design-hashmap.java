class MyHashMap {
    private static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private final int BUCKET_SIZE = 769;
    private Node[] buckets;

    public MyHashMap() {
        buckets = new Node[BUCKET_SIZE];
    }
    private int getHash(int key) {
        return Integer.hashCode(key) % BUCKET_SIZE;
    }
    
    public void put(int key, int value) {
        int index = getHash(key);
        
        if (buckets[index] == null) {
            buckets[index] = new Node(-1, -1);
        }
        
        Node prev = find(buckets[index], key);
        
        if (prev.next == null) {
            prev.next = new Node(key, value);
        } else {
            prev.next.value = value;
        }
    }
    
    public int get(int key) {
        int index = getHash(key);
        
        if (buckets[index] == null) {
            return -1;
        }
        
        Node prev = find(buckets[index], key);
        return prev.next == null ? -1 : prev.next.value;
    }
    
    public void remove(int key) {
        int index = getHash(key);
        
        if (buckets[index] == null) {
            return;
        }
        
        Node prev = find(buckets[index], key);
        if (prev.next != null) {
            prev.next = prev.next.next;
        }
    }
    
    private Node find(Node bucket, int key) {
        Node prev = null;
        Node curr = bucket;
        
        while (curr != null && curr.key != key) {
            prev = curr;
            curr = curr.next;
        }
        return prev;
    }
}