class DoublyLinkedListNode {
    int key;
    int value;
    DoublyLinkedListNode next;
    DoublyLinkedListNode prev;

    public DoublyLinkedListNode(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

public class LRUCache {
    private int capacity;
    private Map<Integer, DoublyLinkedListNode> hashMap;
    private DoublyLinkedListNode head;
    private DoublyLinkedListNode tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.hashMap = new HashMap<>();
        this.head = new DoublyLinkedListNode(-1, -1);
        this.tail = new DoublyLinkedListNode(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!hashMap.containsKey(key)) {
            return -1;
        }
        DoublyLinkedListNode node = hashMap.get(key);
        removeNode(node);
        addToTail(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (hashMap.containsKey(key)) {
            removeNode(hashMap.get(key));
        }
        DoublyLinkedListNode newNode = new DoublyLinkedListNode(key, value);
        hashMap.put(key, newNode);

        if (hashMap.size() > capacity) {
            DoublyLinkedListNode lru = head.next;
            hashMap.remove(lru.key);
            removeNode(lru);
        }
        addToTail(newNode);
    }

    private void removeNode(DoublyLinkedListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToTail(DoublyLinkedListNode node) {
        DoublyLinkedListNode prev = tail.prev;
        node.prev = prev;
        node.next = tail;
        prev.next = node;
        tail.prev = node;
    }
}