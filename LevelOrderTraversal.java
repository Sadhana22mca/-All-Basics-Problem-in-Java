package Project1;
import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

public class LevelOrderTraversal {
    Node root;

    void levelOrderTraversal(Node node) {
        if (node == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            Node current = queue.poll(); // Get the front node
            System.out.print(current.data + " "); // ✅ Print the current node

            if (current.left != null) {
                queue.add(current.left); // Add left child
            }
            if (current.right != null) {
                queue.add(current.right); // Add right child
            }
        }
    }

    public static void main(String[] args) {
        LevelOrderTraversal tree = new LevelOrderTraversal();

        // Construct the tree:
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

        System.out.println("Level Order Traversal:");
        tree.levelOrderTraversal(tree.root);  // Call the traversal function
    }
}

