
public class ArrayBasedSet<E extends Comparable<? super E>> implements SetInterface<E> {

	private final int CAPACITY = 10;
	private Object arraySet [];
	
	private int size;
	
	
	/*
	 * This constructor is used to construct an empty set
	 */
	public ArrayBasedSet() {
		this.arraySet = new Object[CAPACITY];
		this.size = 0;
		
	}
	
	
	@Override
	public boolean add(E element) throws NullPointerException {

		if(element == null) {
			throw new NullPointerException("You cannot add a null value");
		}

		if(this.contains(element)) {
			return false;
		}else {
			
			if(this.size == this.arraySet.length) {
				this.resize();
			}
			
			
			this.arraySet[this.size] = element;
			this.size++;
			
			return true;
		}
	}

	@Override
	public boolean remove(E element) throws NullPointerException{
		if(element == null) {
			throw new NullPointerException("You cannot add a null value");
		}
		
		
		if(!this.contains(element)) {
			return false;
		}else {
			int tempIndex = -1;
			
			// Search index where the value is being stored.
			// the index of the element to be removed
			for(int i = 0; i < this.size; i++) {
				if  ( ((E)this.arraySet[i]).compareTo(element) == 0) {
					tempIndex = i;
				}
			}
			
			
			// another loop to shift
			for(int i = tempIndex; i < this.size - 1; i++) {
				this.arraySet[i] = this.arraySet[i + 1];
			}
			this.size--;
			
			return true;
		}
		
		
	}

	@Override
	public int size() {
		
		return this.size;
	}

	@Override
	public boolean isEmpty() {
		return (this.size == 0);
	}

	@Override
	public boolean contains(E element) {
		
		if(element == null) {
			throw new NullPointerException("You cannot add a null value");
		}
		
		for(int i = 0; i < this.size; i++) {
			
			if  ( ((E)this.arraySet[i]).compareTo(element) == 0) {
				return true;
			}
		}
		
		return false;
	}

	@Override
	public void clear() {
		
		this.arraySet = new Object[CAPACITY];
		this.size = 0;
		
	}
	
	
	// Helper methods
	
	private void resize() {
		Object [] arrayCopy = new Object[this.arraySet.length * 2];
		
		for(int i = 0; i < this.size; i++) {
			arrayCopy[i] = arraySet[i];
		}
		
		this.arraySet = arrayCopy;
	}
	
	public static void main(String [] args) {
		ArrayBasedSet <Integer> set = new ArrayBasedSet<Integer> ();
		
		System.out.println(set.add(90));
		System.out.println(set.add(90));
		System.out.println(set.add(50));
		System.out.println(set.add(30));
		System.out.println(set.add(80));
		System.out.println(set.size());
		
		System.out.println(set.remove(100));
		System.out.println(set.remove(90));
		System.out.println(set.size());
		
		
		ArrayBasedSet <Double> set1 = new ArrayBasedSet<Double> ();
		
		
		
	}

}
