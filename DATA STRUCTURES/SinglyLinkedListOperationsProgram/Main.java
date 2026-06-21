class SinglyLinkedList{
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    Node head=null;
    public void inserAtBeg(int data){
        Node temp=new Node(data);
        if(head==null){
            head=temp;
        }
        else{
            temp.next=head;
            head=temp;
        }
    }
    public void inserAtMid(int key,int data){
        
        Node temp=new Node(data);
        Node prev=head;
        while(prev != null && prev.data != key){
        prev = prev.next;
    }
    if(prev == null){
        System.out.println("Key not found");
        return;
    }
        temp.next=prev.next;
        prev.next=temp;
    }
    public void inserAtEnd(int data){
        Node temp=new Node(data);
        
         if(head == null){
        head = temp;
        return;
    }
        Node last=head;
        while(last.next!=null){
            last=last.next;
        }
        last.next=temp;
    }
   public void delete(int key){

    if(head == null){
        System.out.println("List is empty");
        return;
    }

    if(head.data == key){
        head = head.next;
        return;
    }

    Node temp = head;
    Node prev = null;

    while(temp != null && temp.data != key){
        prev = temp;
        temp = temp.next;
    }

    if(temp == null){
        System.out.println("Node with key not present");
        return;
    }

    prev.next = temp.next;
}
    public void display(){
        Node temp=head;
        while(temp!=null){
         System.out.print(temp.data + " -> ");
            temp=temp.next;
        }
    }
}

public class Main
{
	public static void main(String[] args) {
		SinglyLinkedList obj1=new SinglyLinkedList();
		obj1.inserAtBeg(8);
		obj1.inserAtMid(8,6);
		obj1.inserAtEnd(3);
		obj1.delete(3);
		obj1.display();
		
	}
}
