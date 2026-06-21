class CircularQueue {
    int[] arr;
    int front, rear, size;

    CircularQueue(int k) {
        arr = new int[k];
        size = k;
        front = rear = -1;
    }

    boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % size;
        }

        arr[rear] = value;
        return true;
    }

    boolean deQueue() {
        if (isEmpty()) {
            return false;
        }

        if (front == rear) { // last element
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }

        return true;
    }

    int Front() {
        return isEmpty() ? -1 : arr[front];
    }

    int Rear() {
        return isEmpty() ? -1 : arr[rear];
    }

    boolean isEmpty() {
        return front == -1;
    }

    boolean isFull() {
        return (rear + 1) % size == front;
    }
}

public class Main {
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(3);

        System.out.println(q.enQueue(10)); // true
        System.out.println(q.enQueue(20)); // true
        System.out.println(q.enQueue(30)); // true
        System.out.println(q.enQueue(40)); // false

        System.out.println(q.Front()); // 10
        System.out.println(q.Rear());  // 30

        q.deQueue();

        System.out.println(q.enQueue(40)); // true

        System.out.println(q.Front()); // 20
        System.out.println(q.Rear());  // 40
    }
}