package Project1;
 
class Node{
	int data;
	Node left, right;
	
	Node(int value){
		data = value;
		left = right = null; 
		
	}
}
public class BSTInsert {
	static Node insert(Node root, int key) {
		if(root == null) {
			return new Node(key);
		}
		if(root.data == key) {
			return root;
		}
		if(key < root.data) {
			root.left = insert(root.left, key);
			
		}
		else {
			root.right = insert(root.right, key);
		}
	
	return root;
	}
	
	//inorder
	static void inorder(Node root) {
		if(root != null) {
			inorder(root.left);
			System.out.print(root.data + " ");
			inorder(root.right);
			
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Node root = null;
		root = insert(root, 50);
		root = insert(root,30);
		root = insert(root, 20);
		root = insert(root, 40);
		root = insert(root, 70);
		root = insert(root, 60);
		root = insert(root, 80);
		inorder(root);
		

	}

}
