package com.sadevio.binarytree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * Demonstrates common binary tree traversals on a small fixed tree.
 */
public class BinaryTreeDemo {
	
	/**
	 * Builds a sample tree and prints traversal orders.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String[] args) {
		
		
		System.out.println("					2");
		System.out.println("			/				\\");
		System.out.println("			7				5");
		System.out.println("		/		\\				\\");
		System.out.println("		2		6				9");
		System.out.println("				/	\\		/");
		System.out.println("				5	11		4");
		
		// BUILD THE TREE
		BNode rootTwo = new BNode(2);
		
		BNode seven = new BNode(7);
		
		BNode five2 = new BNode(5);
		
		rootTwo.setLeft(seven);
		rootTwo.setRight(five2);
		
		BNode two2 = new BNode(2);
		BNode six = new BNode(6);
		
		seven.setLeft(two2);
		seven.setRight(six);
		
		BNode five = new BNode(5);
		BNode eleven = new BNode(11);
		six.setLeft(five);
		six.setRight(eleven);
		
		BNode nine = new BNode(9);
		five2.setRight(nine);
		BNode four = new BNode(4);
		nine.setLeft(four);
		
		// print the differen sortings
		
		System.out.println("Preorder Traversal");
		preOrder(rootTwo);
		System.out.println(" ");
		System.out.println("Inorder Traversal");
		inOrder(rootTwo);
		System.out.println(" ");
		System.out.println("Postorder Traversal");
		postOrder(rootTwo);
		System.out.println(" ");
		System.out.println("Breadth First Search");
		bfs(rootTwo);
		System.out.println(" ");
		System.out.println("Depth First Search");
		dfs(rootTwo);
		System.out.println(" ");
		
		
	}
	
	/**
	 * Prints a pre-order traversal: root, left subtree, right subtree.
	 *
	 * @param root root node of the current subtree
	 */
	public static void preOrder (BNode root)
	{
	 
	  if(root == null) return;
	  
	  root.printNodeValue();
	  
	  preOrder( root.leftNode() );
	  preOrder( root.rightNode() ); 
	  
	}
	
	/**
	 * Prints an in-order traversal: left subtree, root, right subtree.
	 *
	 * @param root root node of the current subtree
	 */
	public static void inOrder (BNode root)
	{
	 
	  if(root == null) return;
	  
	  inOrder( root.leftNode() );
	  
	  root.printNodeValue();
	  
	  inOrder( root.rightNode() ); 
	  
	}
	
	/**
	 * Prints a post-order traversal: left subtree, right subtree, root.
	 *
	 * @param root root node of the current subtree
	 */
	public static void postOrder (BNode root)
	{
	 
	  if(root == null) return;
	  
	  postOrder( root.leftNode() );
	  postOrder( root.rightNode() ); 
	  
	  root.printNodeValue();
	  
	}
	
	/**
	 * Prints breadth-first traversal using a queue.
	 *
	 * @param root root node to traverse
	 */
	public static void bfs(BNode root){
		
		if(root == null) return;
		
		Queue<BNode> q = new LinkedList<BNode>();
		
		q.add(root);
		
		while(!q.isEmpty()){
			BNode node = q.poll();
			if(node != null){
				node.printNodeValue();	
				q.add(node.leftNode());
				q.add(node.rightNode());
			}
		}
	}
	
	/**
	 * Prints depth-first traversal using an explicit stack.
	 *
	 * @param root root node to traverse
	 */
	public static void dfs(BNode root) {
		if(root == null) return;
		Stack<BNode> s = new Stack<BNode>();
		s.add(root);
		while (s.isEmpty() == false) {
			BNode x = s.pop();
			System.out.print(" " + x.getNodeValue());
			if(x.rightNode()!=null) s.add(x.rightNode());
			if(x.leftNode()!=null) s.add(x.leftNode());			
		}
	}

}
