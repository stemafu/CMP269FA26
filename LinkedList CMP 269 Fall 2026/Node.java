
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
	
	private I data;
	private Node<I> next;
	
	/*
	 * The following constructor will be used to create a node for the
	 * specified element ( data value)
	 */
	public Node(I data) {
		this.data = data;
		this.next = null;
	}
	
	public I getData() {
		return this.data;
	}
	
	public void setData(I data) {
		this.data = data;
	}
	
	public Node<I> getNext(){
		return this.next;
	}
	
	public void setNext(Node<I> next) {
		this.next = next;
	}

}
