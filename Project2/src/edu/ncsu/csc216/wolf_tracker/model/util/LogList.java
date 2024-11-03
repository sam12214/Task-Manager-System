package edu.ncsu.csc216.wolf_tracker.model.util;
/**
 * TODO: javadoc
 * 
 * @param <E> (E)
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class LogList<E> implements ILogList<E> {
	
	/** the initial length of the list instance field */
	private static final int INIT_CAP = 10;
	/** the array instance field that contains the elements */
	private E[] list;
	/** the current number of elements of the list */
	private int size;

	
	/**
	 * TODO: javadoc
	 */
	public LogList() {
		
	}

	/**
	 * TODO: javadoc
	 * @param element (E)
	 * @throws NullPointerException 
	 * @throws IllegalArgumentException
	 */
	@Override
	public void addLog(E element) {
		// TODO Auto-generated method stub
		
	}

	
	/**
	 * TODO: javadoc	 
	 * @param idx (int)
	 * @param element (E)
	 * @throws NullPointerException
	 * @throws IllegalArgumentException
	 * @throws IndexOutOfBoundsException
	 */
	@Override
	public void setLog(int idx, E element) {
		// TODO Auto-generated method stub
		
	}

	
	/**
	 * TODO: javadoc
	 * @param idx (int)
	 * @return element (E)
	 * @throws IndexOutOfBoundsException
	 */
	@Override
	public E removeLog(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	
	/**
	 * TODO: javadoc
	 * @param idx (int)
	 * @return element (E)
	 * @throws IndexOutOfBoundsException
	 */
	@Override
	public E getLog(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	
	/**
	 * TODO: javadoc
	 * @return (int)
	 */
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	/**
	 * TODO: javadoc - not sure on the parameter name 
	 * @param listLength (int)
	 */
	private void ensureCapacity(int listLength) {
		
	}

}
