package edu.ncsu.csc216.wolf_tracker.model.util;

/**
 * Creates and allows manipulation of a log that uses an array as an underlying
 * structure. This log is intended to hold Tasks. Functionality is provided for
 * adding elements to the end of the log, editing elements (set), removing
 * elements, retrieving elements, retrieving the size of the log. Maintains the
 * size of the log. Duplicate elements are allowed for logs. Implements ILogList
 * interface.
 * 
 * @param <E> type of the LogList (intended to be Task)
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class LogList<E> implements ILogList<E> {

	/** the initial length of the list */
	private static final int INIT_CAP = 10;

	/** the array that contains the elements */
	private E[] list;

	/** the current number of elements in the list */
	private int size;

	/**
	 * Creates a LogList object. Instantiates a new array that will serve as the
	 * underlying data structure for the LogList. The initial capacity is set to 10
	 * and size is set to 0.
	 */
	public LogList() {

	}

	/**
	 * Adds a specified element to the end of the list. If the list is at capacity
	 * it is "grown" using the ensureCapacity helper method. If the element is null
	 * a NullPointerException is thrown.
	 * 
	 * @param element (E) the specified element to add to the LogList
	 * @throws NullPointerException with message ("Cannot add null element.") if the
	 *                              element parameter is null.
	 */
	@Override
	public void addLog(E element) {
		// TODO Auto-generated method stub

	}

	/**
	 * Sets a log at a specified index to another specified element. If the element
	 * is null a NullPointerException is thrown. If the specified index is out of
	 * bounds for the list an IndexOutOfBoundsException is thrown.
	 * 
	 * @param idx     (int) the spot in the list to set
	 * @param element (E) the element to set the specified index in the list to
	 * @throws NullPointerException      with message ("Cannot add null element.")
	 *                                   if the element parameter is null.
	 * @throws IndexOutOfBoundsException with message ("Invalid index.") if the
	 *                                   index is less than zero or greater
	 *                                   than/equal to the current size instance
	 *                                   field.
	 */
	@Override
	public void setLog(int idx, E element) { // TODO should we be able to set at idx = size? seems like it -- MAYBE? -
												// maybe call add method to do so? -- eh probrably not supposed to be
												// able to set at size
		// TODO Auto-generated method stub

	}

	/**
	 * Removes the log at the specified index. The element removed is returned. If
	 * the specified index is out of bounds for the list an
	 * IndexOutOfBoundsException is thrown.
	 * 
	 * @param idx (int) the spot in the list to remove
	 * @return element (E) the element that was removed from the list
	 * @throws IndexOutOfBoundsException with message ("Invalid index.") if the
	 *                                   index is less than zero or greater
	 *                                   than/equal to the current size instance
	 *                                   field.
	 */
	@Override
	public E removeLog(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * Returns the log at the specified index. If the index is out of bounds for the
	 * list an IndexOutOfBoundsException is thrown.
	 * 
	 * @param idx (int) the spot in the list to get
	 * @return element (E) the element at the specified index
	 * @throws IndexOutOfBoundsException with message ("Invalid index.") if the
	 *                                   index is less than zero or greater
	 *                                   than/equal to the current size instance
	 *                                   field.
	 */
	@Override
	public E getLog(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * Returns the current size of the list (number of logged elements).
	 * 
	 * @return (int) the number of logged elements
	 */
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	/**
	 * Ensures that the current capacity of the list is not equal to the number of
	 * logged elements. If the number of logged elements is equal to capacity the a
	 * new list is created that is double the capacity of the initial one. All
	 * elements in the previous list are copied in the order added.
	 * 
	 * @param newCapacity (int) the capacity of the new list
	 */
	private void ensureCapacity(int newCapacity) {

	}

}
