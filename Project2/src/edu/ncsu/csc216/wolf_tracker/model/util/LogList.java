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
	 * TODO: javadoc
	 */
	public LogList() {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param element (E)
	 * 
	 * @throws NullPointerException     with message ("Cannot add null element.") if
	 *                                  the element parameter is null.
	 * @throws IllegalArgumentException [TODO Do we remove the @throws tag here?
	 *                                  :"can throw IllegalArgumentExceptions, our
	 *                                  implementation doesn't have a situation
	 *                                  where an element would be rejected."]
	 */
	@Override
	public void addLog(E element) {
		// TODO Auto-generated method stub

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param idx     (int)
	 * @param element (E)
	 * 
	 * @throws NullPointerException      with message ("Cannot add null element.")
	 *                                   if the element parameter is null.
	 * @throws IllegalArgumentException  [TODO Do we remove the @throws tag here?
	 *                                   :"can throw IllegalArgumentExceptions, our
	 *                                   implementation doesn’t have a situation
	 *                                   where an element would be rejected."]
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
	 * TODO: javadoc
	 * 
	 * @param idx (int)
	 * @return element (E)
	 * 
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
	 * TODO: javadoc
	 * 
	 * @param idx (int)
	 * @return element (E)
	 * 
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
	 * TODO: javadoc
	 * 
	 * @return (int)
	 */
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	/**
	 * TODO: javadoc - not sure on the parameter name
	 * 
	 * @param listLength (int)
	 */
	private void ensureCapacity(int listLength) {

	}

}
