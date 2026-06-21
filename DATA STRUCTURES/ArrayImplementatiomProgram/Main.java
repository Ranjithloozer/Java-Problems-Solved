class a {

    int arr[] = new int[10];
    int size = 0;

    public void insertAtBeg(int data) {
        if (size == arr.length) {
            System.out.println("Array is full");
            return;
        }

        for (int i = size; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = data;
        size++;
    }

    public void insertAtPos(int pos, int data) {
        if (size == arr.length) {
            System.out.println("Array is full");
            return;
        }

        if (pos < 0 || pos > size) {
            System.out.println("Invalid position");
            return;
        }

        for (int i = size; i > pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos] = data;
        size++;
    }

    public void insertAtEnd(int data) {
        if (size == arr.length) {
            System.out.println("Array is full");
            return;
        }

        arr[size] = data;
        size++;
    }

    public void delete(int key) {
        int index = -1;

        for (int i = 0; i < size; i++) {
            if (arr[i] == key) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Element not found");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        size--;
    }

    public void display() {
        if (size == 0) {
            System.out.println("Array is empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        a obj = new a();

        obj.insertAtBeg(5);        // [5]
        obj.insertAtEnd(10);       // [5,10]
        obj.insertAtEnd(20);       // [5,10,20]
        obj.insertAtEnd(30);       // [5,10,20,30]

        obj.insertAtPos(2, 15);    // [5,10,15,20,30]

        obj.delete(20);            // [5,10,15,30]

        obj.display();
    }
}