
class Stack{
    int arr[];
    int top;
    int size;
    
    Stack(int size){
        this.size=size;
       arr=new int[size];
       top=-1;
    }
    
    public void push(int data){
        if(isFull()){
            System.out.println("Stack OverFlow");
        }else{
            top++;
            arr[top]=data;
           System.out.println("Pushed Elemnts are: "+data);

        }
    }
    public void pop(){
        if(isEmpty()){
        System.out.println("Stack UnderFlow");
        }else{
            System.out.println("Popped Epemnts is:"+arr[top]);
             top--;
        }
    }
    
    public void peek(){
         if(isEmpty()){
        System.out.println("Stack UnderFlow");
        }
        else{
         System.out.println("prints top Epemnts :"+arr[top]);
        }
    }
    
    boolean isEmpty(){
        return top==-1;
    }
    boolean isFull(){
        return top==size-1;
    }
    
    public void display(){
        if(isEmpty()){
       System.out.println("Stack is Empty");
        }else{
         System.out.println("Stack Elemnts are:");
            for(int i=top;i>=0;i--){
                System.out.println(arr[i]);
            }
        }
    }
    
}
public class Main
{
	public static void main(String[] args) {
		
		Stack obj=new Stack(5);
		obj.push(5);
		obj.push(10);
		obj.push(15);
		obj.pop();
		obj.peek();
		obj.display();
		
	}
}
