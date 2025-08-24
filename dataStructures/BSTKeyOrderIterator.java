package dataStructures;

/**
 * BinarySearchTree Iterator implements Iterator
 * 
 * @see Iterator
 * 
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 *
 * @param <K> Generic type Key, must extend comparable
 * @param <V> Generic type Value 
 */
public class BSTKeyOrderIterator<K, V> implements Iterator<Entry<K, V>> {
	
	/**
	 * Serial Version UID of the Class.
	 */
	private static final long serialVersionUID = 0L;
	
	/**
	 * Stack of nodes to iterate through
	 */
	private Stack<BSTNode<K, V>> bstNodeStack; 
	
	/*
	 * Root of the BST to iterate through 
	 */
	private BSTNode<K, V> root; 
	
	/**
	 * BSTKeyOrderIterator Constructor
	 * @param root - Root of the BST to iterate through 
	 */
	public BSTKeyOrderIterator(BSTNode<K, V> root) {
		this.root = root;
		rewind();
	}

	@Override
	public boolean hasNext() {
		return !bstNodeStack.isEmpty();
	}

	@Override
	public Entry<K, V> next() throws NoSuchElementException {
		BSTNode<K,V> next = bstNodeStack.pop();
		BSTNode<K,V> rightChild = next.getRight();
		
		if(rightChild != null)
			stackLeftNodes(rightChild);
		
		return next.getEntry();
	}

	@Override
	public void rewind() {
		bstNodeStack = new StackInArray<>();
		stackLeftNodes(root);
	}

	/**
	 * This method puts in the stack the left nodes of the given node.
	 * 
	 * @param node, BST node
	 */
	private void stackLeftNodes(BSTNode<K,V> current) {
		while(current != null) {
			bstNodeStack.push(current);
			current = current.getLeft();
		 }
	}
	
	
}
