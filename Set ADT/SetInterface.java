
public interface SetInterface <E extends Comparable<? super E>> {

	
	/**
	 * This method is used to add the specified element to the set 
	 * if the element does not already exist in the set.
	 * 
	 * 
	 * This returns true if the elements is successfully added to the set.
	 * 
	 * Otherwise, false.
	 * @param element
	 * @throws NullPointerException
	 * @return 
	 */
	public boolean add(E element) throws NullPointerException;
	
	/**
	 * This method is used to remove the specified element from the
	 * set.
	 * 
	 * If they set it empty false. If the element to be removed it is not 
	 * in the set, return false. Otherwise, remove the element and return true.
	 * @param element
	 * @return
	 */
	public boolean remove(E element) throws NullPointerException;
	
	/**
	 * This method returns the count of the elements that are currently
	 * stored in the set.
	 * @return
	 */
	public int size();
	
	/**
	 * This methods return true if the set is empty. Otherwise, it returns false.
	 * @return
	 */
	public boolean isEmpty();
	
	/**
	 * This method checks to see if the sets contains the given element.
	 * 
	 * If the specified element is in the set, the method returns true. 
	 * Otherwise, the method returns false.
	 * @param element
	 * @return
	 */
	public boolean contains(E element) throws NullPointerException;
	
	
	public void clear();
	
}
