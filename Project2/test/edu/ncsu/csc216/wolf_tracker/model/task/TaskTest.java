/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.task;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

/**
 * Test class for the Task class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class TaskTest {
	
	/** valid parameter for taskTitle */
	private static final String T1 = "Task1";
	/** valid parameter for taskDetails */
	private static final String D1 = "details";

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#Task(java.lang.String, int, java.lang.String)}.
	 */
	@Test
	void testTask() {
		assertAll(
				() -> assertDoesNotThrow(() -> new Task(T1, 10, D1)),
				() -> assertThrows(IllegalArgumentException.class, () -> new Task(T1, 10, null)),
				() -> assertThrows(IllegalArgumentException.class, () -> new Task(T1, 10, "")),
				() -> assertThrows(IllegalArgumentException.class, () -> new Task(T1, 0, D1)),
				() -> assertThrows(IllegalArgumentException.class, () -> new Task(T1, -10, D1)),
				() -> assertThrows(IllegalArgumentException.class, () -> new Task(null, 10, D1)),
				() -> assertThrows(IllegalArgumentException.class, () -> new Task("", 10, D1))
				);
	
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#getTaskTitle()}.
	 */
	@Test
	void testGetTaskTitle() {
		Task t = new Task(T1, 10, D1);
		assertEquals(T1, t.getTaskTitle());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#setTaskTitle(java.lang.String)}.
	 */
	@Test
	void testSetTaskTitle() {
		Task t = new Task(T1, 10, D1);
		assertEquals(T1, t.getTaskTitle());
		assertAll(
				() -> assertThrows(IllegalArgumentException.class, () -> t.setTaskTitle(null)),
				() -> assertEquals(T1, t.getTaskTitle()),
				() -> assertThrows(IllegalArgumentException.class, () -> t.setTaskTitle("")),
				() -> assertEquals(T1, t.getTaskTitle()),
				() -> assertDoesNotThrow(() -> t.setTaskTitle(T1 + " new title")),
				() -> assertEquals(T1 + " new title", t.getTaskTitle())
				);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#getTaskDuration()}.
	 */
	@Test
	void testGetTaskDuration() {
		Task t = new Task(T1, 10, D1);
		assertEquals(10, t.getTaskDuration());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#setTaskDuration(int)}.
	 */
	@Test
	void testSetTaskDuration() {
		Task t = new Task(T1, 10, D1);
		assertEquals(10, t.getTaskDuration());
		assertAll(
				() -> assertThrows(IllegalArgumentException.class, () -> t.setTaskDuration(-10)),
				() -> assertEquals(10, t.getTaskDuration()),
				() -> assertThrows(IllegalArgumentException.class, () -> t.setTaskDuration(0)),
				() -> assertEquals(10, t.getTaskDuration()),
				() -> assertDoesNotThrow(() -> t.setTaskDuration(1)),
				() -> assertEquals(1, t.getTaskDuration())
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#getTaskDetails()}.
	 */
	@Test
	void testGetTaskDetails() {
		Task t = new Task(T1, 10, D1);
		assertEquals(D1, t.getTaskDetails());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#setTaskDetails(java.lang.String)}.
	 */
	@Test
	void testSetTaskDetails() {
		Task t = new Task(T1, 10, D1);
		assertEquals(D1, t.getTaskDetails());
		assertAll(
				() -> assertThrows(IllegalArgumentException.class, () -> t.setTaskDetails("")),
				() -> assertEquals(D1, t.getTaskDetails()),
				() -> assertThrows(IllegalArgumentException.class, () -> t.setTaskDetails(null)),
				() -> assertEquals(D1, t.getTaskDetails()),
				() -> assertDoesNotThrow(() -> t.setTaskDetails(D1 + " new details")),
				() -> assertEquals(D1 + " new details", t.getTaskDetails())
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#addCategory(edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog)}.
	 */
	@Test
	void testAddCategory() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#getCategoryName()}.
	 */
	@Test
	void testGetCategoryName() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#toString()}.
	 */
	@Test
	void testToString() {
		fail("Not yet implemented");
	}

}
