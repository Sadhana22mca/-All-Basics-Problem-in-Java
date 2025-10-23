package Project1;
//Define the structure of the Binary Tree node
class Node {
 int data;
 Node left, right;

 // Constructor
 Node(int value) {
     data = value;   //Assign the value passed (like 1, 2, etc.) to the data field of the node.
     left = right = null;
 }
}

public class BinaryTree {

 // Root node of the tree
 Node root;

 // Method to perform inorder traversal
 void inorderTraversal(Node node) {
     if (node == null) {
         return;
     }

     // 1. Visit Left Subtree
     inorderTraversal(node.left);

     // 2. Visit Root Node
     System.out.print(node.data + " ");

     // 3. Visit Right Subtree
     inorderTraversal(node.right);
 }

 // Main method to test the code
 public static void main(String[] args) {
     BinaryTree tree = new BinaryTree();

     // Create the binary tree
     /*
             1
            / \
           2   3
          / \
         4   5
     */
     tree.root = new Node(1);
     tree.root.left = new Node(2);
     tree.root.right = new Node(3);
     tree.root.left.left = new Node(4);
     tree.root.left.right = new Node(5);

     // Print Inorder Traversal
     System.out.print("Inorder Traversal: ");
     tree.inorderTraversal(tree.root);
 }
}
