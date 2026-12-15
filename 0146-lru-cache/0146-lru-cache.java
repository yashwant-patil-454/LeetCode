class LRUCache {

    private Map<Integer, Node> map;
    private Node head;
    private Node tail;
    private int capacity;

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }

        removeNode(node);
        addNodeAfterHead(node);

        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);

        if (node != null) {
            node.value = value;

            removeNode(node);
            addNodeAfterHead(node);

        } else {

            Node newNode = new Node(key, value);

            map.put(key, newNode);

            addNodeAfterHead(newNode);

            if (map.size() > capacity) {

                Node lru = tail.prev;

                removeNode(lru);

                map.remove(lru.key);
            }
        }
    }

    void removeNode(Node node) {
        Node next = node.next;
        Node prev = node.prev;

        prev.next = next;
        next.prev = prev;

    }

    void addNodeAfterHead(Node node) {
        Node next = head.next;

        node.next = next;
        node.prev = head;

        head.next = node;
        next.prev = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */