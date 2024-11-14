package edu.ncsu.csc216.wolf_tracker.model.util;

/**
 * Creates and allows manipulation of a log that uses an array as an underlying
 * structure. This log is intended to hold Tasks. Functionality is provided for
 * adding elements to the end of the log, editing elements (set), removing
 * elements, retrieving elements, retrieving the size of the log. Maintains the
 * size of the log. Duplicate elements are allowed for logs. Implements ILogList
 * interface. Initial capacity of 10 that doubles each time the capacity is reached. 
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
	@SuppressWarnings("unchecked")
	public LogList() {
		list = (E[]) new Object[INIT_CAP];
		size = 0;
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
		if(element == null) {
			throw new NullPointerException("Cannot add null element.");
		}
				
		list[size] = element;
		size++;
		
		ensureCapacity(list.length);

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
	public void setLog(int idx, E element) {
		if (element == null) {
			throw new NullPointerException("Cannot add null element.");
		}
		if (idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		
		list[idx] =  element;
		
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
		if (idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		
		E removedElement = list[idx];
		
		for (int i = idx; i < size; i++) {
			list[i] = list[i + 1];
		}

		size--;
		
		return removedElement;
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
		if (idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		return list[idx];
	}

	/**
	 * Returns the current size of the list (number of logged elements).
	 * 
	 * @return (int) the number of logged elements
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Ensures that the current capacity of the list is not equal to the number of
	 * logged elements. If the number of logged elements is equal to capacity the a
	 * new list is created that is double the capacity of the initial one. All
	 * elements in the previous list are copied in the order added.
	 * 
	 * @param capacity (int) the capacity of the new list
	 */
	@SuppressWarnings("unchecked")
	private void ensureCapacity(int capacity) {
		if(capacity == size) {
			int newCapacity = capacity * 2;
			
			E[] newArray = (E[]) new Object[newCapacity];
			for (int i = 0; i < capacity; i++) {
				newArray[i] = list[i];
			}

			list = newArray;
		}
	}

}
