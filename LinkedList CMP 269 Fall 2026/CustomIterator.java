import java.util.Iterator;

import java.util.Vector;

public class CustomIterator<I> implements Iterator<I> {

	private Vector<I> vector;
	
	
	public CustomIterator(Vector<I> vector) {
		this.vector = vector;
	}
	
	
	@Override
	public boolean hasNext() {
		
		return !this.vector.isEmpty();
	}

	@Override
	public I next() {
		I nextItem = vector.get(0);
		
		vector.remove(0);
		return nextItem;
	}

}
