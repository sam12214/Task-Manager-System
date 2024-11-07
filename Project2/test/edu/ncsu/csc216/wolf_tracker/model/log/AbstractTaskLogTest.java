/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.log;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;

/**
 * Test class for the AbstractTaskLog class
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class AbstractTaskLogTest {

	/** valid task log name */
	private static final String VALID_NAME = "Design";
	/** the name that the AllTasksLog will be constructed with and have */
	private static final String ALL_TASKS_NAME = "All Tasks";
	
	/** Tasks to test the add/get/set task methods with: Task1 */
	private static Task t1 = new Task("Task1", 5, "Description1");
	/** Tasks to test the add/get/set task methods with: Task2 */
	private static Task t2 = new Task("Task2", 10, "Description2");
	/** Tasks to test the add/get/set task methods with: Task3 */
	private static Task t3 = new Task("Task3", 15, "Description3");
	/** Tasks to test the add/get/set task methods with: Task4 */
	private static Task t4 = new Task("Task4", 20, "Description4");
	/** Tasks to test the add/get/set task methods with: Task5 */
	private static Task t5 = new Task("Task5", 25, "Description5");
	
	/** Tasks to test the add/get/set task methods with: Task1 duplicate */
	private static Task t1Dupe = new Task("Task1", 5, "Description1");
	/** Tasks to test the add/get/set task methods with: Task2 duplicate */
	private static Task t2Dupe = new Task("Task2", 10, "Description2");
	/** Tasks to test the add/get/set task methods with: Task3 duplicate */
	private static Task t3Dupe = new Task("Task3", 15, "Description3");
	/** Tasks to test the add/get/set task methods with: Task4 duplicate */
	private static Task t4Dupe = new Task("Task4", 20, "Description4");
	/** Tasks to test the add/get/set task methods with: Task5 duplicate */
	private static Task t5Dupe = new Task("Task5", 25, "Description5");

	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#AbstractTaskLog(java.lang.String)}.
	 */
	@Test
	void testAbstractTaskLog() {
		assertDoesNotThrow(() -> new AllTasksLog());
		assertDoesNotThrow(() -> new CategoryLog(VALID_NAME));
		assertThrows(IllegalArgumentException.class, () -> new CategoryLog(""));
		assertThrows(IllegalArgumentException.class, () -> new CategoryLog(null));

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getName()}.
	 */
	@Test
	void testGetName() {
		AbstractTaskLog all = new AllTasksLog();
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		assertEquals(ALL_TASKS_NAME, all.getName());
		assertEquals(VALID_NAME, cat.getName());
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#setTaskLogName(java.lang.String)}.
	 */
	@Test
	void testSetTaskLogName() {
		AbstractTaskLog all = new AllTasksLog();
		assertEquals(ALL_TASKS_NAME, all.getName());
		assertThrows(IllegalArgumentException.class, () -> all.setTaskLogName(null));
		assertEquals(ALL_TASKS_NAME, all.getName()); // testing that is was not changed.
		assertThrows(IllegalArgumentException.class, () -> all.setTaskLogName(""));
		assertEquals(ALL_TASKS_NAME, all.getName()); // testing that is was not changed.
		assertThrows(IllegalArgumentException.class, () -> all.setTaskLogName(VALID_NAME));
		assertEquals(ALL_TASKS_NAME, all.getName()); // testing that is was not changed.
		assertDoesNotThrow(() -> all.setTaskLogName(ALL_TASKS_NAME));
		assertEquals(ALL_TASKS_NAME, all.getName()); // testing that is was "changed" - though not really.
		
		
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		assertEquals(VALID_NAME, cat.getName());
		assertThrows(IllegalArgumentException.class, () -> cat.setTaskLogName(null));
		assertEquals(VALID_NAME, cat.getName()); // testing that is was not changed.
		assertThrows(IllegalArgumentException.class, () -> cat.setTaskLogName(""));
		assertDoesNotThrow(() -> cat.setTaskLogName("New Category Name"));
		assertEquals("New Category Name", cat.getName());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#addTask(edu.ncsu.csc216.wolf_tracker.model.task.Task)}.
	 */
	@Test
	void testAddTask() {
		AbstractTaskLog all = new AllTasksLog();
		assertAll(
				() -> assertDoesNotThrow(() -> all.addTask(t1)),
				() -> assertEquals(1, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t2)),
				() -> assertEquals(2, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t3)),
				() -> assertEquals(3, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t4)),
				() -> assertEquals(4, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t5)),
				() -> assertEquals(5, all.getTasks().size()),
				// testing that a dupe can be added:
				() -> assertDoesNotThrow(() -> all.addTask(t1)),
				() -> assertEquals(6, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t2)),
				() -> assertEquals(7, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t3)),
				() -> assertEquals(8, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t4)),
				() -> assertEquals(9, all.getTasks().size()),
				() -> assertDoesNotThrow(() -> all.addTask(t5)),
				() -> assertEquals(10, all.getTasks().size()),
				// testing error cases:
				() -> assertThrows(NullPointerException.class, () -> all.addTask(null))
		);
		
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		assertAll(
				() -> assertDoesNotThrow(() -> cat.addTask(t1)),
				() -> assertEquals(1, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t2)),
				() -> assertEquals(2, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t3)),
				() -> assertEquals(3, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t4)),
				() -> assertEquals(4, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t5)),
				() -> assertEquals(5, cat.getTasks().size()),
				// testing that a dupe can be added:
				() -> assertDoesNotThrow(() -> cat.addTask(t1Dupe)),
				() -> assertEquals(6, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t2Dupe)),
				() -> assertEquals(7, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t3Dupe)),
				() -> assertEquals(8, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t4Dupe)),
				() -> assertEquals(9, cat.getTasks().size()),
				() -> assertDoesNotThrow(() -> cat.addTask(t5Dupe)),
				() -> assertEquals(10, cat.getTasks().size()),
				// testing error cases:
				() -> assertThrows(NullPointerException.class, () -> cat.addTask(null)),
				// that a task with a category already cannot be added:
				() -> assertThrows(IllegalArgumentException.class, () -> cat.addTask(t1)),
				() -> assertThrows(IllegalArgumentException.class, () -> cat.addTask(t2)),
				() -> assertThrows(IllegalArgumentException.class, () -> cat.addTask(t3)),
				() -> assertThrows(IllegalArgumentException.class, () -> cat.addTask(t4)),
				() -> assertThrows(IllegalArgumentException.class, () -> cat.addTask(t5))
				);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#setTask(int, edu.ncsu.csc216.wolf_tracker.model.task.Task)}.
	 */
	@Test
	void testSetTask() {
		AbstractTaskLog all = new AllTasksLog();
		all.addTask(t1);
		all.addTask(t2);
		all.addTask(t3);
		all.addTask(t4);
		all.addTask(t5);
		assertAll(
				// checking throws:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.setTask(-1, t1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.setTask(5, t1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.setTask(6, t1)),
				() -> assertThrows(NullPointerException.class, () -> all.setTask(0, null)),
				() -> assertEquals(5, all.getTasks().size()),
				// setting each task to t5
				// setting task at front:
				// testing that index 0 was set to t5: 
				() -> all.setTask(0, t5),
				() -> assertEquals(5, all.getTasks().size()),
				() -> assertEquals("Task5", all.getTask(0).getTaskTitle()),
				() -> assertEquals(25, all.getTask(0).getTaskDuration()),
				() -> assertEquals("Description5", all.getTask(0).getTaskDetails()),
				() -> assertEquals(t5, all.getTask(0)),
				// testing that the rest were unchanged:
				// index 1:
				() -> assertEquals("Task2", all.getTask(1).getTaskTitle()),
				() -> assertEquals(10, all.getTask(1).getTaskDuration()),
				() -> assertEquals("Description2", all.getTask(1).getTaskDetails()),
				() -> assertEquals(t2, all.getTask(1)),
				// index 2:
				() -> assertEquals("Task3", all.getTask(2).getTaskTitle()),
				() -> assertEquals(15, all.getTask(2).getTaskDuration()),
				() -> assertEquals("Description3", all.getTask(2).getTaskDetails()),
				() -> assertEquals(t3, all.getTask(2)),
				// index 3:
				() -> assertEquals("Task4", all.getTask(3).getTaskTitle()),
				() -> assertEquals(20, all.getTask(3).getTaskDuration()),
				() -> assertEquals("Description4", all.getTask(3).getTaskDetails()),
				() -> assertEquals(t4, all.getTask(3)),
				// index 4:
				() -> assertEquals("Task5", all.getTask(4).getTaskTitle()),
				() -> assertEquals(25, all.getTask(4).getTaskDuration()),
				() -> assertEquals("Description5", all.getTask(4).getTaskDetails()),
				() -> assertEquals(t5, all.getTask(4)),
				
				
				// setting task at end:
				() -> all.setTask(4, t1),
				// testing that the end was changed:
				() -> assertEquals(5, all.getTasks().size()),
				() -> assertEquals("Task1", all.getTask(4).getTaskTitle()),
				() -> assertEquals(5, all.getTask(4).getTaskDuration()),
				() -> assertEquals("Description1", all.getTask(4).getTaskDetails()),
				() -> assertEquals(t1, all.getTask(4)),
				// testing that the rest were unchanged:
				// index 0:
				() -> assertEquals("Task5", all.getTask(0).getTaskTitle()),
				() -> assertEquals(25, all.getTask(0).getTaskDuration()),
				() -> assertEquals("Description5", all.getTask(0).getTaskDetails()),
				() -> assertEquals(t5, all.getTask(0)),
				// index 1:
				() -> assertEquals("Task2", all.getTask(1).getTaskTitle()),
				() -> assertEquals(10, all.getTask(1).getTaskDuration()),
				() -> assertEquals("Description2", all.getTask(1).getTaskDetails()),
				() -> assertEquals(t2, all.getTask(1)),
				// index 2:
				() -> assertEquals("Task3", all.getTask(2).getTaskTitle()),
				() -> assertEquals(15, all.getTask(2).getTaskDuration()),
				() -> assertEquals("Description3", all.getTask(2).getTaskDetails()),
				() -> assertEquals(t3, all.getTask(2)),
				// index 3:
				() -> assertEquals("Task4", all.getTask(3).getTaskTitle()),
				() -> assertEquals(20, all.getTask(3).getTaskDuration()),
				() -> assertEquals("Description4", all.getTask(3).getTaskDetails()),
				() -> assertEquals(t4, all.getTask(3)),
				
				
				//setting task in the middle:
				() -> all.setTask(2, t1),
				// checking that the middle was changed:
				() -> assertEquals(5, all.getTasks().size()),
				() -> assertEquals("Task1", all.getTask(2).getTaskTitle()),
				() -> assertEquals(5, all.getTask(2).getTaskDuration()),
				() -> assertEquals("Description1", all.getTask(2).getTaskDetails()),
				() -> assertEquals(t1, all.getTask(2)),
				// checking that the rest are unchanged:
				// index 0:
				() -> assertEquals("Task5", all.getTask(0).getTaskTitle()),
				() -> assertEquals(25, all.getTask(0).getTaskDuration()),
				() -> assertEquals("Description5", all.getTask(0).getTaskDetails()),
				() -> assertEquals(t5, all.getTask(0)),
				// index 1:
				() -> assertEquals("Task2", all.getTask(1).getTaskTitle()),
				() -> assertEquals(10, all.getTask(1).getTaskDuration()),
				() -> assertEquals("Description2", all.getTask(1).getTaskDetails()),
				() -> assertEquals(t2, all.getTask(1)),
				// index 3:
				() -> assertEquals("Task4", all.getTask(3).getTaskTitle()),
				() -> assertEquals(20, all.getTask(3).getTaskDuration()),
				() -> assertEquals("Description4", all.getTask(3).getTaskDetails()),
				() -> assertEquals(t4, all.getTask(3)),
				// index 4:
				() -> assertEquals("Task1", all.getTask(4).getTaskTitle()),
				() -> assertEquals(5, all.getTask(4).getTaskDuration()),
				() -> assertEquals("Description1", all.getTask(4).getTaskDetails()),
				() -> assertEquals(t1, all.getTask(4))
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#removeTask(int)}.
	 */
	@Test
	void testRemoveTask() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTask(int)}.
	 */
	@Test
	void testGetTask() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTasks()}.
	 */
	@Test
	void testGetTasks() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTasksAsArray()}.
	 */
	@Test
	void testGetTasksAsArray() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTaskCount()}.
	 */
	@Test
	void testGetTaskCount() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getMinDuration()}.
	 */
	@Test
	void testGetMinDuration() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getMaxDuration()}.
	 */
	@Test
	void testGetMaxDuration() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getAvgDuration()}.
	 */
	@Test
	void testGetAvgDuration() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#toString()}.
	 */
	@Test
	void testToString() {
		fail("Not yet implemented");
	}

}
