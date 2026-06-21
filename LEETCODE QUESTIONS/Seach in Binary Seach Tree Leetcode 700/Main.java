class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

class Solution {
    public TreeNode searchBST(TreeNode root, int key) {

        if (root == null) {
            return null;
        }
        if (root.val == key) {
            return root;
        }
        if (key < root.val) {
            return searchBST(root.left, key);
        }
        return searchBST(root.right, key);
    }
}

public class Main {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        Solution sol = new Solution(); 
        TreeNode result = sol.searchBST(root, 2);

        if (result != null) {
            System.out.println("Found: " + result.val);
        } else {
            System.out.println("Not Found");
        }
    }
}