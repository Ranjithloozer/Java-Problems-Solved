import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}

class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        dfs(root, ""); //initially empty 
        return ans;
    }
    public void dfs(TreeNode root, String path) {
        if (root == null) {
            return;
        }
        path += root.val;
        if (root.left == null && root.right == null) {
            ans.add(path);
            return;
        }
        dfs(root.left, path + "->");
        dfs(root.right, path + "->");
    }
}
public class Main {
    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);

        Solution sol = new Solution();
        List<String> result = sol.binaryTreePaths(root);
        System.out.println(result);
    }
}