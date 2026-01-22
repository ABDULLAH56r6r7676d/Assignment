class LinkedListQueue {

    class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    Node front, rear;

    void enqueue(int val) {
        Node n = new Node(val);
        if (rear == null) front = rear = n;
        else {
            rear.next = n;
            rear = n;
        }
    }

    int dequeue() {
        if (front == null) return -1;
        int x = front.data;
        front = front.next;
        if (front == null) rear = null;
        return x;
    }

    int min() {
        int m = front.data;
        Node t = front;
        while (t != null) {
            if (t.data < m) m = t.data;
            t = t.next;
        }
        return m;
    }

    int max() {
        int m = front.data;
        Node t = front;
        while (t != null) {
            if (t.data > m) m = t.data;
            t = t.next;
        }
        return m;
    }

    public static void main(String[] args) {
        LinkedListQueue q = new LinkedListQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        System.out.println("Min: " + q.min());
        System.out.println("Max: " + q.max());
    }
}
