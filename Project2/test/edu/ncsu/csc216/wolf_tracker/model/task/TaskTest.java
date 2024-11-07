/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.task;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog;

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
		Task t = new Task(T1, 10, D1);
		CategoryLog c1 = new CategoryLog("Category1");
		CategoryLog c2 = new CategoryLog("Category2");
		assertThrows(IllegalArgumentException.class, () -> t.addCategory(null));
		assertDoesNotThrow(() -> t.addCategory(c1));
		assertThrows(IllegalArgumentException.class, () -> t.addCategory(c2));
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#getCategoryName()}.
	 */
	@Test
	void testGetCategoryName() {
		Task t = new Task(T1, 10, D1);
		CategoryLog c1 = new CategoryLog("Category1");
		CategoryLog c2 = new CategoryLog("Category2");
		assertEquals("", t.getCategoryName());
		assertDoesNotThrow(() -> t.addCategory(c1));
		assertEquals("Category1", t.getCategoryName());
		assertThrows(IllegalArgumentException.class, () -> t.addCategory(c2));
		assertEquals("Category1", t.getCategoryName()); // testing that it was not changed.
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.task.Task#toString()}.
	 */
	@Test
	void testToString() {
		Task t = new Task(T1, 10, D1);
		// without a category (this should not be the case at any point during the GUI)
		String noCat = "* Task1,10,\n" +
					   "details";
		assertEquals(noCat, t.toString());
		
		// with a category
		CategoryLog c1 = new CategoryLog("Category1");
		t.addCategory(c1);
		String withCat = "* Task1,10,Category1\n" +
				         "details";
		
		assertEquals(withCat, t.toString());
	}

}
