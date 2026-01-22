class DoublyLinkedList {

    class Node {
        int data;
        Node prev, next;
        Node(int data) {
            this.data = data;
        }
    }

    Node head, tail;

    void insertAtBeginning(int data) {
        Node n = new Node(data);
        if (head == null) {
            head = tail = n;
        } else {
            n.next = head;
            head.prev = n;
            head = n;
        }
    }

    void insertAtEnd(int data) {
        Node n = new Node(data);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
    }

    void displayForward() {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }

    void displayBackward() {
        Node t = tail;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.prev;
        }
        System.out.println();
    }

    void deleteFirst() {
        if (head == null) return;
        if (head == tail) head = tail = null;
        else {
            head = head.next;
            head.prev = null;
        }
    }

    void deleteLast() {
        if (tail == null) return;
        if (head == tail) head = tail = null;
        else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    void deleteByValue(int value) {
        Node t = head;
        while (t != null && t.data != value)
            t = t.next;

        if (t == null) return;

        if (t == head) deleteFirst();
        else if (t == tail) deleteLast();
        else {
            t.prev.next = t.next;
            t.next.prev = t.prev;
        }
    }

    void deleteBeforeValue(int value) {
        Node t = head;
        while (t != null && t.data != value)
            t = t.next;

        if (t == null || t.prev == null) return;

        if (t.prev == head) deleteFirst();
        else {
            t.prev.prev.next = t;
            t.prev = t.prev.prev;
        }
    }

    void deleteAfterValue(int value) {
        Node t = head;
        while (t != null && t.data != value)
            t = t.next;

        if (t == null || t.next == null) return;

        if (t.next == tail) deleteLast();
        else {
            t.next = t.next.next;
            t.next.prev = t;
        }
    }

    int findMin() {
        int min = head.data;
        Node t = head;
        while (t != null) {
            if (t.data < min) min = t.data;
            t = t.next;
        }
        return min;
    }

    int findMax() {
        int max = head.data;
        Node t = head;
        while (t != null) {
            if (t.data > max) max = t.data;
            t = t.next;
        }
        return max;
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insertAtBeginning(10);
        dll.insertAtBeginning(20);

        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(5);
        dll.insertAtEnd(50);

        System.out.println("Forward:");
        dll.displayForward();

        System.out.println("Backward:");
        dll.displayBackward();

        dll.deleteFirst();
        dll.deleteLast();
        dll.deleteByValue(20);
        dll.deleteBeforeValue(30);
        dll.deleteAfterValue(20);

        System.out.println("After deletions:");
        dll.displayForward();

        System.out.println("Min: " + dll.findMin());
        System.out.println("Max: " + dll.findMax());
    }
}
