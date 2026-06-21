import java.util.*;
class TreeNode
{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val)
    {
        this.val = val;
    }
}
 class Main
{
    static List<Integer> list = new ArrayList<>();
    public static void inorder(TreeNode node)
    {
        if (node == null)
        {
            return; 
        }

        inorder(node.left);
        list.add(node.val);
        inorder(node.right);
    }

    public static void main(String[] args)
    {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        inorder(root);
        System.out.println(list);
    }
}