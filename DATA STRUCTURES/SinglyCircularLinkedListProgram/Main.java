class CircularLinkedList{
    class Node{
       int data;
       Node next;
    Node(int data){
        this.data=data;
       this.next=null;
    }
}
    Node head=null;
    public void insertatbeg(int data){
        Node temp=new Node(data);
        
        if(head==null){
            head=temp;
            temp.next=head;
        }else{
            Node last=head;
            while(last.next!=head){
                last=last.next;
            }
       
        temp.next=head;
        last.next=temp;
        head=temp;
        }
    }
        public void insertAtMid(int data, int key) {

    if (head == null) {
        System.out.println("List is empty");
    } 
    else {

        Node last = head;

        while (last.next != head && last.data != key) {
            last = last.next;
        }

        if (last.data == key) {

            Node temp = new Node(data);
            temp.next = last.next;
            last.next = temp;

        } 
        else {
            System.out.println("Key not found");
        }
    }
}

public void insertAtEnd(int data) {

    Node temp = new Node(data);

    if (head == null) {
        head = temp;
        temp.next = head;
    } 
    else {

        Node last = head;

        while (last.next != head) {
            last = last.next;
        }

        last.next = temp;
        temp.next = head;
    }
}

public void delete(int key) {

    if (head == null) {
        System.out.println("Empty");
    } 
    else {

        Node temp = head;
        Node prev = null;
        do {
          if (temp.data == key) {
            if (temp == head) {
                 Node last = head;
                  while (last.next != head) {
                     
                       last = last.next;
                    }

                    if (head.next == head) {
                        head = null;
                    } 
                    else {
                        last.next = head.next;
                        head = head.next;
                    }
                } 
                else {
                    prev.next = temp.next;
                }
                break;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);
    }
}

public void display() {

    if (head == null) {
        System.out.println("Empty");
    } 
    else {

        Node temp = head;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }
}
}

class Main{
    public static void main(String args[]){
        CircularLinkedList obj=new CircularLinkedList();
        obj.insertatbeg(5);
        obj.insertAtMid(7,5);
         obj.insertAtMid(9,7);
        obj.insertAtEnd(8);
        obj.delete(8);
        obj.display();
    }
}
