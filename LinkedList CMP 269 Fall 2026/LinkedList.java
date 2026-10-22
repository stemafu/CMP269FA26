
/**
 * @author USAA
 * @param <I>
 */
public class LinkedList <I extends Comparable<? super I>>
implements ListInterface<I>{
	
	/**
	 * 
	 * A linkedlist contains the head, the tail and size.
	 * 
	 * The head contains an address of the first node in the linked list.
	 * 
	 * The tail contains the address of the last node in the linked list.
	 * 
	 * size contains the count of the elements currently being stored in the 
	 * linkedlist.
	 * 
	 * We have to remember that nodes are not stored in a contiguous memory
	 * location. The nodes are scattered through the memory.
	 */
	
	private Node<I> head;
	private Node<I> tail;
	private int size;
	
	/* The following constructor is used to create an empty linkedlist
	 * 
	 */
	public LinkedList() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	@Override
	public ListInterface<I> copy() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		return this.size;
	}

	@Override
	public boolean isEmpty() {
		
		 //return (this.head == null);
		return (this.size == 0);
	}

	@Override
	public void add(I element) {
		
		
		/*
		 * 1. create a node for the given element
		 */
		Node<I> node = new Node<I>(element);
		
		/*
		 * We now need to link this node to the linkedlist
		 */
		
		if(this.isEmpty()) {
			this.head = node;
			this.tail = node;
			this.size++;
		}else {
			this.tail.next = node;
			this.tail = node;
			this.size++;
		}
		
		
	}

	@Override
	public void add(I element, int index) throws IndexOutOfBoundsException {

		if(index < 0 || index > this.size) {
			throw new IndexOutOfBoundsException("Invalid index " + index);
		}
		
		
		if(index == 0) {
			if(this.isEmpty()) {
				this.add(element);
			}else {
				// 1. Create a node
				Node<I> node = new Node<I>(element);
				
				/* 2. Link the node to the current head on the
				linkedlist
				*/
				node.next = this.head;
				
				// Update the address of the head to be the new node
				this.head = node;
				this.size++;
				
				
			}
		}else if (index == this.size) {
			this.add(element);
		}else {
			
			// 1. Create a node
			Node<I> node = new Node<I>(element);
			
			Node<I> currentNode = this.head;
			Node<I> previousNode = null;
			int countCurrentNodeLocation = 0;
			
			while(countCurrentNodeLocation < index) {
				previousNode = currentNode;
				currentNode = currentNode.next;
				countCurrentNodeLocation++;
			}
			
			/*
			 * The previsouNode comes before the new node.
			 * So when we are linking the new node to the linkedlist,
			 * we have to honor this.
			 */
			previousNode.next = node;
			
			/*
			 * The currentNode will come after the new node.
			 */
			node.next = currentNode;
			this.size++;
		}
		
	}

	@Override
	public I get(int index) throws IndexOutOfBoundsException {
		
		
		/*
		 * Recall that LinkedLists have no specific indexes as arrays do.
		 * In LinkedList values are stored at nodes that are scattered 
		 * throughout the main memory.
		 * 
		 * If we want to access a value at an index, we can not randomly 
		 * access that value because LinkedLists have no specific indexes
		 * and because the nodes are scattered throughout the main memory.
		 * 
		 * We can be able to use counting loops to access a value at a specific
		 * index. This just counts the nodes.
		 * 
		 * We start our count from 0. We pretend that 0 is the index of the 
		 * first node in the LinkedList, that means the next node will be at index
		 * 1 and so on...
		 * 
		 * Since each node contents the address of the next node, we should have 
		 * a variable that is keeping track of the currently location of the node
		 * count
		 */
		
		if(index < 0 || index >= this.size) {
			throw new IndexOutOfBoundsException("Invalid index " + index + " provided ");
		}
		
		I element = null;
		if(index == 0) {
			//  Get data that is at the head
			element = this.head.data;
		}else if (index == (this.size - 1)){
			// get data that is at the tail
			element = this.tail.data;
		}else{
			
			/*
			 * If the index is not for the head or the tail, then we have to 
			 * use a loop to locate the node where we want to retrieve the 
			 * data from.
			 */
			
			/*
			 * With the following two lines we are saying that the head is at node
			 * o (index 0)
			 */
			Node<I> currentNode = this.head;
			int currentNodeIndex = 0;
			
			while(currentNodeIndex < index) {
				// Update currentNode to have the address of the next node
				currentNode = currentNode.next;
				currentNodeIndex++;
			}
			
			element = currentNode.data;
		}
		
		return element;
	}

	@Override
	public I replace(I element, int index) throws IndexOutOfBoundsException {
		
		if(index < 0 || index >= this.size) {
			throw new IndexOutOfBoundsException("Invalid index " + index);
		}
		
		I replacedElement = null;
		
		if(index == 0) {
			//  Get data that is at the head
			 replacedElement = this.head.data;
			 
			 // Place the new element into the head
			 this.head.data = element;
		}else if (index == (this.size - 1)){
			// get data that is at the tail
			replacedElement = this.tail.data;
			
			// Put in the new element into the tail
			this.tail.data = element;
		}else{	
			
			
			Node<I> currentNode = this.head;
			int currentNodeIndex = 0;
			
			while(currentNodeIndex < index) {
				// Update currentNode to have the address of the next node
				currentNode = currentNode.next;
				currentNodeIndex++;
			}
			
			
			// get the element that currently being stored at the index.
			// get the element that is to be replaced
			replacedElement = currentNode.data;
			
			// Next we put in a new element into the currentNode
			currentNode.data = element;
			
		}
		
		
		
		return replacedElement;
	}

	@Override
	public I remove(int index) throws IndexOutOfBoundsException {
		
		if(index < 0 || index >= this.size) {
			throw new IndexOutOfBoundsException("Invalid index " + index);
		}
		
		I removedElement = null;
		
		if(index == 0 && this.size == 1) {
			removedElement = this.head.data;
			this.removeAll();
		}else if (index == 0) {
			removedElement = this.head.data;
			Node<I> nodeTobeRemoved = this.head;
			this.head = this.head.next;
			
			// Unlink the old head from the linkedlist
			nodeTobeRemoved.next = null;
			this.size--;
		}else {
			
			
			Node<I> currentNode = this.head;
			Node<I> previousNode = null;
			int countCurrentNodeLocation = 0;
			
			while(countCurrentNodeLocation < index) {
				previousNode = currentNode;
				currentNode = currentNode.next;
				countCurrentNodeLocation++;
			}
			
			/*
			 * CurrentNode is the node to be removed.
			 * This node also contains the address of the
			 * next node
			 */
			
			// Get the data from the node that we are removing
			removedElement = currentNode.data;
			
			previousNode.next = currentNode.next;
			currentNode.next = null; // unlink
			if(index == this.size - 1) {
				this.tail = previousNode;
			}
			this.size--;
			
		}
		
		return removedElement;
	}

	@Override
	public void removeAll() {
		this.head = null;
		this.tail = null;
		this.size = 0;
		
	}

}
