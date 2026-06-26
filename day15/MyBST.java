package day15;

class Node<T> {
	T data;
	Node<T> left;
	Node<T> right;
	public Node(T key) {
		this.data=key;
		this.left=null;
		this.right=null;
	}	
}
public class MyBST<T extends Comparable>{
	private Node<T> root;
	public void insert(T data) {
	    root = insert(root, data);
	}
	
	private Node<T> insert(Node<T> root,T data){
		if(root == null) {
			return new Node<>(data);
		}
		if(data.compareTo(root.data)<0) {
			root.left=insert(root.left,data);
		}
		else if(data.compareTo(root.data)>0) {
			root.right=insert(root.right,data);
		}
		return root;
	}
	public boolean search(T key) {
		return search(root,key);
	}
	private boolean search(Node<T> root,T key) {
		if(root==null) {
			return false;
		}
		int result=key.compareTo(root.data);
		
		if(result==0) {
			return true;
		}
		if(result<0) {
			return search(root.left,key);
		}
		return search(root.right,key);
	}
	//inorder traversal
	public void inorder() {
		inorder(root);
		System.out.println();
	}
	private void inorder(Node<T> root) {
		if(root != null)
		{
			inorder(root.left);
			System.out.println(root.data+" ");
			inorder(root.right);
		}
	}
}
