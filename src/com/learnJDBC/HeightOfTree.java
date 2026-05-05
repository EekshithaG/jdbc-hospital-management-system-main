package com.learnJDBC;
class node5{
	int data;
	node5 left,right;
	node5(int value){
		data=value;
		left=right=null;
	}
}
public class HeightOfTree {
	node5 root;
	int height(node5 node) {
		if(node==null)
			return 0;
		 int leftHeight=height(node.left);
	     int rightHeight=height(node.right);
	     return Math.max(leftHeight, rightHeight)+1;
	}
	public static void main(String[] args) {
		HeightOfTree tree=new HeightOfTree();
		tree.root=new node5(10);
		tree.root.left=new node5(5);
		tree.root.right=new node5(20);
		tree.root.left.left=new node5(3);
		tree.root.left.right=new node5(7);
		tree.root.right.left=new node5(15);
		tree.root.right.right=new node5(25);
		int total=tree.height(tree.root);
        System.out.println("Height of a tree:"+total);
		System.out.println();
	}
}
