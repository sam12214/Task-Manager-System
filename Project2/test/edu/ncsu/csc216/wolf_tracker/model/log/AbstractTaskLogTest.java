/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.log;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;
import edu.ncsu.csc216.wolf_tracker.model.util.ILogList;
import edu.ncsu.csc216.wolf_tracker.model.util.LogList;

/**
 * Test class for the AbstractTaskLog class
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class AbstractTaskLogTest {

	/** Delta for use when comparing doubles */
	private static final double DELTA = .001;
	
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
	 * Freshly constructs the task variables between tests.
	 */
	@BeforeEach 
	void setUp() {
		t1 = new Task("Task1", 5, "Description1");
		t2 = new Task("Task2", 10, "Description2");
		t3 = new Task("Task3", 15, "Description3");
		t4 = new Task("Task4", 20, "Description4");
		t5 = new Task("Task5", 25, "Description5");
		// now the duplicates:
		t1Dupe = new Task("Task1", 5, "Description1");
		t2Dupe = new Task("Task2", 10, "Description2");
		t3Dupe = new Task("Task3", 15, "Description3");
		t4Dupe = new Task("Task4", 20, "Description4");
		t5Dupe = new Task("Task5", 25, "Description5");

		
	}
	
	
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
		
		// now Testing for categoryLog:
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		assertAll(
				// checking throws:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.setTask(-1, t1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.setTask(5, t1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.setTask(6, t1)),
				() -> assertThrows(NullPointerException.class, () -> cat.setTask(0, null)),
				() -> assertEquals(5, cat.getTasks().size()),
				// setting each task to t5
				// setting task at front:
				// testing that index 0 was set to t5: 
				() -> cat.setTask(0, t5Dupe),
				() -> assertEquals(5, cat.getTasks().size()),
				() -> assertEquals("Task5", cat.getTask(0).getTaskTitle()),
				() -> assertEquals(25, cat.getTask(0).getTaskDuration()),
				() -> assertEquals("Description5", cat.getTask(0).getTaskDetails()),
				() -> assertEquals(t5Dupe, cat.getTask(0)),
				// testing that the rest were unchanged:
				// index 1:
				() -> assertEquals("Task2", cat.getTask(1).getTaskTitle()),
				() -> assertEquals(10, cat.getTask(1).getTaskDuration()),
				() -> assertEquals("Description2", cat.getTask(1).getTaskDetails()),
				() -> assertEquals(t2, cat.getTask(1)),
				// index 2:
				() -> assertEquals("Task3", cat.getTask(2).getTaskTitle()),
				() -> assertEquals(15, cat.getTask(2).getTaskDuration()),
				() -> assertEquals("Description3", cat.getTask(2).getTaskDetails()),
				() -> assertEquals(t3, cat.getTask(2)),
				// index 3:
				() -> assertEquals("Task4", cat.getTask(3).getTaskTitle()),
				() -> assertEquals(20, cat.getTask(3).getTaskDuration()),
				() -> assertEquals("Description4", cat.getTask(3).getTaskDetails()),
				() -> assertEquals(t4, cat.getTask(3)),
				// index 4:
				() -> assertEquals("Task5", cat.getTask(4).getTaskTitle()),
				() -> assertEquals(25, cat.getTask(4).getTaskDuration()),
				() -> assertEquals("Description5", cat.getTask(4).getTaskDetails()),
				() -> assertEquals(t5, cat.getTask(4)),
				
				
				// setting task at end:
				() -> cat.setTask(4, t1Dupe),
				// testing that the end was changed:
				() -> assertEquals(5, cat.getTasks().size()),
				() -> assertEquals("Task1", cat.getTask(4).getTaskTitle()),
				() -> assertEquals(5, cat.getTask(4).getTaskDuration()),
				() -> assertEquals("Description1", cat.getTask(4).getTaskDetails()),
				() -> assertEquals(t1Dupe, cat.getTask(4)),
				// testing that the rest were unchanged:
				// index 0:
				() -> assertEquals("Task5", cat.getTask(0).getTaskTitle()),
				() -> assertEquals(25, cat.getTask(0).getTaskDuration()),
				() -> assertEquals("Description5", cat.getTask(0).getTaskDetails()),
				() -> assertEquals(t5Dupe, cat.getTask(0)),
				// index 1:
				() -> assertEquals("Task2", cat.getTask(1).getTaskTitle()),
				() -> assertEquals(10, cat.getTask(1).getTaskDuration()),
				() -> assertEquals("Description2", cat.getTask(1).getTaskDetails()),
				() -> assertEquals(t2, cat.getTask(1)),
				// index 2:
				() -> assertEquals("Task3", cat.getTask(2).getTaskTitle()),
				() -> assertEquals(15, cat.getTask(2).getTaskDuration()),
				() -> assertEquals("Description3", cat.getTask(2).getTaskDetails()),
				() -> assertEquals(t3, cat.getTask(2)),
				// index 3:
				() -> assertEquals("Task4", cat.getTask(3).getTaskTitle()),
				() -> assertEquals(20, cat.getTask(3).getTaskDuration()),
				() -> assertEquals("Description4", cat.getTask(3).getTaskDetails()),
				() -> assertEquals(t4, cat.getTask(3)),
				
				
				//setting task in the middle:
				() -> cat.setTask(2, t2Dupe),
				// checking that the middle was changed:
				() -> assertEquals(5, cat.getTasks().size()),
				() -> assertEquals("Task2", cat.getTask(2).getTaskTitle()),
				() -> assertEquals(10, cat.getTask(2).getTaskDuration()),
				() -> assertEquals("Description2", cat.getTask(2).getTaskDetails()),
				() -> assertEquals(t2Dupe, cat.getTask(2)),
				// checking that the rest are unchanged:
				// index 0:
				() -> assertEquals("Task5", cat.getTask(0).getTaskTitle()),
				() -> assertEquals(25, cat.getTask(0).getTaskDuration()),
				() -> assertEquals("Description5", cat.getTask(0).getTaskDetails()),
				() -> assertEquals(t5Dupe, cat.getTask(0)),
				// index 1:
				() -> assertEquals("Task2", cat.getTask(1).getTaskTitle()),
				() -> assertEquals(10, cat.getTask(1).getTaskDuration()),
				() -> assertEquals("Description2", cat.getTask(1).getTaskDetails()),
				() -> assertEquals(t2, cat.getTask(1)),
				// index 3:
				() -> assertEquals("Task4", cat.getTask(3).getTaskTitle()),
				() -> assertEquals(20, cat.getTask(3).getTaskDuration()),
				() -> assertEquals("Description4", cat.getTask(3).getTaskDetails()),
				() -> assertEquals(t4, cat.getTask(3)),
				// index 4:
				() -> assertEquals("Task1", cat.getTask(4).getTaskTitle()),
				() -> assertEquals(5, cat.getTask(4).getTaskDuration()),
				() -> assertEquals("Description1", cat.getTask(4).getTaskDetails()),
				() -> assertEquals(t1Dupe, cat.getTask(4))
				);
		
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#removeTask(int)}.
	 */
	@Test
	void testRemoveTask() {
		// For AllTasksLog first:
		AbstractTaskLog all = new AllTasksLog();
		// testing removing from empty
		assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(0));
		assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(1));
		// adding the the log
		all.addTask(t1);
		all.addTask(t2);
		all.addTask(t3);
		all.addTask(t4);
		all.addTask(t5);
		
		assertAll(
				// removing from the middle:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(-1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(5)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(6)),
				() -> assertEquals(t3, all.removeTask(2)),
				() -> assertEquals(4, all.getTasks().size()),
				() -> assertEquals(t1, all.getTask(0)),
				() -> assertEquals(t2, all.getTask(1)),
				() -> assertEquals(t4, all.getTask(2)),
				() -> assertEquals(t5, all.getTask(3)),

				// removing from the back:
				() -> assertEquals(t5, all.removeTask(3)),
				() -> assertEquals(3, all.getTasks().size()),
				() -> assertEquals(t1, all.getTask(0)),
				() -> assertEquals(t2, all.getTask(1)),
				() -> assertEquals(t4, all.getTask(2)),
				// removing from the front:
				() -> assertEquals(t1, all.removeTask(0)),
				() -> assertEquals(2, all.getTasks().size()),
				() -> assertEquals(t2, all.getTask(0)),
				() -> assertEquals(t4, all.getTask(1)),
				
				// removing to empty:
				() -> assertEquals(t2, all.removeTask(0)),
				() -> assertEquals(1, all.getTasks().size()),
				() -> assertEquals(t4, all.getTask(0)),
				
				() -> assertEquals(t4, all.removeTask(0)),
				() -> assertEquals(0, all.getTasks().size()),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.getTask(0)),
				
				// retesting remove from empty:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(-1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(0)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.removeTask(1))
				
				);
		
		// testing for cat:
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// testing removing from empty
		assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(0));
		assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(1));
		// adding the the log
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		
		assertAll(
				// removing from the middle:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(-1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(5)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(6)),
				() -> assertEquals(t3, cat.removeTask(2)),
				() -> assertEquals(4, cat.getTasks().size()),
				() -> assertEquals(t1, cat.getTask(0)),
				() -> assertEquals(t2, cat.getTask(1)),
				() -> assertEquals(t4, cat.getTask(2)),
				() -> assertEquals(t5, cat.getTask(3)),

				// removing from the back:
				() -> assertEquals(t5, cat.removeTask(3)),
				() -> assertEquals(3, cat.getTasks().size()),
				() -> assertEquals(t1, cat.getTask(0)),
				() -> assertEquals(t2, cat.getTask(1)),
				() -> assertEquals(t4, cat.getTask(2)),
				// removing from the front:
				() -> assertEquals(t1, cat.removeTask(0)),
				() -> assertEquals(2, cat.getTasks().size()),
				() -> assertEquals(t2, cat.getTask(0)),
				() -> assertEquals(t4, cat.getTask(1)),
				
				// removing to empty:
				() -> assertEquals(t2, cat.removeTask(0)),
				() -> assertEquals(1, cat.getTasks().size()),
				() -> assertEquals(t4, cat.getTask(0)),
				
				() -> assertEquals(t4, cat.removeTask(0)),
				() -> assertEquals(0, cat.getTasks().size()),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.getTask(0)),
				
				// retesting remove from empty:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(-1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(0)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> cat.removeTask(1))
				
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTask(int)}.
	 */
	@Test
	void testGetTask() {
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// testing removing from empty
		assertThrows(IndexOutOfBoundsException.class, () -> cat.getTask(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> cat.getTask(0));
		assertThrows(IndexOutOfBoundsException.class, () -> cat.getTask(1));
		// adding the the log
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		// testing that getting returns the correct task, and that the task is not moved:
		assertAll(
				() -> assertEquals(t1, cat.getTask(0)),
				() -> assertEquals(5, cat.getTasks().size()),
				// now just testing that it gets from the correct spot:
				() -> assertEquals(t1, cat.getTask(0)),
				() -> assertEquals(t2, cat.getTask(1)),
				() -> assertEquals(t3, cat.getTask(2)),
				() -> assertEquals(t4, cat.getTask(3)),
				() -> assertEquals(t5, cat.getTask(4))
				);
		
		
		// testing for AllTasks:
		AbstractTaskLog all = new AllTasksLog();
		// testing removing from empty
		assertThrows(IndexOutOfBoundsException.class, () -> all.getTask(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> all.getTask(0));
		assertThrows(IndexOutOfBoundsException.class, () -> all.getTask(1));
		// adding the the log
		all.addTask(t1);
		all.addTask(t2);
		all.addTask(t3);
		all.addTask(t4);
		all.addTask(t5);
		// testing that getting returns the correct task, and that the task is not moved:
		assertAll(
				() -> assertEquals(t1, all.getTask(0)),
				() -> assertEquals(5, all.getTasks().size()),
				// now just testing that it gets from the correct spot:
				() -> assertEquals(t1, all.getTask(0)),
				() -> assertEquals(t2, all.getTask(1)),
				() -> assertEquals(t3, all.getTask(2)),
				() -> assertEquals(t4, all.getTask(3)),
				() -> assertEquals(t5, all.getTask(4))
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTasks()}.
	 */
	@Test
	void testGetTasks() {
		ILogList<Task> tExp = new LogList<Task>();
		// adding to expected
		tExp.addLog(t1);
		tExp.addLog(t2);
		tExp.addLog(t3);
		tExp.addLog(t4);
		tExp.addLog(t5);
		
		AbstractTaskLog all = new AllTasksLog();
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// adding to all
		all.addTask(t1);
		all.addTask(t2);
		all.addTask(t3);
		all.addTask(t4);
		all.addTask(t5);
		// adding to cat
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		
		ILogList<Task> catActual = cat.getTasks();
		ILogList<Task> allActual = all.getTasks();
		
		assertAll(
				// for category
				() -> assertEquals(tExp.size(), catActual.size()),
				() -> assertEquals(tExp.getLog(0), catActual.getLog(0)),
				() -> assertEquals(tExp.getLog(1), catActual.getLog(1)),
				() -> assertEquals(tExp.getLog(2), catActual.getLog(2)),
				() -> assertEquals(tExp.getLog(3), catActual.getLog(3)),
				() -> assertEquals(tExp.getLog(4), catActual.getLog(4)),
				// for all Tasks
				() -> assertEquals(tExp.size(), allActual.size()),
				() -> assertEquals(tExp.getLog(0), allActual.getLog(0)),
				() -> assertEquals(tExp.getLog(1), allActual.getLog(1)),
				() -> assertEquals(tExp.getLog(2), allActual.getLog(2)),
				() -> assertEquals(tExp.getLog(3), allActual.getLog(3)),
				() -> assertEquals(tExp.getLog(4), allActual.getLog(4))
				);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTasksAsArray()}.
	 */
	@Test
	void testGetTasksAsArray() {
		String[][] expectedArrayPreCat = {
										  {"Task1", "5", ""},
										  {"Task2", "10", ""},
										  {"Task3", "15", ""},
										  {"Task4", "20", ""},
										  {"Task5", "25", ""}
               							 };
		String[][] expectedArray = {
								  {"Task1", "5", "Design"},
								  {"Task2", "10", "Design"},
								  {"Task3", "15", "Design"},
								  {"Task4", "20", "Design"},
								  {"Task5", "25", "Design"}
		                         };
		
		AbstractTaskLog all = new AllTasksLog();
		all.addTask(t1);
		all.addTask(t2);
		all.addTask(t3);
		all.addTask(t4);
		all.addTask(t5);
		String[][] allArray = all.getTasksAsArray();
		assertAll(
				// row 0
				() -> assertEquals(expectedArrayPreCat[0][0], allArray[0][0]),
				() -> assertEquals(expectedArrayPreCat[0][1], allArray[0][1]),
				() -> assertEquals(expectedArrayPreCat[0][2], allArray[0][2]),
				// row 1
				() -> assertEquals(expectedArrayPreCat[1][0], allArray[1][0]),
				() -> assertEquals(expectedArrayPreCat[1][1], allArray[1][1]),
				() -> assertEquals(expectedArrayPreCat[1][2], allArray[1][2]),
				// row 2
				() -> assertEquals(expectedArrayPreCat[2][0], allArray[2][0]),
				() -> assertEquals(expectedArrayPreCat[2][1], allArray[2][1]),
				() -> assertEquals(expectedArrayPreCat[2][2], allArray[2][2]),
				// row 3
				() -> assertEquals(expectedArrayPreCat[3][0], allArray[3][0]),
				() -> assertEquals(expectedArrayPreCat[3][1], allArray[3][1]),
				() -> assertEquals(expectedArrayPreCat[3][2], allArray[3][2]),
				// row 4
				() -> assertEquals(expectedArrayPreCat[4][0], allArray[4][0]),
				() -> assertEquals(expectedArrayPreCat[4][1], allArray[4][1]),
				() -> assertEquals(expectedArrayPreCat[4][2], allArray[4][2])
				);
		
		// testing on cat
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		
		String[][] catArray = cat.getTasksAsArray();
		assertAll(
				// row 0
				() -> assertEquals(expectedArray[0][0], catArray[0][0]),
				() -> assertEquals(expectedArray[0][1], catArray[0][1]),
				() -> assertEquals(expectedArray[0][2], catArray[0][2]),
				// row 1
				() -> assertEquals(expectedArray[1][0], catArray[1][0]),
				() -> assertEquals(expectedArray[1][1], catArray[1][1]),
				() -> assertEquals(expectedArray[1][2], catArray[1][2]),
				// row 2
				() -> assertEquals(expectedArray[2][0], catArray[2][0]),
				() -> assertEquals(expectedArray[2][1], catArray[2][1]),
				() -> assertEquals(expectedArray[2][2], catArray[2][2]),
				// row 3
				() -> assertEquals(expectedArray[3][0], catArray[3][0]),
				() -> assertEquals(expectedArray[3][1], catArray[3][1]),
				() -> assertEquals(expectedArray[3][2], catArray[3][2]),
				// row 4
				() -> assertEquals(expectedArray[4][0], catArray[4][0]),
				() -> assertEquals(expectedArray[4][1], catArray[4][1]),
				() -> assertEquals(expectedArray[4][2], catArray[4][2])
				);
		
		
		
		
		// getting allArray again and retesting:
		String[][] allArrayPostCat = all.getTasksAsArray();
		assertAll(
				// row 0
				() -> assertEquals(expectedArray[0][0], allArrayPostCat[0][0]),
				() -> assertEquals(expectedArray[0][1], allArrayPostCat[0][1]),
				() -> assertEquals(expectedArray[0][2], allArrayPostCat[0][2]),
				// row 1
				() -> assertEquals(expectedArray[1][0], allArrayPostCat[1][0]),
				() -> assertEquals(expectedArray[1][1], allArrayPostCat[1][1]),
				() -> assertEquals(expectedArray[1][2], allArrayPostCat[1][2]),
				// row 2
				() -> assertEquals(expectedArray[2][0], allArrayPostCat[2][0]),
				() -> assertEquals(expectedArray[2][1], allArrayPostCat[2][1]),
				() -> assertEquals(expectedArray[2][2], allArrayPostCat[2][2]),
				// row 3
				() -> assertEquals(expectedArray[3][0], allArrayPostCat[3][0]),
				() -> assertEquals(expectedArray[3][1], allArrayPostCat[3][1]),
				() -> assertEquals(expectedArray[3][2], allArrayPostCat[3][2]),
				// row 4
				() -> assertEquals(expectedArray[4][0], allArrayPostCat[4][0]),
				() -> assertEquals(expectedArray[4][1], allArrayPostCat[4][1]),
				() -> assertEquals(expectedArray[4][2], allArrayPostCat[4][2])
				);
		
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getTaskCount()}.
	 */
	@Test
	void testGetTaskCount() {
		AbstractTaskLog all = new AllTasksLog();
		// adding to all
		assertAll(				
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(0, all.getTaskCount()),
				() -> all.addTask(t1),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(1, all.getTaskCount()),
				() -> all.addTask(t2),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(2, all.getTaskCount()),
				() -> all.addTask(t3),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(3, all.getTaskCount()),
				() -> all.addTask(t4),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(4, all.getTaskCount()),
				() -> all.addTask(t5),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(5, all.getTaskCount()),
				// now removing:
				() -> all.removeTask(0),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(4, all.getTaskCount()),
				() -> all.removeTask(0),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(3, all.getTaskCount()),
				() -> all.removeTask(0),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(2, all.getTaskCount()),
				() -> all.removeTask(0),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(1, all.getTaskCount()),
				() -> all.removeTask(0),
				() -> assertEquals(all.getTasks().size(), all.getTaskCount()),
				() -> assertEquals(0, all.getTaskCount())
				
				
				);
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// adding to cat
		assertAll(				
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(0, cat.getTaskCount()),
				() -> cat.addTask(t1),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(1, cat.getTaskCount()),
				() -> cat.addTask(t2),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(2, cat.getTaskCount()),
				() -> cat.addTask(t3),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(3, cat.getTaskCount()),
				() -> cat.addTask(t4),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(4, cat.getTaskCount()),
				() -> cat.addTask(t5),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(5, cat.getTaskCount()),
				// now removing:
				() -> cat.removeTask(0),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(4, cat.getTaskCount()),
				() -> cat.removeTask(0),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(3, cat.getTaskCount()),
				() -> cat.removeTask(0),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(2, cat.getTaskCount()),
				() -> cat.removeTask(0),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(1, cat.getTaskCount()),
				() -> cat.removeTask(0),
				() -> assertEquals(cat.getTasks().size(), cat.getTaskCount()),
				() -> assertEquals(0, cat.getTaskCount())
				
				
				);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getMinDuration()}.
	 */
	@Test
	void testGetMinDuration() {
		AbstractTaskLog all = new AllTasksLog();
		// adding to all and testing min with each addition:
		assertAll(
				() -> assertEquals(0, all.getMinDuration()),
				() -> all.addTask(t5),
				() -> assertEquals(25, all.getMinDuration()),
				() -> all.addTask(t3),
				() -> assertEquals(15, all.getMinDuration()),
				() -> all.addTask(t4),
				() -> assertEquals(15, all.getMinDuration()),
				() -> all.addTask(t2),
				() -> assertEquals(10, all.getMinDuration()),
				() -> all.addTask(t1),
				() -> assertEquals(5, all.getMinDuration()),
				// Testing that it is updated on set:
				() -> all.setTask(0, new Task("TaskNew", 1, "DescriptionNew")),
				() -> assertEquals(1, all.getMinDuration()),
				// testing that setting it to a higher will cause it to pick diff min:
				() -> all.setTask(0, new Task("TaskNew", 100, "DescriptionNew")),
				() -> assertEquals(5, all.getMinDuration()),
				// Testing remove:
				() -> all.removeTask(4),
				() -> assertEquals(10, all.getMinDuration()),
				() -> all.removeTask(0),
				() -> assertEquals(10, all.getMinDuration()),
				() -> all.removeTask(2),
				() -> assertEquals(15, all.getMinDuration()),
				() -> all.removeTask(0),
				() -> assertEquals(20, all.getMinDuration()),
				() -> all.removeTask(0),
				() -> assertEquals(0, all.getMinDuration())
				);
		
		
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// adding to cat and testing min with each addition:
		assertAll(
				() -> assertEquals(0, cat.getMinDuration()),
				() -> cat.addTask(t5),
				() -> assertEquals(25, cat.getMinDuration()),
				() -> cat.addTask(t3),
				() -> assertEquals(15, cat.getMinDuration()),
				() -> cat.addTask(t4),
				() -> assertEquals(15, cat.getMinDuration()),
				() -> cat.addTask(t2),
				() -> assertEquals(10, cat.getMinDuration()),
				() -> cat.addTask(t1),
				() -> assertEquals(5, cat.getMinDuration()),
				// Testing that it is updated on set:
				() -> cat.setTask(0, new Task("TaskNew", 1, "DescriptionNew")),
				() -> assertEquals(1, cat.getMinDuration()),
				// testing that setting it to a higher will cause it to pick diff min:
				() -> cat.setTask(0, new Task("TaskNew", 100, "DescriptionNew")),
				() -> assertEquals(5, cat.getMinDuration()),
				// Testing remove:
				() -> cat.removeTask(4),
				() -> assertEquals(10, cat.getMinDuration()),
				() -> cat.removeTask(0),
				() -> assertEquals(10, cat.getMinDuration()),
				() -> cat.removeTask(2),
				() -> assertEquals(15, cat.getMinDuration()),
				() -> cat.removeTask(0),
				() -> assertEquals(20, cat.getMinDuration()),
				() -> cat.removeTask(0),
				() -> assertEquals(0, cat.getMinDuration())
				);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getMaxDuration()}.
	 */
	@Test
	void testGetMaxDuration() {
		AbstractTaskLog all = new AllTasksLog();
		// adding to all and testing max with each addition:
		assertAll(
				() -> assertEquals(0, all.getMaxDuration()),
				() -> all.addTask(t2),
				() -> assertEquals(10, all.getMaxDuration()),
				() -> all.addTask(t1),
				() -> assertEquals(10, all.getMaxDuration()),
				() -> all.addTask(t4),
				() -> assertEquals(20, all.getMaxDuration()),
				() -> all.addTask(t3),
				() -> assertEquals(20, all.getMaxDuration()),
				() -> all.addTask(t5),
				() -> assertEquals(25, all.getMaxDuration()),
				// Testing that it is updated on set:
				() -> all.setTask(0, new Task("TaskNew", 100, "DescriptionNew")),
				() -> assertEquals(100, all.getMaxDuration()),
				// testing that setting it to a higher will cause it to pick diff min:
				() -> all.setTask(0, new Task("TaskNew", 1, "DescriptionNew")),
				() -> assertEquals(25, all.getMaxDuration()),
				// Testing remove:
				() -> all.removeTask(4),
				() -> assertEquals(20, all.getMaxDuration()),
				() -> all.removeTask(3),
				() -> assertEquals(20, all.getMaxDuration()),
				() -> all.removeTask(2),
				() -> assertEquals(5, all.getMaxDuration()),
				() -> all.removeTask(1),
				() -> assertEquals(1, all.getMaxDuration()),
				() -> all.removeTask(0),
				() -> assertEquals(0, all.getMaxDuration())
				);
		
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// adding to cat and testing max with each addition:
		assertAll(
				() -> assertEquals(0, cat.getMaxDuration()),
				() -> cat.addTask(t2),
				() -> assertEquals(10, cat.getMaxDuration()),
				() -> cat.addTask(t1),
				() -> assertEquals(10, cat.getMaxDuration()),
				() -> cat.addTask(t4),
				() -> assertEquals(20, cat.getMaxDuration()),
				() -> cat.addTask(t3),
				() -> assertEquals(20, cat.getMaxDuration()),
				() -> cat.addTask(t5),
				() -> assertEquals(25, cat.getMaxDuration()),
				// Testing that it is updated on set:
				() -> cat.setTask(0, new Task("TaskNew", 100, "DescriptionNew")),
				() -> assertEquals(100, cat.getMaxDuration()),
				// testing that setting it to a higher will cause it to pick diff min:
				() -> cat.setTask(0, new Task("TaskNew", 1, "DescriptionNew")),
				() -> assertEquals(25, cat.getMaxDuration()),
				// Testing remove:
				() -> cat.removeTask(4),
				() -> assertEquals(20, cat.getMaxDuration()),
				() -> cat.removeTask(3),
				() -> assertEquals(20, cat.getMaxDuration()),
				() -> cat.removeTask(2),
				() -> assertEquals(5, cat.getMaxDuration()),
				() -> cat.removeTask(1),
				() -> assertEquals(1, cat.getMaxDuration()),
				() -> cat.removeTask(0),
				() -> assertEquals(0, cat.getMaxDuration())
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#getAvgDuration()}.
	 */
	@Test
	void testGetAvgDuration() {
		// Testing with AllTasksLog
		AbstractTaskLog all = new AllTasksLog();
		// adding to all and testing avg with each addition:
		assertAll(
				() -> assertEquals(0.0, all.getAvgDuration(), DELTA),
				() -> all.addTask(t2),
				() -> assertEquals(10.0, all.getAvgDuration(), DELTA),
				() -> all.addTask(t1),
				() -> assertEquals(7.5, all.getAvgDuration(), DELTA),
				() -> all.addTask(t4),
				() -> assertEquals(11.7, all.getAvgDuration(), DELTA),
				() -> all.addTask(t3),
				() -> assertEquals(12.5, all.getAvgDuration(), DELTA),
				() -> all.addTask(t5),
				() -> assertEquals(15.0, all.getAvgDuration(), DELTA),
				// Testing that it is updated on set:
				() -> all.setTask(0, new Task("TaskNew", 100, "DescriptionNew")),
				() -> assertEquals(33.0, all.getAvgDuration(), DELTA),
				// testing that setting it to a higher will cause it to pick diff min:
				() -> all.setTask(0, new Task("TaskNew", 1, "DescriptionNew")),
				() -> assertEquals(13.2, all.getAvgDuration(), DELTA),
				// Testing remove:
				() -> all.removeTask(4),
				() -> assertEquals(10.3, all.getAvgDuration(), DELTA),
				() -> all.removeTask(3),
				() -> assertEquals(8.7, all.getAvgDuration(), DELTA),
				() -> all.removeTask(2),
				() -> assertEquals(3.0, all.getAvgDuration(), DELTA),
				() -> all.removeTask(1),
				() -> assertEquals(1.0, all.getAvgDuration(), DELTA),
				() -> all.removeTask(0),
				() -> assertEquals(0, all.getAvgDuration(), DELTA)
				);
		// testing with categoryLog:
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		// adding to cat and testing avg with each addition:
		assertAll(
				() -> assertEquals(0.0, cat.getAvgDuration(), DELTA),
				() -> cat.addTask(t2),
				() -> assertEquals(10.0, cat.getAvgDuration(), DELTA),
				() -> cat.addTask(t1),
				() -> assertEquals(7.5, cat.getAvgDuration(), DELTA),
				() -> cat.addTask(t4),
				() -> assertEquals(11.7, cat.getAvgDuration(), DELTA),
				() -> cat.addTask(t3),
				() -> assertEquals(12.5, cat.getAvgDuration(), DELTA),
				() -> cat.addTask(t5),
				() -> assertEquals(15.0, cat.getAvgDuration(), DELTA),
				// Testing that it is updated on set:
				() -> cat.setTask(0, new Task("TaskNew", 100, "DescriptionNew")),
				() -> assertEquals(33.0, cat.getAvgDuration(), DELTA),
				// testing that setting it to a higher will cause it to pick diff min:
				() -> cat.setTask(0, new Task("TaskNew", 1, "DescriptionNew")),
				() -> assertEquals(13.2, cat.getAvgDuration(), DELTA),
				// Testing remove:
				() -> cat.removeTask(4),
				() -> assertEquals(10.3, cat.getAvgDuration(), DELTA),
				() -> cat.removeTask(3),
				() -> assertEquals(8.7, cat.getAvgDuration(), DELTA),
				() -> cat.removeTask(2),
				() -> assertEquals(3.0, cat.getAvgDuration(), DELTA),
				() -> cat.removeTask(1),
				() -> assertEquals(1.0, cat.getAvgDuration(), DELTA),
				() -> cat.removeTask(0),
				() -> assertEquals(0, cat.getAvgDuration(), DELTA)
				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog#toString()}.
	 */
	@Test
	void testToString() {
		AbstractTaskLog cat = new CategoryLog(VALID_NAME);
		AbstractTaskLog all = new AllTasksLog();
		String emptyCatExpected = "Design,0,,,";
		String emptyAllExpected = "All Tasks,0,,,";
		assertEquals(emptyCatExpected, cat.toString());
		assertEquals(emptyAllExpected, all.toString());
		// adding to cat
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		// adding to all
		all.addTask(t1);
		all.addTask(t2);
		all.addTask(t3);
		all.addTask(t4);
		all.addTask(t5);
		String catActual = cat.toString();
		String allActual = all.toString();
		String catExpected = "Design,5,5,25,15.0";
		String allExpected = "All Tasks,5,5,25,15.0";
		assertEquals(catExpected, catActual);
		assertEquals(allExpected, allActual);
		

	}

}
