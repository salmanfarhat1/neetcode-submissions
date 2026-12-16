class MyCircularQueue {
    class Node{
        Node next; 
        Node prev;
        int val; 

        public Node(int val){
            this.val = val; 
        }
    } 
    int capacity;
    int size;
    Node rear; 
    Node front; 

    public MyCircularQueue(int k) {
        size = 0; 
        capacity = k;
        rear = new Node(-1); 
        front = new Node(-1); 
        rear.next = front; 
        front.prev = rear; 
    }
    
    public boolean enQueue(int value) {
        if(size == capacity)
            return false; 
        size++; 

        Node newNode = new Node(value); 

        newNode.prev = rear;
        newNode.next = rear.next; 
        rear.next.prev = newNode;
        rear.next = newNode; 
        return true; 
    }
    
    public boolean deQueue() {
        if(size == 0)
            return false; 
        size--; 
        Node prevFront = front.prev.prev; 

        front.prev = prevFront;
        prevFront.next = front; 
        return true; 
    }
    
    public int Front() {
        return front.prev.val; 

    }
    
    public int Rear() {
        return rear.next.val; 
    }
    
    public boolean isEmpty() {
        return size == 0; 
    }
    
    public boolean isFull() {
        return size == capacity; 
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */