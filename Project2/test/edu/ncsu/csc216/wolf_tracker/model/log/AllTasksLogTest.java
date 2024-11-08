/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.log;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

/**
 * Test class for the AllTasksLog class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class AllTasksLogTest {
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog#AllTasksLog()}.
	 */
	@Test
	void testAllTasksLog() {
		assertDoesNotThrow(() -> new AllTasksLog());
		AllTasksLog a = new AllTasksLog();
		assertEquals(AllTasksLog.ALL_TASKS_NAME, a.getName());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog#setTaskLogName(java.lang.String)}.
	 */
	@Test
	void testSetTaskLogName() {
		AllTasksLog a = new AllTasksLog();
		assertAll(
				() -> assertThrows(IllegalArgumentException.class, () -> a.setTaskLogName("")),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, a.getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> a.setTaskLogName(null)),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, a.getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> a.setTaskLogName("Design")),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, a.getName()),
				() -> assertDoesNotThrow(() -> a.setTaskLogName(AllTasksLog.ALL_TASKS_NAME)),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, a.getName())
				);
	}



}
