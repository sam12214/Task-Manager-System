package edu.ncsu.csc216.wolf_tracker.model.util;

public class SortedList<E extends Comparable<E>> implements ISortedList<E> {

	//////////////////////
	// instance fields //
	////////////////////
	
	private int size;
	private ListNode front;
	
	
	///////////////////
	// constructor: //
	/////////////////
	
	public SortedList() {
		
	}
	
	
	///////////////
	// methods: //
	/////////////
	
	
	@Override
	public void add(E element) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public E remove(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean contains(E element) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public E get(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	
	
	////////////////////////////////
	// inner class for the nodes //
	//////////////////////////////
	
	
	
	
	
	private class ListNode {
		public E data;
		public ListNode next;
		
		ListNode(E data, ListNode next){
			
		}
	}

}
