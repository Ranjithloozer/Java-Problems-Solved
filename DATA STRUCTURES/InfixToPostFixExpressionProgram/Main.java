class Stack{
    int size;
    int top;
    char arr[];
    
    Stack(int size){
        this.size=size;
        arr=new char[size];
        top=-1;
    }
    
    public void push(char c){
        top++;
        arr[top]=c;
    }
    public char pop(){
       char temp=arr[top];
       top--;
       return temp;
    }
    
    public char peek(){
        return arr[top];
    }
    
    public boolean isEmpty(){
        return top==-1;
    }
    
    public int precedence(char c){
        if(c=='+'||c=='-'){
            return 1;
        } 
        else if(c=='*'||c=='/'){
            return 2;
        } 
        else if(c=='^'){
            return 3;
        }else{
            return -1;
        }
    }
}
class Main{
    public static void main(String args[]){
        Stack s=new Stack(18);
        String infix="a+b/*c+(d-f+)e";
        String postfix="";
        for(int i=0;i<infix.length();i++){
            char ch=infix.charAt(i);
        
        if(Character.isLetterOrDigit(ch)){
            postfix+=ch;
        }
        else if(ch=='('){
            s.push(ch);
        }else if(ch==')'){
            while(!s.isEmpty() && s.peek()!='('){
                postfix+=s.pop();
            }
            s.pop();
        }
        else {
            while(!s.isEmpty() && s.precedence(s.peek())>=s.precedence(ch)){
                postfix+=s.pop();
            }
            s.push(ch);
        }
    }
    while(!s.isEmpty()){
        postfix+=s.pop();
    }
    System.out.print(postfix);
}
}


