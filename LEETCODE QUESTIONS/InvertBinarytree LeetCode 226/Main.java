class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}
class Main{

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);

        Solution sol = new Solution();
        root = sol.invertTree(root);
        System.out.println("Root: " + root.val);
        if (root.left != null)
            System.out.println("Left Child: " + root.left.val);
        if (root.right != null)
            System.out.println("Right Child: " + root.right.val);
    }
}