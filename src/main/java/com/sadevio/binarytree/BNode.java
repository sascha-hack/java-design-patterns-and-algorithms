package com.sadevio.binarytree;

/**
 * Mutable node used by {@link BinaryTreeDemo} to demonstrate binary tree traversal.
 */
public class BNode {
	
	private BNode right;
	private BNode left;
	private int nodeValue;

	/**
	 * Creates a node with the supplied integer value.
	 *
	 * @param value value stored by this node
	 */
	public BNode ( int value )
	{
		nodeValue = value;
	}

	/**
	 * @return the left child node, or {@code null} when no left child exists
	 */
	public BNode leftNode() {return left;}

	/**
	 * @return the right child node, or {@code null} when no right child exists
	 */
	public BNode rightNode() {return right;}

	/**
	 * @return the integer value stored by this node
	 */
	public int getNodeValue() {return nodeValue;}
	
	/**
	 * Prints this node's value to standard output.
	 */
	public void printNodeValue(){
		System.out.print(nodeValue+" ");
	}

	/**
	 * Assigns the right child.
	 *
	 * @param right right child node
	 */
	public void setRight(BNode right) {
		this.right = right;
	}

	/**
	 * Assigns the left child.
	 *
	 * @param left left child node
	 */
	public void setLeft(BNode left) {
		this.left = left;
	}

	/**
	 * Replaces this node's stored value.
	 *
	 * @param nodeValue new node value
	 */
	public void setNodeValue(int nodeValue) {
		this.nodeValue = nodeValue;
	}
	
		

}
