package com.learnJDBC;
class Node{
	int data;
	Node left,right;
	Node(int value){
		data=value;
		left=right=null;
	}
}
public class Inorder {
	Node root;
	Inorder(){
		root=null;
	}
	void inorder(Node node) {
		if(node==null)
			return;
		inorder(node.left);
		System.out.println(node.data + " ");
		inorder(node.right);
	}
	public static void main(String[] args) {
		Inorder tree = new Inorder();
		tree.root=new Node(10);
		tree.root.left=new Node(5);
		tree.root.right=new Node(20);
		tree.root.left.left=new Node(3);
		tree.root.left.right=new Node(7);
		tree.root.right.left=new Node(15);
		tree.root.right.right=new Node(25);
		System.out.println("Inorder traversal");
		tree.inorder(tree.root);
		System.out.println();

	}

}
