class ArrayQueue {
    int[] arr;
    int size, rear;

    ArrayQueue(int cap) {
        arr = new int[cap];
        size = 0;
        rear = -1;
    }

    void enqueue(int val) {
        if (size == arr.length) resize();
        arr[++rear] = val;
        size++;
    }

    void resize() {
        int[] newArr = new int[arr.length * 2];
        for (int i = 0; i < size; i++)
            newArr[i] = arr[i];
        arr = newArr;
    }

    int dequeue() {
        if (size == 0) return -1;
        int x = arr[0];
        for (int i = 0; i < rear; i++)
            arr[i] = arr[i + 1];
        rear--;
        size--;
        return x;
    }

    int min() {
        int m = arr[0];
        for (int i = 1; i < size; i++)
            if (arr[i] < m) m = arr[i];
        return m;
    }

    int max() {
        int m = arr[0];
        for (int i = 1; i < size; i++)
            if (arr[i] > m) m = arr[i];
        return m;
    }

    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue(3);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40); // resize here

        System.out.println("Min: " + q.min());
        System.out.println("Max: " + q.max());
    }
}
