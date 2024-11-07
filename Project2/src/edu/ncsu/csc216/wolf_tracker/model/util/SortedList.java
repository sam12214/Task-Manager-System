package edu.ncsu.csc216.wolf_tracker.model.util;

/**
 * Creates and allows manipulation of a list that uses linked nodes as an
 * underlying data structure. All elements in the list are maintained to be in
 * sorted order as specified by the list type's Comparable implementation.
 * Provides functionality for adding an element in sorted order, removing an
 * element, checking if an element is in the list, retrieving an element, and
 * retrieving the size of the list. Maintains the size of the list. Implements
 * ISortedList and requires that any clients extend Comparable. Holds the
 * ListNode inner class.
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
	 * Creates a SortedList object. Initializes size to zero and front to null.
	 */
	public SortedList() {

	}

	///////////////
	// methods: //
	/////////////

	/**
	 * Adds a specified element to the list in sorted order based off the clients
	 * implementation of Comparable. If the specified element is null a
	 * NullPointerException is thrown. If the specified element is a duplicate of an
	 * element already in the list an IllegalArgumentException is thrown.
	 * 
	 * @param element (E) the element to be added to the list in sorted order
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
	 * Removes an element from the list based on a specified index. The removed
	 * element is returned. If the specified index is out of bounds for the list an
	 * IndexOutOfBoundsException is thrown.
	 * 
	 * @param idx (int) the specified index to remove an element from
	 * @return (E) the element removed from the list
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
	 * Determines whether or not the list contains a specified element. If the list
	 * does contain specified element true is returned, otherwise false.
	 * 
	 * @param element (E) the element to search for
	 * @return (boolean) true if the element is in the list, otherwise false
	 */
	@Override
	public boolean contains(E element) {
		// TODO Auto-generated method stub
		return false;
	}

	/**
	 * Returns the element at a specified index. If the specified index is out of
	 * bounds for the list an IndexOutOfBoundsException is thrown.
	 * 
	 * @param idx (int) the specified index of the element to retrieve
	 * @return (E) the element at the specified index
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
	 * Represent the linked nodes that make up the SortedList. Holds information for
	 * each node's data and reference for the node coming after it. Inner class of
	 * SortedList.
	 */
	private class ListNode {

		/** the element stored in this node */
		public E data;

		/** the ListNode that comes next in this linked list */
		public ListNode next;

		/**
		 * Creates a ListNode object to serve as an element in the SortedList.
		 * 
		 * @param data (E) the data for the node
		 * @param next (ListNode) the reference for the succeeding node
		 */
		ListNode(E data, ListNode next) {
			this.data = data;
			this.next = next;
		}
	}

}
