class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class Stack {
    Node top=null;
    public void push(int data){
        Node temp=new Node( data);
        if(top==null){
            top=temp;
        }else{
            temp.next=top;
            top=temp;
        }
    }

  public void pop(){
      if(top==null){
          System.out.println("Stack is Empty");
      }else{
          System.out.println("popped elemnts is: "+top.data);
          top=top.next;

      }
      
  }
  
  public void peek(){
      if(top==null){
          System.out.println("Stack is Empty");
      }else{
          System.out.println("top elemnts is: "+top.data);

      }
  }
   public void display(){
       Node temp=top;
       if(top==null){
           System.out.println("Stack is Empty");
       }else{
           while(temp!=null){
          System.out.println(" elemnts are: "+temp.data);
          temp=temp.next;
     
           }
       }
   }
}

public class Main
{
	public static void main(String[] args) {
		//System.out.println("Hello World");
		Stack obj=new Stack();
	
		obj.push(5);
		obj.push(10);
		obj.push(15);
		obj.pop();
		obj.peek();
		obj.display();
	}
}
