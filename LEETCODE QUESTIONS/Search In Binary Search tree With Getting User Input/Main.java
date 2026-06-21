import java.util.Scanner;

class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
    }
}
public class Main {
    static Node insert(Node root, int val) {

        if (root == null){
              return new Node(val);
        }
        if (val < root.data){
              root.left = insert(root.left, val);
           }
        else{
             root.right = insert(root.right, val);
        }
        return root;
    }
    static boolean search(Node root, int key) {
        if (root == null){
             return false;
        }
        if (root.data == key){
          return true;   
        }
        if (key < root.data){
            return search(root.left, key);
        }
         else{
              return search(root.right, key);
         }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = in.nextInt();
        Node root = null;
        System.out.println("Enter BST elements:");
        for (int i = 0; i < n; i++) {
            int val = in.nextInt();
            root = insert(root, val);
        }
        System.out.print("Enter key to search: ");
        int key = in.nextInt();
        if (search(root, key))
            System.out.println("Key Found");
        else
            System.out.println("Key Not Found");
    }
}
