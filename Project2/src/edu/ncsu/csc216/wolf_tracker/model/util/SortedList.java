package edu.ncsu.csc216.wolf_tracker.model.util;

/**
 * Creates and allows manipulation of a list that uses linked nodes as an
 * underlying data structure. All elements in the list are maintained to be in
 * sorted order as specified by the list type's Comparable implementation.
 * Provides functionality for adding an element in sorted order, removing an
 * element, checking if an element is in the list, retrieving an element, and
 * retrieving the size of the list. Maintains the size of the list. Implements
 * ISortedList and requires that any clients extend Comparable.
 * 
 * @param <E> type of the SortedList, must implement Comparable
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class SortedList<E extends Comparable<E>> implements ISortedList<E> {

	//////////////////////
	// instance fields //
	////////////////////

	/**
	 * the current size of the list (the number of elements/nodes contained within
	 * the list)
	 */
	private int size;
	
	/** the ListNode that represents the front of the list (the 0th index) */
	private ListNode front;

	///////////////////
	// constructor: //
	/////////////////

	/**
	 * Constructor for the sorted list class. Sets the size to 0 and the front node
	 * to null.
	 */
	public SortedList() {

	}

	///////////////
	// methods: //
	/////////////

	/**
	 * TODO: javadoc
	 * 
	 * @param element (E) the element to be added to the list in sorted order
	 * 
	 * @throws NullPointerException     with message ("Cannot add null element.") if
	 *                                  the element parameter is null.
	 * @throws IllegalArgumentException with message ("Cannot add duplicate
	 *                                  duplicate element") if the element
	 *                                  parameter's compareTo() method returns 0.
	 */
	@Override
	public void add(E element) {
		// TODO Auto-generated method stub

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param idx (int)
	 * @return (E)
	 * 
	 * @throws IndexOutOfBoundsException with message ("Invalid index.") if the
	 *                                   index is less than zero or greater
	 *                                   than/equal to the current size instance
	 *                                   field.
	 */
	@Override
	public E remove(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param element (E)
	 * @return (boolean)
	 */
	@Override
	public boolean contains(E element) {
		// TODO Auto-generated method stub
		return false;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param idx (int)
	 * @return (E)
	 * 
	 * @throws IndexOutOfBoundsException with message ("Invalid index.") if the
	 *                                   index is less than zero or greater
	 *                                   than/equal to the current size instance
	 *                                   field.
	 */
	@Override
	public E get(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * Getter for the size instance field, returns the number of elements in the
	 * list (the number of nodes in this linked list).
	 * 
	 * @return number of elements in the list
	 */
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	////////////////////////////////
	// inner class for the nodes //
	//////////////////////////////

	/**
	 * TODO: javadoc
	 */
	private class ListNode {
		/** the element stored in this node */
		public E data;
		/** the ListNode that comes next in this linked list */
		public ListNode next;

		/**
		 * TODO: javadoc
		 * 
		 * @param data (E)
		 * @param next (ListNode)
		 */
		ListNode(E data, ListNode next) {
			this.data = data;
			this.next = next;
		}
	}

}
