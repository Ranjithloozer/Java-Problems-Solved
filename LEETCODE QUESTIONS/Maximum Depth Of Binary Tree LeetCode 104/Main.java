//max depth binary tree

class TreeNode
{
    int val;
    TreeNode left,right;
    TreeNode(int val){
        this.val=val;
    }
    
}
class Solution {
    public int maxDepth(TreeNode root){
        if(root==null)
            return 0;
            return Math.max(maxDepth(root.left),maxDepth(root.right))+1;
        
    }
}
    public class Main{
    
	public static void main(String[] args) {
	    TreeNode root=new TreeNode(1);
	    root.left=new TreeNode(2);
	    root.right=new TreeNode(3);
	    root.left.left=new TreeNode(4);
		System.out.println(new Solution().maxDepth(root));
	}
}
