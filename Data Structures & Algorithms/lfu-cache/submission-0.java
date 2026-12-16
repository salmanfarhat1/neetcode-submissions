class LFUCache {

    class Node {
        int key;
        int val;
        int freq;
        Node next;
        Node prev;

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.freq = 1;
        }
    }

    HashMap<Integer, LRUCache> countNodes; // freq -> LRU list
    HashMap<Integer, Node> keyNode;        // key -> node

    int capacity;
    int size;
    int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.minFreq = 0;

        countNodes = new HashMap<>();
        keyNode = new HashMap<>();
    }

    public int get(int key) {

        if (!keyNode.containsKey(key))
            return -1;

        Node node = keyNode.get(key);

        updateFrequency(node);

        return node.val;
    }

    public void put(int key, int value) {

        if (capacity == 0)
            return;

        // Key already exists
        if (keyNode.containsKey(key)) {

            Node node = keyNode.get(key);
            node.val = value;

            updateFrequency(node);
            return;
        }

        // Cache is full
        if (size == capacity) {

            LRUCache list = countNodes.get(minFreq);

            Node removed = list.removeLRU();

            keyNode.remove(removed.key);

            size--;
        }

        // Insert new node with frequency 1
        Node node = new Node(key, value);

        LRUCache list = countNodes.getOrDefault(1, new LRUCache());

        list.add(node);

        countNodes.put(1, list);
        keyNode.put(key, node);

        minFreq = 1;
        size++;
    }

    public void updateFrequency(Node node) {

        int freq = node.freq;

        LRUCache oldList = countNodes.get(freq);

        oldList.remove(node);

        // If this was the last node at minFreq
        if (freq == minFreq && oldList.isEmpty()) {
            minFreq++;
        }

        node.freq++;

        LRUCache newList = countNodes.getOrDefault(
            node.freq, new LRUCache()
        );

        newList.add(node);

        countNodes.put(node.freq, newList);
    }


    class LRUCache {

        Node start;
        Node end;
        int size;

        public LRUCache() {

            start = new Node(-1, -1);
            end = new Node(-1, -1);

            start.next = end;
            end.prev = start;

            size = 0;
        }

        // Add node at the end (most recently used)
        public void add(Node node) {

            node.prev = end.prev;
            node.next = end;

            end.prev.next = node;
            end.prev = node;

            size++;
        }

        // Remove a specific node
        public void remove(Node node) {

            node.prev.next = node.next;
            node.next.prev = node.prev;

            size--;
        }

        // Remove least recently used node
        public Node removeLRU() {

            Node node = start.next;

            remove(node);

            return node;
        }

        public boolean isEmpty() {
            return size == 0;
        }
    }
}