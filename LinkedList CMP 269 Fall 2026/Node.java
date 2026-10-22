
/*
 * I represent the data type of the element that will stored at the 
 * node
 */
public class Node <I extends Comparable<? super I>>{
	/*
	 * A node is a basic unit of a linkedlist.
	 * 
	 * Each node contains 
	 * element, which is the value being stored at the node.
	 * next, which the address to the next node
	 */
	
	public I data;
	public Node<I> next;
	
	/*
	 * The following constructor will be used to create a node for the
	 * specified element ( data value)
	 */
	public Node(I data) {
		this.data = data;
		this.next = null;
	}

}
