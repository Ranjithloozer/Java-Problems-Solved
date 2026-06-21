import java.util.*;
class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
    }
}
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
}
public class Main
{
	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		int n=in.nextInt();
		ListNode head = null,tail = null;
		
		for(int i=0;i<n;i++){
		    int val=in.nextInt();
		    ListNode newNode=new ListNode(val);
		    if(head==null){
		        head=tail=newNode;
		    }
		    else{
		        tail.next=newNode;
		        tail=newNode;
		    }
		    
		}
		Solution sol=new Solution();
		ListNode reverse=sol.reverseList(head);
		
		 while (reverse != null) {
            System.out.print(reverse.val);
            if (reverse.next != null) {
                System.out.print(" ");
            }
            reverse = reverse.next;
        }
	}
}
