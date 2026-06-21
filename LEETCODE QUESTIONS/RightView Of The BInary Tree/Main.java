import java.util.*;
class Node {
    int data;
    Node left, right;
    Node(int val) {
        data = val;
        left = right = null;
    }
}
class Solution {
    public ArrayList<Integer> rightView(Node root) {
        ArrayList<Integer> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<Node> a=new LinkedList<>();
        a.offer(root); 
        while(!a.isEmpty()){
            int size=a.size();
            for(int i=0;i<size;i++){
                Node curr=a.poll();
                if (i == size - 1)
                    ans.add(curr.data);
                if (curr.left != null)
                    a.offer(curr.left);
                if (curr.right != null)
                    a.offer(curr.right);
            }
        }
        return ans;
    }
}
public class Main
{
	public static void main(String[] args) {
      Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.left = new Node(4);
        root.right.right = new Node(5);

        Solution obj = new Solution();
        ArrayList<Integer> result = obj.rightView(root);
        System.out.println("Right View: " + result);

	}
}
