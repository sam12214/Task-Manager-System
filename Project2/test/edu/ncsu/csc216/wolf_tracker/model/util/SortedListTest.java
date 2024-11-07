/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.util;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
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
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#contains(java.lang.Comparable)}.
	 */
	@Test
	void testContains() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#get(int)}.
	 */
	@Test
	void testGet() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.SortedList#size()}.
	 */
	@Test
	void testSize() {
		fail("Not yet implemented");
	}

}
