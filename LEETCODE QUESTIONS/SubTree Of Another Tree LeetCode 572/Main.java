class TreeNode{
    int val;
    TreeNode left,right;
    TreeNode(int val){
        this.val=val;
    }
}
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
       if(root==null){
        return false;
       }
       if(isSameTree(root,subRoot)){
        return true;
       }
       return isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot);
    }
    public boolean isSameTree(TreeNode left,TreeNode right){
         if(left==null && right==null){
            return true;
        }
        if(left==null || right==null){
            return false;
        }
        if(left.val!=right.val){
            return false;
        }
        return isSameTree(left.left,right.left)&& isSameTree(left.right,right.right);
    }
}

class Main{
    public static void main(String args[]){
        TreeNode root=new TreeNode(3);
        root.left=new TreeNode(4);
        root.left.left=new TreeNode(1);
        root.left.right=new TreeNode(2);
        root.right=new TreeNode(5);
        
        TreeNode subRoot = new TreeNode(4);
        subRoot.left = new TreeNode(1);
        subRoot.right = new TreeNode(2);
        Solution sol = new Solution();
        System.out.println(sol.isSubtree(root, subRoot));
        
    }
}