package com.learnJDBC;
class node3{
	int data;
	node3 left,right;
	node3(int value){
		data=value;
		left=right=null;
	}
}
public class CountNoOfNodes {
    node3 root;
    int count(node3 node) {
    	if(node==null)
    		return 0;
    	return count(node.left)+count(node.right)+1;
    }
	public static void main(String[] args) {
		CountNoOfNodes tree=new CountNoOfNodes();
		tree.root=new node3(10);
		tree.root.left=new node3(5);
		tree.root.right=new node3(20);
		tree.root.left.left=new node3(3);
		tree.root.left.right=new node3(7);
		tree.root.right.left=new node3(15);
		tree.root.right.right=new node3(25);
		int total=tree.count(tree.root);
        System.out.println("Total number of nodes in the tree:"+total);
		System.out.println();

	}

}
