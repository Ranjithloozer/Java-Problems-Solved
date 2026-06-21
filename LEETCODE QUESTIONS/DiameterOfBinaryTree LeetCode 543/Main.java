class TreeNode{
    int val;
    TreeNode left,right;
    TreeNode(int val){
        this.val=val; 
    }
   
}
class Solution {
    int diameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }
    public int height(TreeNode root){
    if(root==null){
            return 0;
        }
        int leftHeight=height(root.left);
        int rightHeight=height(root.right);
         diameter=Math.max(diameter,leftHeight+rightHeight);
     return Math.max(leftHeight,rightHeight)+1;
    }
}
class Main{
    public static void main(String[]args){
       
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        Solution sol = new Solution();
        int diameter = sol.diameterOfBinaryTree(root);
        System.out.println("Diameter = " + diameter);
    }
}