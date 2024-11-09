/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.project;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
import edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;

/**
 * Test class for the Project class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class ProjectTest {
	
	/** String representing the All tasks name */
	private static final String ALL_TASKS = AllTasksLog.ALL_TASKS_NAME;
	
	/** String representing a valid name for the project */
	private static final String VALID_NAME = "Wolf Scheduler";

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
	
	/** Categories to test category based methods with */
	private static String cat1Name = "Design";
	/** Categories to test category based methods with */
	private static String cat2Name = "Documentation";
	/** Categories to test category based methods with */
	private static String cat3Name = "Implementation";
	
	
	/** 
	 * Freshly constructs the task variables and category variables between tasks.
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
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#Project(java.lang.String)}.
	 */
	@Test
	void testProject() {
		assertThrows(IllegalArgumentException.class, () -> new Project(ALL_TASKS));
		assertThrows(IllegalArgumentException.class, () -> new Project(""));
		assertThrows(IllegalArgumentException.class, () -> new Project(null));
		
		assertDoesNotThrow(() -> new Project(VALID_NAME));
		Project p = new Project(VALID_NAME);
		assertEquals(VALID_NAME, p.getProjectName());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#saveProject(java.io.File)}.
	 */
	@Test
	void testSaveProject() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#saveStats(java.io.File)}.
	 */
	@Test
	void testSaveStats() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#addCategoryLog(java.lang.String)}.
	 */
	@Test
	void testAddCategoryLog() {
		Project p = new Project(VALID_NAME);
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS.toLowerCase()));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS.toUpperCase()));
		// valid categories, then trying to re add a duplicate:
		assertDoesNotThrow(() -> p.addCategoryLog(cat1Name));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name));
		assertDoesNotThrow(() -> p.addCategoryLog(cat2Name));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat2Name));
		assertDoesNotThrow(() -> p.addCategoryLog(cat3Name));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat2Name));
		assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat3Name));

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getCategoryNames()}.
	 */
	@Test
	void testGetCategoryNames() {
		Project p = new Project(VALID_NAME);

		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#setCurrentTaskLog(java.lang.String)}.
	 */
	@Test
	void testSetCurrentTaskLog() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#editCategoryLogName(java.lang.String)}.
	 */
	@Test
	void testEditCategoryLogName() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#removeCategoryLog()}.
	 */
	@Test
	void testRemoveCategoryLog() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#addTask(edu.ncsu.csc216.wolf_tracker.model.task.Task)}.
	 */
	@Test
	void testAddTask() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#editTask(int, java.lang.String, int, java.lang.String)}.
	 */
	@Test
	void testEditTask() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#removeTask(int)}.
	 */
	@Test
	void testRemoveTask() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getMostRecentTasks()}.
	 */
	@Test
	void testGetMostRecentTasks() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#isChanged()}.
	 */
	@Test
	void testIsChanged() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#setChanged(boolean)}.
	 */
	@Test
	void testSetChanged() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getProjectName()}.
	 */
	@Test
	void testGetProjectName() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getCurrentLog()}.
	 */
	@Test
	void testGetCurrentLog() {
		fail("Not yet implemented");
	}

}
