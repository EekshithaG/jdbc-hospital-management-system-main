package com.learnJDBC;
class node2{
	int data;
	node2 left,right;
	node2(int value){
		data=value;
		left=right=null;
	}
}
public class Postorder {
	node2 root;
	void postorder(node2 node) {
		if(node==null)
			return;
		postorder(node.left);
		postorder(node.right);
		System.out.println(node.data+"");
	}
	public static void main(String[] args) {
		Postorder tree=new Postorder();
		tree.root=new node2(10);
		tree.root.left=new node2(5);
		tree.root.right=new node2(20);
		tree.root.left.left=new node2(3);
		tree.root.left.right=new node2(7);
		tree.root.right.left=new node2(15);
		tree.root.right.right=new node2(25);
		System.out.println("Postorder traversal");
		tree.postorder(tree.root);
		System.out.println();


	}

}
