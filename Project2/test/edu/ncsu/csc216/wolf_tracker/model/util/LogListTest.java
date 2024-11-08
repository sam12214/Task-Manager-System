/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.util;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

/**
 * Test class for the LogList class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class LogListTest {
	
	/** strings to be added to the loglist in place of log - log1 */
	private static final String LOG1 = "log1";
	/** strings to be added to the loglist in place of log - log2 */
	private static final String LOG2 = "log2";
	/** strings to be added to the loglist in place of log - log3 */
	private static final String LOG3 = "log3";
	/** strings to be added to the loglist in place of log - log4 */
	private static final String LOG4 = "log4";
	/** strings to be added to the loglist in place of log - log5 */
	private static final String LOG5 = "log5";
	/** strings to be added to the loglist in place of log - log6 */
	private static final String LOG6 = "log6";
	/** strings to be added to the loglist in place of log - log7 */
	private static final String LOG7 = "log7";
	/** strings to be added to the loglist in place of log - log8 */
	private static final String LOG8 = "log8";
	/** strings to be added to the loglist in place of log - log9 */
	private static final String LOG9 = "log9";
	/** strings to be added to the loglist in place of log - log10 */
	private static final String LOG10 = "log10";
	/** strings to be added to the loglist in place of log - log11 */
	private static final String LOG_OVER_INIT_CAPACITY = "log11";

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.LogList#LogList()}.
	 */
	@Test
	void testLogList() {
		LogList<String> logs = new LogList<String>();
		assertEquals(0, logs.size());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.LogList#addLog(java.lang.Object)}.
	 */
	@Test
	void testAddLog() {
		LogList<String> logs = new LogList<String>();
		assertEquals(0, logs.size());
		assertThrows(NullPointerException.class, () -> logs.addLog(null));
		assertEquals(0, logs.size());
		
		assertAll(
				() -> logs.addLog(LOG1),
				() -> assertEquals(1, logs.size()),
				() -> logs.addLog(LOG2),
				() -> assertEquals(2, logs.size()),
				() -> logs.addLog(LOG3),
				() -> assertEquals(3, logs.size()),
				() -> logs.addLog(LOG4),
				() -> assertEquals(4, logs.size()),
				() -> logs.addLog(LOG5),
				() -> assertEquals(5, logs.size()),
				() -> logs.addLog(LOG6),
				() -> assertEquals(6, logs.size()),
				() -> logs.addLog(LOG7),
				() -> assertEquals(7, logs.size()),
				() -> logs.addLog(LOG8),
				() -> assertEquals(8, logs.size()),
				() -> logs.addLog(LOG9),
				() -> assertEquals(9, logs.size()),
				() -> logs.addLog(LOG10),
				() -> assertEquals(10, logs.size()),
				// adding past initial capacity
				() -> assertDoesNotThrow(() -> logs.addLog(LOG_OVER_INIT_CAPACITY)),
				() -> assertEquals(11, logs.size())
				);
		
	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.LogList#getLog(int)}.
	 */
	@Test
	void testGetLog() {
		LogList<String> logs = new LogList<String>();
		assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(-1)); // negative index
		assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(0)); // index at size
		assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(1)); // index above size
		
		// adding log1
		logs.addLog(LOG1);
		
		assertAll(
				() -> assertEquals(logs.size(), 1),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(1)) // index at size
				);
		
		// adding log2
		logs.addLog(LOG2);
		assertAll(
				() -> assertEquals(logs.size(), 2),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(2)) // index at size

				);
		
		
		// adding log3
		logs.addLog(LOG3);
		assertAll(
				() -> assertEquals(logs.size(), 3),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(3)) // index at size

				);
		
		
		// adding log4
		logs.addLog(LOG4);
		assertAll(
				() -> assertEquals(logs.size(), 4),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(4)) // index at size

				);
		
		
		// adding log5
		logs.addLog(LOG5);
		assertAll(
				() -> assertEquals(logs.size(), 5),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(5)) // index at size

				);
		
		
		// adding log6
		logs.addLog(LOG6);
		assertAll(
				() -> assertEquals(logs.size(), 6),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(6)) // index at size

				);
		
		
		// adding log7
		logs.addLog(LOG7);
		assertAll(
				() -> assertEquals(logs.size(), 7),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(7)) // index at size

				);
		
		// adding log8
		logs.addLog(LOG8);
		assertAll(
				() -> assertEquals(logs.size(), 8),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(8)) // index at size

				);
		
		
		// adding log9
		logs.addLog(LOG9);
		assertAll(
				() -> assertEquals(logs.size(), 9),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(9)) // index at size

				);
		
		
		// adding log10
		logs.addLog(LOG10);
		assertAll(
				() -> assertEquals(logs.size(), 10),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),

				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(10)) // index at size

				);
		
		
		// adding logOverInitCapacity
		logs.addLog(LOG_OVER_INIT_CAPACITY);
		assertAll(
				() -> assertEquals(logs.size(), 11),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(11)) // index at size
				
				);
		
		// testing adding a duplicate:
		assertDoesNotThrow(() -> logs.addLog(LOG1));
		assertEquals(12, logs.size());
		assertEquals(LOG1, logs.getLog(11));
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.LogList#setLog(int, java.lang.Object)}.
	 */
	@Test
	void testSetLog() {
		LogList<String> logs = new LogList<String>();
		String yetToBeSet = "yet to be set";
		assertThrows(IndexOutOfBoundsException.class, () -> logs.setLog(-1, LOG1)); // negative index
		assertThrows(IndexOutOfBoundsException.class, () -> logs.setLog(0, LOG1)); // set at size
		assertThrows(IndexOutOfBoundsException.class, () -> logs.setLog(1, LOG1)); // set above size
		logs.addLog(LOG1); // 1
		// testing set at size = 1
		assertDoesNotThrow(() -> logs.setLog(0, yetToBeSet));
		assertEquals(yetToBeSet, logs.getLog(0));
		
		logs.addLog(yetToBeSet); // 2
		logs.addLog(yetToBeSet); // 3
		logs.addLog(yetToBeSet); // 4
		logs.addLog(yetToBeSet); // 5
		logs.addLog(yetToBeSet); // 6
		logs.addLog(yetToBeSet); // 7
		logs.addLog(yetToBeSet); // 8
		logs.addLog(yetToBeSet); // 9
		logs.addLog(yetToBeSet); // 10
		logs.addLog(yetToBeSet); // 11
		
		
		// setting at index size - 1
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(10, LOG_OVER_INIT_CAPACITY)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(yetToBeSet, logs.getLog(4)),
				() -> assertEquals(yetToBeSet, logs.getLog(5)),
				() -> assertEquals(yetToBeSet, logs.getLog(6)),
				() -> assertEquals(yetToBeSet, logs.getLog(7)),
				() -> assertEquals(yetToBeSet, logs.getLog(8)),
				() -> assertEquals(yetToBeSet, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// setting at index size - 2
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(9, LOG10)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(yetToBeSet, logs.getLog(4)),
				() -> assertEquals(yetToBeSet, logs.getLog(5)),
				() -> assertEquals(yetToBeSet, logs.getLog(6)),
				() -> assertEquals(yetToBeSet, logs.getLog(7)),
				() -> assertEquals(yetToBeSet, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// setting at index size - 3
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(8, LOG9)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(yetToBeSet, logs.getLog(4)),
				() -> assertEquals(yetToBeSet, logs.getLog(5)),
				() -> assertEquals(yetToBeSet, logs.getLog(6)),
				() -> assertEquals(yetToBeSet, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// setting at index size - 4
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(7, LOG8)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(yetToBeSet, logs.getLog(4)),
				() -> assertEquals(yetToBeSet, logs.getLog(5)),
				() -> assertEquals(yetToBeSet, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// setting at index size - 5
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(6, LOG7)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(yetToBeSet, logs.getLog(4)),
				() -> assertEquals(yetToBeSet, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// setting at index size - 6
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(5, LOG6)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(yetToBeSet, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		
		// setting at index size - 7
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(4, LOG5)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(yetToBeSet, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		
		// setting at index size - 8
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(3, LOG4)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(yetToBeSet, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// setting at index size - 9
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(2, LOG3)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(yetToBeSet, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		
		// setting at index size - 10
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(1, LOG2)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(yetToBeSet, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		
		// setting at index size - size
		assertAll(
				// setting from the back
				() -> assertDoesNotThrow(() -> logs.setLog(0, LOG1)),
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))

				
				);
		
		// NPE test:
		assertAll(
				() -> assertThrows(NullPointerException.class, () -> logs.setLog(0, null)),
				// test that the list was not modified:
				() -> assertEquals(11, logs.size()),
				() -> assertEquals(LOG1, logs.getLog(0)),
				() -> assertEquals(LOG2, logs.getLog(1)),
				() -> assertEquals(LOG3, logs.getLog(2)),
				() -> assertEquals(LOG4, logs.getLog(3)),
				() -> assertEquals(LOG5, logs.getLog(4)),
				() -> assertEquals(LOG6, logs.getLog(5)),
				() -> assertEquals(LOG7, logs.getLog(6)),
				() -> assertEquals(LOG8, logs.getLog(7)),
				() -> assertEquals(LOG9, logs.getLog(8)),
				() -> assertEquals(LOG10, logs.getLog(9)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(10))
				
				);
		



		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.LogList#removeLog(int)}.
	 */
	@Test
	void testRemoveLog() {
		LogList<String> logs = new LogList<String>();
		assertThrows(IndexOutOfBoundsException.class, () -> logs.removeLog(-1)); // removing from negative index (size - 1)
		assertThrows(IndexOutOfBoundsException.class, () -> logs.removeLog(0)); // removing from index at size
		assertThrows(IndexOutOfBoundsException.class, () -> logs.removeLog(1)); // removing from index at size + 1
		// populating the logs list
		logs.addLog(LOG1);
		logs.addLog(LOG2);
		logs.addLog(LOG3);
		logs.addLog(LOG4);
		logs.addLog(LOG5);
		logs.addLog(LOG6);
		logs.addLog(LOG7);
		logs.addLog(LOG8);
		logs.addLog(LOG9);
		logs.addLog(LOG10);
		logs.addLog(LOG_OVER_INIT_CAPACITY);
		
		// removing:
		// removing from the front:
		assertAll(
				() -> assertEquals(LOG1, logs.removeLog(0)),
				// testing that the rest of the list is unchanged
				() -> assertEquals(10, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertEquals(LOG6, logs.getLog(4)),
				() -> assertEquals(LOG7, logs.getLog(5)),
				() -> assertEquals(LOG8, logs.getLog(6)),
				() -> assertEquals(LOG9, logs.getLog(7)),
				() -> assertEquals(LOG10, logs.getLog(8)),
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.getLog(9))

				);
		
		// removing from end:
		assertAll(
				() -> assertEquals(LOG_OVER_INIT_CAPACITY, logs.removeLog(9)),
				// testing that the rest of the list is unchanged
				() -> assertEquals(9, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertEquals(LOG6, logs.getLog(4)),
				() -> assertEquals(LOG7, logs.getLog(5)),
				() -> assertEquals(LOG8, logs.getLog(6)),
				() -> assertEquals(LOG9, logs.getLog(7)),
				() -> assertEquals(LOG10, logs.getLog(8)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(9))

				);
		
		// removing from middle:
		assertAll(
				() -> assertEquals(LOG6, logs.removeLog(4)),
				() -> assertEquals(8, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertEquals(LOG7, logs.getLog(4)),
				() -> assertEquals(LOG8, logs.getLog(5)),
				() -> assertEquals(LOG9, logs.getLog(6)),
				() -> assertEquals(LOG10, logs.getLog(7)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(8))

				);
		
		// removing to empty:
		assertAll(
				() -> assertEquals(LOG10, logs.removeLog(7)),
				() -> assertEquals(7, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertEquals(LOG7, logs.getLog(4)),
				() -> assertEquals(LOG8, logs.getLog(5)),
				() -> assertEquals(LOG9, logs.getLog(6)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(7)),
				
				// remove to 6
				() -> assertEquals(LOG9, logs.removeLog(6)),
				() -> assertEquals(6, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertEquals(LOG7, logs.getLog(4)),
				() -> assertEquals(LOG8, logs.getLog(5)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(6)),
				
				// remove to 5
				() -> assertEquals(LOG8, logs.removeLog(5)),
				() -> assertEquals(5, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertEquals(LOG7, logs.getLog(4)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(5)),
				
				// remove to 4
				() -> assertEquals(LOG7, logs.removeLog(4)),
				() -> assertEquals(4, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertEquals(LOG5, logs.getLog(3)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(4)),
				
				// remove to 3
				() -> assertEquals(LOG5, logs.removeLog(3)),
				() -> assertEquals(3, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertEquals(LOG4, logs.getLog(2)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(3)),
				
				// remove to 2
				() -> assertEquals(LOG4, logs.removeLog(2)),
				() -> assertEquals(2, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertEquals(LOG3, logs.getLog(1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(2)),
				
				// remove to 1
				() -> assertEquals(LOG3, logs.removeLog(1)),
				() -> assertEquals(1, logs.size()),
				() -> assertEquals(LOG2, logs.getLog(0)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(1)),
				
				// remove to 0
				() -> assertEquals(LOG2, logs.removeLog(0)),
				() -> assertEquals(0, logs.size()),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.getLog(0)),

				
				
				// removing again
				() -> assertThrows(IndexOutOfBoundsException.class, () -> logs.removeLog(0))
				);
		
		
		
		



	}
	
	//////////////////////////////////////////////////
	// Below methods tested extensively elsewhere: //
	////////////////////////////////////////////////

//	/**
//	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.util.LogList#size()}.
//	 */
//	@Test
//	void testSize() {
//		fail("Not yet implemented");
//	}

}
