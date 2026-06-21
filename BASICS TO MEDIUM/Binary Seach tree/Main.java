import java.util.*;

class TreeNode{
    int val,key;
    TreeNode left,right;
    TreeNode(int val){
        this.val=val;
    }
    TreeNode(int val,TreeNode left,TreeNode right){
        this.val=val;
        this.left=left;
        this.right=right;
    }
}
class Solution{
    public static boolean search(TreeNode root,int key){
        if(root==null){
            return false;
        }
        if(root.val==key){
            return true;
        }
        if(key<root.val){
            return search(root.left,key);
        }
        return search(root.right,key);
        
    }
}
public class Main
{
	public static void main(String[] args) {
	TreeNode a = new TreeNode(5);
      a.left = new TreeNode(3);
       a.right = new TreeNode(7);
      a.left.left = new TreeNode(2);
      a.left.right = new TreeNode(4);
		Solution sol=new Solution();
		System.out.print(sol.search(a,4));
	}
}
