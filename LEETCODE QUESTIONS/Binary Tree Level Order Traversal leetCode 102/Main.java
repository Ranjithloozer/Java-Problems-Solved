import java.util.*;
class TreeNode{
    int val;
    TreeNode left,right;
    TreeNode(int val){
        this.val=val;
    }
}
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
       List<List<Integer>> result=new ArrayList<>();
       dfs(root,0,result);
       return result;
    }
    private void dfs(TreeNode root,int level, List<List<Integer>> result){
     if(root==null){
        return;
     }
     if(level==result.size()){
         result.add(new ArrayList<>());
     }
     result.get(level).add(root.val);
    dfs(root.left,level+1,result);
    dfs(root.right,level+1,result);

    }
}

public class Main {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        Solution sol = new Solution();

        List<List<Integer>> ans = sol.levelOrder(root);

        System.out.println(ans);
    }
}
