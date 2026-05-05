package com.learnJDBC;
class node1{
	int data;
	node1 left,right;
	node1(int value){
		data=value;
		left=right=null;
	}
}
public class preorder {
	node1 root;
	void preorder1(node1 node) {
		if(node==null)
			return;
		System.out.println(node.data+" ");
		preorder1(node.left);
		preorder1(node.right);
		
	}
	public static void main(String[] args) {
		preorder tree=new preorder();
		tree.root=new node1(10);
		tree.root.left=new node1(5);
		tree.root.right=new node1(20);
		tree.root.left.left=new node1(3);
		tree.root.left.right=new node1(7);
		tree.root.right.left=new node1(15);
		tree.root.right.right=new node1(25);
		System.out.println("Preorder traversal");
		tree.preorder1(tree.root);
		System.out.println();

	}

}
