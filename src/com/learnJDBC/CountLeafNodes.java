package com.learnJDBC;
class node4{
	int data;
	node4 left,right;
	node4(int value){
		data=value;
		left=right=null;
	}
}
public class CountLeafNodes {
	node4 root;
	int count1(node4 node) {
		if(node==null)
			return 0;
		if(node.left==null && node.right==null) 
			return 1;
		return count1(node.right)+count1(node.left);
		
	}
	public static void main(String[] args) {
		CountLeafNodes tree=new CountLeafNodes();
		tree.root=new node4(10);
		tree.root.left=new node4(5);
		tree.root.right=new node4(20);
		tree.root.left.left=new node4(3);
		tree.root.left.right=new node4(7);
		tree.root.right.left=new node4(15);
		tree.root.right.right=new node4(25);
		int total=tree.count1(tree.root);
        System.out.println("Total number of Leaf nodes in the tree:"+total);
		System.out.println();
	}

}
