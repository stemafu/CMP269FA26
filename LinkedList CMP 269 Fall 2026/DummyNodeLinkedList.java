import java.util.Iterator;

public class DummyNodeLinkedList<I extends Comparable<? super I>>
implements ListInterface<I>{
	
	private Node<I> head;
	private Node<I> tail;
	private int size;
	
	/*
	 * This constructor is used to create an empty linkedlist
	 */
	public DummyNodeLinkedList() {
		// Create a dummy node
		
		Node<I> dummyNode = new Node<I>(null);
		this.head = dummyNode;
		this.tail = dummyNode;
		this.size = 0;
		
	}

	@Override
	public ListInterface<I> copy() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void add(I element) {

		Node<I> node = new Node<I>(element);
		this.tail.setNext(node);
		this.tail = node;
		this.size++;
		
	}

	@Override
	public void add(I element, int index) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public I get(int index) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public I replace(I element, int index) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public I remove(int index) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void removeAll() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean hasNext() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public I next() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterator<I> iterator() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
