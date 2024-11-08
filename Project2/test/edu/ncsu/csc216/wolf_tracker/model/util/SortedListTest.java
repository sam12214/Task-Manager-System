/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.util;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

/**
 * Test class for the SortedList class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class SortedListTest {
	
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String A = "Analysis";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String B = "Breakdown";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String C = "Cypher";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String D = "Detective";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String E = "Education";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String F = "Fortitude";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String G = "Geriatric";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String H = "History";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String I = "Iowa";
	/** strings to be added to the sorted list in place of AbstractTaskLog */
	private static final String J = "Just Dance 3";


	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#SortedList()}.
	 */
	@Test
	void testSortedList() {
		SortedList<String> sorted = new SortedList<String>();
		assertEquals(0, sorted.size());
		assertFalse(sorted.contains(A));
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#add(java.lang.Comparable)}.
	 */
	@Test
	void testAdd() {
		SortedList<String> sorted = new SortedList<String>();
		// testing the throws and that an element can be added:
		assertAll(
				() -> assertEquals(0, sorted.size()),
				() -> assertDoesNotThrow(() -> sorted.add(B)),
				() -> assertEquals(1, sorted.size()),
				// testing that adding a duplicate method throws an IAE
				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(B)),
				() -> assertEquals(1, sorted.size()),
				() -> assertThrows(NullPointerException.class, () -> sorted.add(null)),
				() -> assertEquals(1, sorted.size()),
				() -> assertEquals(B, sorted.get(0))
		);
		
		// now testing that new elements are added in their correct spot:
		assertAll(
				() -> assertDoesNotThrow(() -> sorted.add(I)),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(I, sorted.get(1)),
				// adding to the middle of the list:
				() -> assertDoesNotThrow(() -> sorted.add(F)),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(F, sorted.get(1)),
				() -> assertEquals(I, sorted.get(2)),
				// adding to the front of the list:
				() -> assertDoesNotThrow(() -> sorted.add(A)),
				() -> assertEquals(A, sorted.get(0)),
				() -> assertEquals(B, sorted.get(1)),
				() -> assertEquals(F, sorted.get(2)),
				() -> assertEquals(I, sorted.get(3)),
				// adding to the end of the list:
				() -> assertDoesNotThrow(() -> sorted.add(J)),
				() -> assertEquals(A, sorted.get(0)),
				() -> assertEquals(B, sorted.get(1)),
				() -> assertEquals(F, sorted.get(2)),
				() -> assertEquals(I, sorted.get(3)),
				() -> assertEquals(J, sorted.get(4)),
				// testing duplicate throws no matter where in the list the duplicate is:
				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(A)),
				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(B)),
				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(F)),
				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(I)),
				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(J))
				// testing that it is case insensitive:
//				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(A.toLowerCase())),
//				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(B.toLowerCase())),
//				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(F.toLowerCase())),
//				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(I.toLowerCase())),
//				() -> assertThrows(IllegalArgumentException.class, () -> sorted.add(J.toLowerCase())) // invalid for Strings compareTo() method
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#remove(int)}.
	 */
	@Test
	void testRemove() {
		// adding a bunch to the list:
		SortedList<String> sorted = new SortedList<String>();
		// removing from empty:
		assertThrows(IndexOutOfBoundsException.class, () -> sorted.remove(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> sorted.remove(0));
		assertThrows(IndexOutOfBoundsException.class, () -> sorted.remove(1));
		sorted.add(A);
		sorted.add(J);
		sorted.add(B);
		sorted.add(I);
		sorted.add(C);
		sorted.add(H);
		sorted.add(D);
		sorted.add(G);
		sorted.add(E);
		sorted.add(F);
		// ensuring they are in the proper order:
		assertAll(
				() -> assertEquals(10, sorted.size()),
				() -> assertEquals(A, sorted.get(0)),
				() -> assertEquals(B, sorted.get(1)),
				() -> assertEquals(C, sorted.get(2)),
				() -> assertEquals(D, sorted.get(3)),
				() -> assertEquals(E, sorted.get(4)),
				() -> assertEquals(F, sorted.get(5)),
				() -> assertEquals(G, sorted.get(6)),
				() -> assertEquals(H, sorted.get(7)),
				() -> assertEquals(I, sorted.get(8)),
				() -> assertEquals(J, sorted.get(9))
				);
		
		// starting to remove:
		// remove from back:
		assertAll(
				() -> assertEquals(J, sorted.remove(9)),
				() -> assertEquals(9, sorted.size()),
				() -> assertEquals(A, sorted.get(0)),
				() -> assertEquals(B, sorted.get(1)),
				() -> assertEquals(C, sorted.get(2)),
				() -> assertEquals(D, sorted.get(3)),
				() -> assertEquals(E, sorted.get(4)),
				() -> assertEquals(F, sorted.get(5)),
				() -> assertEquals(G, sorted.get(6)),
				() -> assertEquals(H, sorted.get(7)),
				() -> assertEquals(I, sorted.get(8)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(10))
				);
		
		
		// remove from middle:
		assertAll(
				() -> assertEquals(E, sorted.remove(4)),
				() -> assertEquals(8, sorted.size()),
				() -> assertEquals(A, sorted.get(0)),
				() -> assertEquals(B, sorted.get(1)),
				() -> assertEquals(C, sorted.get(2)),
				() -> assertEquals(D, sorted.get(3)),
				() -> assertEquals(F, sorted.get(4)),
				() -> assertEquals(G, sorted.get(5)),
				() -> assertEquals(H, sorted.get(6)),
				() -> assertEquals(I, sorted.get(7)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(8))
				);

		
		// removing from the front:
		assertAll(
				() -> assertEquals(A, sorted.remove(0)),
				() -> assertEquals(7, sorted.size()),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(C, sorted.get(1)),
				() -> assertEquals(D, sorted.get(2)),
				() -> assertEquals(F, sorted.get(3)),
				() -> assertEquals(G, sorted.get(4)),
				() -> assertEquals(H, sorted.get(5)),
				() -> assertEquals(I, sorted.get(6)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(7))
				);
		
		
		// removing to empty, twice from rear. twice from middle, twice from front:
		assertAll(
				// from front 1:
				() -> assertEquals(I, sorted.remove(6)),
				() -> assertEquals(6, sorted.size()),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(C, sorted.get(1)),
				() -> assertEquals(D, sorted.get(2)),
				() -> assertEquals(F, sorted.get(3)),
				() -> assertEquals(G, sorted.get(4)),
				() -> assertEquals(H, sorted.get(5)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(6)),
				
				// from front 2:
				() -> assertEquals(H, sorted.remove(5)),
				() -> assertEquals(5, sorted.size()),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(C, sorted.get(1)),
				() -> assertEquals(D, sorted.get(2)),
				() -> assertEquals(F, sorted.get(3)),
				() -> assertEquals(G, sorted.get(4)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(5)),
				
				// from middle 1:
				() -> assertEquals(D, sorted.remove(2)),
				() -> assertEquals(4, sorted.size()),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(C, sorted.get(1)),
				() -> assertEquals(F, sorted.get(2)),
				() -> assertEquals(G, sorted.get(3)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(4)),
				
				// from middle 2:
				() -> assertEquals(F, sorted.remove(2)),
				() -> assertEquals(3, sorted.size()),
				() -> assertEquals(B, sorted.get(0)),
				() -> assertEquals(C, sorted.get(1)),
				() -> assertEquals(G, sorted.get(2)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(3)),
				
				// from front 1:
				() -> assertEquals(B, sorted.remove(0)),
				() -> assertEquals(2, sorted.size()),
				() -> assertEquals(C, sorted.get(0)),
				() -> assertEquals(G, sorted.get(1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(2)),
				
				// from front 2:
				() -> assertEquals(C, sorted.remove(0)),
				() -> assertEquals(1, sorted.size()),
				() -> assertEquals(G, sorted.get(0)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(1)),
				
				// removing to empty:
				() -> assertEquals(G, sorted.remove(0)),
				() -> assertEquals(0, sorted.size()),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(0))
				
				);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#contains(java.lang.Comparable)}.
	 */
	@Test
	void testContains() {
		SortedList<String> sorted = new SortedList<String>();
		// adding several to the list:
		assertFalse(sorted.contains(A));
		sorted.add(A);
		assertTrue(sorted.contains(A));
		sorted.add(B);
		sorted.add(C);
		
		
		assertTrue(sorted.contains(A));
		assertTrue(sorted.contains(B));
		assertTrue(sorted.contains(C));
		assertFalse(sorted.contains(D));
		assertFalse(sorted.contains(E));
		assertFalse(sorted.contains(F));
		assertFalse(sorted.contains(G));
		assertFalse(sorted.contains(H));
		assertFalse(sorted.contains(I));
		assertFalse(sorted.contains(J));
		
		sorted.remove(0);
		assertFalse(sorted.contains(A));
		assertTrue(sorted.contains(B));
		assertTrue(sorted.contains(C));
		
		sorted.remove(1);
		assertFalse(sorted.contains(A));
		assertTrue(sorted.contains(B));
		assertFalse(sorted.contains(C));
		
		sorted.remove(0);
		assertFalse(sorted.contains(A));
		assertFalse(sorted.contains(B));
		assertFalse(sorted.contains(C));
		
		
		sorted.add(A);
		sorted.add(B);
		sorted.add(C);
//		assertThrows(NullPointerException.class, () -> sorted.contains(null));
		assertFalse(sorted.contains(null));
		assertFalse(sorted.contains(""));
		
		
		
	}

	
	//////////////////////////////////////////////////
	// Below methods tested extensively elsewhere: //
	////////////////////////////////////////////////
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#get(int)}.
	 */
	@Test
	void testGet() { // get has been tested extensively elsewhere, other than its error cases of negative indexes and from empty list.
		SortedList<String> sorted = new SortedList<String>();
		// getting from empty:
		assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(0));
		assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(1));
		sorted.add(A);
		sorted.add(J);
		sorted.add(B);
		sorted.add(I);
		sorted.add(C);
		sorted.add(H);
		sorted.add(D);
		sorted.add(G);
		sorted.add(E);
		sorted.add(F);
		assertAll(
				() -> assertEquals(10, sorted.size()),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(-1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> sorted.get(10)),
				() -> assertEquals(A, sorted.get(0)),
				() -> assertEquals(B, sorted.get(1)),
				() -> assertEquals(C, sorted.get(2)),
				() -> assertEquals(D, sorted.get(3)),
				() -> assertEquals(E, sorted.get(4)),
				() -> assertEquals(F, sorted.get(5)),
				() -> assertEquals(G, sorted.get(6)),
				() -> assertEquals(H, sorted.get(7)),
				() -> assertEquals(I, sorted.get(8)),
				() -> assertEquals(J, sorted.get(9))
				);
		
	}

//	/**
//	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#size()}.
//	 */
//	@Test
//	void testSize() {
//		fail("Not yet implemented");
//	}

}
