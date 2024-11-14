/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.project;



import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog;
import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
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
	
	/** Output file name for saving */
	private static String fileName = "test-files/project_out.txt";
	/** Output file name for saving stats */
	private static String fileNameStats = "test-files/project_stats_out.txt";

	
	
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
		// TODO if we have to trim the project name or not, if so below is important, if not ignore.
//		assertThrows(IllegalArgumentException.class, () -> new Project("          "));
		assertThrows(IllegalArgumentException.class, () -> new Project(null));
		
		assertDoesNotThrow(() -> new Project(VALID_NAME));
		Project p = new Project(VALID_NAME);
		assertEquals(VALID_NAME, p.getProjectName());
		assertEquals("I havent used this getClass() comparison before, so if its failing its okay, comment out and check the category name test below:",
				     AllTasksLog.class, p.getCurrentLog().getClass());
		assertEquals(ALL_TASKS, p.getCurrentLog().getName());
		assertTrue(p.getCurrentLog() instanceof AllTasksLog);
		assertTrue(p.isChanged());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#saveProject(java.io.File)}.
	 */
	@Test
	void testSaveProject() {

		File projectFile = new File(fileName);
		Project p = new Project(VALID_NAME);
		assertDoesNotThrow(() -> p.saveProject(projectFile));
		assertFalse("isChanged should get changed to false when saving project", p.isChanged());
		
		// TODO try to test the "Throws an IAE if error through delegation to the ProjectWriter" part of design description
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#saveStats(java.io.File)}.
	 */
	@Test
	void testSaveStats() {
		File projectFile = new File(fileNameStats);
		Project p = new Project(VALID_NAME);
		assertDoesNotThrow(() -> p.saveStats(projectFile));
		assertTrue("isChanged should not get changed when saving stats", p.isChanged());

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#addCategoryLog(java.lang.String)}.
	 */
	@Test
	void testAddCategoryLog() {
		Project p = new Project(VALID_NAME);
		assertAll(
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS)),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS.toLowerCase())),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS.toUpperCase())),
				// valid categories, then trying to re add a duplicate:
				() -> assertDoesNotThrow(() -> p.addCategoryLog(cat1Name)),
				() -> assertTrue(p.isChanged()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name)),
				() -> assertDoesNotThrow(() -> p.addCategoryLog(cat2Name)),
				() -> assertTrue(p.isChanged()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name.toLowerCase())),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat2Name.toUpperCase())),
				() -> assertDoesNotThrow(() -> p.addCategoryLog(cat3Name)),
				() -> assertTrue(p.isChanged()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name.toUpperCase())),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat2Name.toLowerCase())),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat3Name.toUpperCase())),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(null)),
				() -> assertEquals(4, p.getCategoryNames().length),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("  design")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("documentation   ")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("   IMPLEMENTATION  ")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("all tasks   ")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("   all tasks")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog("   ALL TASKS  "))
		);
		// TODO not sure if the throws for case insensitive should only be for "All Tasks" or not. 
		// based on the edit category rules, I am assuming it is.
		
		
		// testing the throws messages:
		Exception e = assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS));
		assertEquals("Invalid name.", e.getMessage());
		Exception f = assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(cat1Name));
		assertEquals("Invalid name.", f.getMessage());

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getCategoryNames()}.
	 */
	@Test
	void testGetCategoryNames() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		String[] expected = {
							 ALL_TASKS,
							 "Design",
							 "Documentation",
							 "Implementation"
							 };
		String[] actual = p.getCategoryNames();
		assertAll(
				() -> assertEquals(expected.length, actual.length),
				() -> assertEquals(expected[0], actual[0]),
				() -> assertEquals(expected[1], actual[1]),
				() -> assertEquals(expected[2], actual[2]),
				() -> assertEquals(expected[3], actual[3])
				);
		
		String logBeforeAllTasks = "aaa";
		p.addCategoryLog(logBeforeAllTasks);
		
		// testing with a category whose name comes before All Tasks alpha-numerically. 
		String[] expected2 = {
				 ALL_TASKS,
				 "aaa",
				 "Design",
				 "Documentation",
				 "Implementation"
				 };
		String[] actual2 = p.getCategoryNames();
		assertAll(
			() -> assertEquals(expected2.length, actual2.length),
			() -> assertEquals(expected2[0], actual2[0]),
			() -> assertEquals(expected2[1], actual2[1]),
			() -> assertEquals(expected2[2], actual2[2]),
			() -> assertEquals(expected2[3], actual2[3]),
			() -> assertEquals(expected2[4], actual2[4])
			);

		
	}

	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getCurrentLog()}.
	 */
	@Test
	void testGetCurrentLog() {
		Project p = new Project(VALID_NAME);
		
		assertAll(
				() -> assertEquals(ALL_TASKS, p.getCurrentLog().getName()),
				() -> p.addCategoryLog(cat1Name),
				() -> assertEquals(cat1Name, p.getCurrentLog().getName()),
				() -> p.addCategoryLog(cat2Name),
				() -> assertEquals(cat2Name, p.getCurrentLog().getName()),
				() -> p.addCategoryLog(cat3Name),
				() -> assertEquals(cat3Name, p.getCurrentLog().getName()),
				// removing set to All:
				() -> p.removeCategoryLog(),
				() -> assertEquals(ALL_TASKS, p.getCurrentLog().getName())
				);
	}
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#setCurrentTaskLog(java.lang.String)}.
	 */
	@Test
	void testSetCurrentTaskLog() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		assertAll(
				() -> assertEquals(cat3Name, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog("Not in Category"),
				() -> assertEquals(ALL_TASKS, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(cat1Name),
				() -> assertEquals(cat1Name, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(cat2Name),
				() -> assertEquals(cat2Name, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(cat3Name),
				() -> assertEquals(cat3Name, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(ALL_TASKS),
				() -> assertEquals(ALL_TASKS, p.getCurrentLog().getName()),
				// testing with null and empty, set to All Tasks?
				() -> p.setCurrentTaskLog(cat1Name),
				() -> assertEquals(cat1Name, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(null),
				() -> assertEquals(ALL_TASKS, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(cat1Name),
				() -> assertEquals(cat1Name, p.getCurrentLog().getName()),
				() -> p.setCurrentTaskLog(""),
				() -> assertEquals(ALL_TASKS, p.getCurrentLog().getName())

				
				);
		

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#editCategoryLogName(java.lang.String)}.
	 */
	@Test
	void testEditCategoryLogName() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		assertAll(
				() -> assertEquals(cat3Name, p.getCurrentLog().getName()),
				() -> p.editCategoryLogName("  Abra    "),
				() -> assertEquals("Need to trim leading and trailing whitespace", "Abra", p.getCurrentLog().getName())
				);
		String[] expected1 = {"All Tasks", "Abra", cat1Name, cat2Name};
		String[] actual1 = p.getCategoryNames();
		assertAll(
				() -> assertEquals(expected1.length, actual1.length),
				() -> assertEquals(expected1[0], actual1[0]),
				() -> assertEquals(expected1[1], actual1[1]),
				() -> assertEquals(expected1[2], actual1[2]),
				() -> assertEquals(expected1[3], actual1[3])
				);
		
		
		// setting another: 
		assertAll(
				() -> p.setCurrentTaskLog(cat1Name),
				() -> assertEquals(cat1Name, p.getCurrentLog().getName()),
				() -> p.editCategoryLogName(" Kadabra"),
				() -> assertEquals("Need to trim leading and trailing whitespace", "Kadabra", p.getCurrentLog().getName())
				);
		String[] expected2 = {"All Tasks", "Abra", cat2Name, "Kadabra"};
		String[] actual2 = p.getCategoryNames();
		assertAll(
				() -> assertEquals(expected2.length, actual2.length),
				() -> assertEquals(expected2[0], actual2[0]),
				() -> assertEquals(expected2[1], actual2[1]),
				() -> assertEquals(expected2[2], actual2[2]),
				() -> assertEquals(expected2[3], actual2[3])
				);
		
		// setting the last:
		assertAll(
				() -> p.setCurrentTaskLog(cat2Name),
				() -> assertEquals(cat2Name, p.getCurrentLog().getName()),
				() -> p.editCategoryLogName("Alakazam "),
				() -> assertEquals("Need to trim leading and trailing whitespace", "Alakazam", p.getCurrentLog().getName())
				);
		
		String[] expected3 = {"All Tasks", "Abra", "Alakazam", "Kadabra"};
		String[] actual3 = p.getCategoryNames();
		assertAll(
				() -> assertEquals(expected3.length, actual3.length),
				() -> assertEquals(expected3[0], actual3[0]),
				() -> assertEquals(expected3[1], actual3[1]),
				() -> assertEquals(expected3[2], actual3[2]),
				() -> assertEquals(expected3[3], actual3[3])
				);
		
		// testing the throws: 
		// editCategoryLogName(String categoryName). An IAE is thrown if the categoryName is null, 
		// an empty string, matches ALL_TASKS_NAME, or is a duplicate of the name of another CategoryLog 
		// (case insensitive and including if the name is the same as the list that will be renamed) 
		// with a message of “Invalid name.”.
		assertAll(
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(null)),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("   ")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("  Alakazam  ")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("Alakazam  ")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("  Alakazam")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("aLAKAZAM")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName()),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("  kadabra  ")),
				() -> assertEquals("Alakazam", p.getCurrentLog().getName())
				//  (case insensitive and including if the name is the same as the list that will be renamed)
				);
		
		

		Exception f = assertThrows(IllegalArgumentException.class, () -> p.addCategoryLog(ALL_TASKS));
		assertEquals("Invalid name.", f.getMessage());
		
		p.setCurrentTaskLog(ALL_TASKS);
		Exception k = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("Aloha"));
		assertEquals("The All Tasks log may not be edited.", k.getMessage());
		
		
		// testing the throws for when current log is all tasks.  - I personally believe it is this version ****** but I might be wrong!
		// TODO NOT SURE IF THE CANNOT EDIT ALL TASKS SHOULD SUPERSEDE THE INVALID NAME.
		// the version below has the Cannnot edit all tasks rule supersede the checks on whether name param is valid or not. 
		p.setCurrentTaskLog(ALL_TASKS);
		Exception g = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(ALL_TASKS));
		assertEquals("The All Tasks log may not be edited.", g.getMessage());
		
		Exception h = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(null));
		assertEquals("The All Tasks log may not be edited.", h.getMessage());
		
		Exception i = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(""));
		assertEquals("The All Tasks log may not be edited.", i.getMessage());
		
		Exception j = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("        "));
		assertEquals("The All Tasks log may not be edited.", j.getMessage());
		
		Exception l = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("Alakazam"));
		assertEquals("The All Tasks log may not be edited.", l.getMessage());
		
		
		// TODO NOT SURE IF THE CANNOT EDIT ALL TASKS SHOULD SUPERSEDE THE INVALID NAME.
		// the version below has whether name param is valid or not rule supersede All Tasks log as current log.
//		p.setCurrentTaskLog(ALL_TASKS);
//		Exception g = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(ALL_TASKS));
//		assertEquals("Invalid name.", g.getMessage());
//		
//		Exception h = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(null));
//		assertEquals("Invalid name.", h.getMessage());
//		
//		Exception i = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(""));
//		assertEquals("Invalid name.", i.getMessage());
//		
//		Exception j = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("        "));
//		assertEquals("Invalid name. ", j.getMessage());
//		
//		Exception l = assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName("Alakazam"));
//		assertEquals("Invalid name.", l.getMessage());

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#removeCategoryLog()}.
	 */
	@Test
	void testRemoveCategoryLog() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		// removing cat3
		p.removeCategoryLog();
		assertEquals(ALL_TASKS, p.getCurrentLog().getName());
		String[] expected1 = {
							 ALL_TASKS,
							 "Design",
							 "Documentation"
			 				};
		String[] actual1 = p.getCategoryNames();
		assertAll(
				() -> assertEquals(expected1.length, actual1.length),
				() -> assertEquals(expected1[0], actual1[0]),
				() -> assertEquals(expected1[1], actual1[1]),
				() -> assertEquals(expected1[2], actual1[2])
				);
		
		Exception e = assertThrows(IllegalArgumentException.class, () -> p.removeCategoryLog());
		assertEquals("The All Tasks log may not be deleted.", e.getMessage());
		
		// removing cat1
		p.setCurrentTaskLog(cat1Name);
		p.removeCategoryLog();
		String[] expected2 = {
				 ALL_TASKS,
				 "Documentation"
				};
		String[] actual2 = p.getCategoryNames();
		assertAll(
			() -> assertEquals(expected2.length, actual2.length),
			() -> assertEquals(expected2[0], actual2[0]),
			() -> assertEquals(expected2[1], actual2[1])
			);
		assertEquals(ALL_TASKS, p.getCurrentLog().getName());
		Exception f = assertThrows(IllegalArgumentException.class, () -> p.removeCategoryLog());
		assertEquals("The All Tasks log may not be deleted.", f.getMessage());
		
		// removing the to empty, cat2:
		p.setCurrentTaskLog(cat2Name);
		p.removeCategoryLog();
		String[] expected3 = {
				 ALL_TASKS
				};
		String[] actual3 = p.getCategoryNames();
		assertAll(
			() -> assertEquals(expected3.length, actual3.length),
			() -> assertEquals(expected3[0], actual3[0])
			);
		assertEquals(ALL_TASKS, p.getCurrentLog().getName());
		Exception g = assertThrows(IllegalArgumentException.class, () -> p.removeCategoryLog());
		assertEquals("The All Tasks log may not be deleted.", g.getMessage());
		

		
		
	}
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#removeCategoryLog()}.
	 * Specifically tests removing a populated task log also removes its tasks from the AllTasksLog.
	 */
	@Test
	void testRemovePopulatedCategoryLog() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		
		// populating categories
		p.setCurrentTaskLog(cat1Name);
		p.addTask(t1);
		p.addTask(t2);
		p.addTask(t3);
		p.setCurrentTaskLog(cat2Name);
		p.addTask(t4);
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t5);
		
		// getting references to the category logs
		p.setCurrentTaskLog(cat1Name);
		AbstractTaskLog cat1 = p.getCurrentLog();
		p.setCurrentTaskLog(cat2Name);
		AbstractTaskLog cat2 = p.getCurrentLog();
		p.setCurrentTaskLog(cat3Name);
		AbstractTaskLog cat3 = p.getCurrentLog();
		p.setCurrentTaskLog(ALL_TASKS);
		AbstractTaskLog all = p.getCurrentLog();
		
		// testing all is as expected:
		assertAll(
				() -> assertEquals(5, all.getTaskCount()),
				() -> assertEquals(3, cat1.getTaskCount()),
				() -> assertEquals(1, cat2.getTaskCount()),
				() -> assertEquals(1, cat3.getTaskCount()),
				// now testing the tasks in each:
				() -> assertEquals(all.getTask(0), cat1.getTask(0)),
				() -> assertEquals(all.getTask(1), cat1.getTask(1)),
				() -> assertEquals(all.getTask(2), cat1.getTask(2)),
				() -> assertEquals(all.getTask(3), cat2.getTask(0)),
				() -> assertEquals(all.getTask(4), cat3.getTask(0))
				);
		
		// now removing the category logs and rechecking:
		p.setCurrentTaskLog(cat1Name);
		p.removeCategoryLog();
		assertAll(
				() -> assertEquals(2, all.getTaskCount()),
				() -> assertEquals(3, cat1.getTaskCount()), // still exists because we have a variable in this test preventing garbage collection
				() -> assertEquals(1, cat2.getTaskCount()),
				() -> assertEquals(1, cat3.getTaskCount()),
				// now testing the tasks in each:
				() -> assertEquals(t1, cat1.getTask(0)),
				() -> assertEquals(t2, cat1.getTask(1)),
				() -> assertEquals(t3, cat1.getTask(2)),
				() -> assertEquals(all.getTask(0), cat2.getTask(0)),
				() -> assertEquals(all.getTask(1), cat3.getTask(0))
				);
		
		p.setCurrentTaskLog(cat3Name);
		p.removeCategoryLog();
		assertAll(
				() -> assertEquals(1, all.getTaskCount()),
				() -> assertEquals(3, cat1.getTaskCount()), // still exists because we have a variable in this test preventing garbage collection
				() -> assertEquals(1, cat2.getTaskCount()),
				() -> assertEquals(1, cat3.getTaskCount()), // still exists because we have a variable in this test preventing garbage collection
				// now testing the tasks in each:
				() -> assertEquals(t1, cat1.getTask(0)),
				() -> assertEquals(t2, cat1.getTask(1)),
				() -> assertEquals(t3, cat1.getTask(2)),
				() -> assertEquals(all.getTask(0), cat2.getTask(0)),
				() -> assertEquals(t5, cat3.getTask(0))
				
				);
		
		p.setCurrentTaskLog(cat2Name);
		p.removeCategoryLog();
		assertAll(
				() -> assertEquals(0, all.getTaskCount()),
				() -> assertEquals(3, cat1.getTaskCount()), // still exists because we have a variable in this test preventing garbage collection
				() -> assertEquals(1, cat2.getTaskCount()),
				() -> assertEquals(1, cat3.getTaskCount()), // still exists because we have a variable in this test preventing garbage collection
				// now testing the tasks in each:
				() -> assertEquals(t1, cat1.getTask(0)),
				() -> assertEquals(t2, cat1.getTask(1)),
				() -> assertEquals(t3, cat1.getTask(2)),
				() -> assertEquals(t4, cat2.getTask(0)),
				() -> assertEquals(t5, cat3.getTask(0)),
				// checking that all is truly empty:
				() -> assertThrows(IndexOutOfBoundsException.class, () -> all.getTask(0))
				
				);


		
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#addTask(edu.ncsu.csc216.wolf_tracker.model.task.Task)}.
	 */
	@Test
	void testAddTask() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		// adding all tasks to just 1 category first to make comparison with All Tasks easier:
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t1);
		p.addTask(t2);
		p.addTask(t3);
		
		// comparing all of AllTasks to all of cat3
		AbstractTaskLog cat3Log = p.getCurrentLog();
		p.setCurrentTaskLog(ALL_TASKS);
		AbstractTaskLog allTasks = p.getCurrentLog();
		assertAll(
				() -> assertEquals(cat3Log.getTask(0), allTasks.getTask(0)),
				() -> assertEquals(cat3Log.getTask(1), allTasks.getTask(1)),
				() -> assertEquals(cat3Log.getTask(2), allTasks.getTask(2))
				);
		
		// testing that nothing happens when adding to the AllTasks category:
		p.addTask(t4);
		p.addTask(t5);

		AbstractTaskLog allTasks2 = p.getCurrentLog();
		p.setCurrentTaskLog(cat3Name);
		AbstractTaskLog cat3Log2 = p.getCurrentLog();
		assertAll(
				() -> assertEquals(cat3Log2.getTask(0), allTasks2.getTask(0)),
				() -> assertEquals(cat3Log2.getTask(1), allTasks2.getTask(1)),
				() -> assertEquals(cat3Log2.getTask(2), allTasks2.getTask(2)),
				() -> assertEquals(3, cat3Log2.getTaskCount()),
				() -> assertEquals(3, allTasks2.getTaskCount())
				);
		
		// testing that the two tasks were not modified:
		assertEquals("", t4.getCategoryName());
		assertEquals("", t5.getCategoryName());
		
		// now adding t4 and t5 to cat2 and cat1 respectively:
		p.setCurrentTaskLog(cat2Name);
		p.addTask(t4);
		p.setCurrentTaskLog(cat1Name);
		p.addTask(t5);
		// testing they were set correctly:
		AbstractTaskLog cat1Log = p.getCurrentLog();
		p.setCurrentTaskLog(cat2Name);
		AbstractTaskLog cat2Log = p.getCurrentLog();
		p.setCurrentTaskLog(cat3Name);
		AbstractTaskLog cat3Log3 = p.getCurrentLog();
		p.setCurrentTaskLog(ALL_TASKS);
		AbstractTaskLog allTasks3 = p.getCurrentLog();

		assertAll(
				() -> assertEquals(1, cat2Log.getTaskCount()),
				() -> assertEquals(1, cat1Log.getTaskCount()),
				() -> assertEquals(5, allTasks3.getTaskCount()),
				() -> assertEquals(cat3Log3.getTask(0), allTasks3.getTask(0)),
				() -> assertEquals(cat3Log3.getTask(1), allTasks3.getTask(1)),
				() -> assertEquals(cat3Log3.getTask(2), allTasks3.getTask(2)),
				() -> assertEquals(cat2Log.getTask(0), allTasks3.getTask(3)),
				() -> assertEquals(cat1Log.getTask(0), allTasks3.getTask(4))

				);
		
		// testing throws for adding a task thats already in another category:
		assertDoesNotThrow(() -> p.addTask(t1)); // task log currently on AllTasks so adding shouldn't throw (also shouldn't do anything.)
		p.setCurrentTaskLog(cat1Name);
		assertThrows(IllegalArgumentException.class, () -> p.addTask(t1));

		
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#editTask(int, java.lang.String, int, java.lang.String)}.
	 */
	@Test
	void testEditTask() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		// adding 
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t1);
		p.addTask(t2);
		p.addTask(t3);	
		p.setCurrentTaskLog(cat2Name);
		p.addTask(t4);
		p.setCurrentTaskLog(cat1Name);
		p.addTask(t5);
		
		// editing a task:
		// error throws first:
		assertAll(
				() -> assertThrows(IndexOutOfBoundsException.class, () -> p.editTask(-1, "edited", 20, "task is edited")),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> p.editTask(1, "edited", 20, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "", 20, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, null, 20, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", 0, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", -1, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", 20, "")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", 20, null)),
				// the above will cause changes to the task for fields that do not throw ()
				() -> p.editTask(0, "editedT5", 20, "task5 is edited"),
				() -> assertEquals("editedT5", p.getCurrentLog().getTask(0).getTaskTitle()),
				() -> assertEquals("task5 is edited", p.getCurrentLog().getTask(0).getTaskDetails()),
				() -> assertEquals(20, p.getCurrentLog().getTask(0).getTaskDuration()),
				() -> assertEquals(cat1Name, p.getCurrentLog().getTask(0).getCategoryName()),
				// checking that the task was also changed in all tasks:
				() -> p.setCurrentTaskLog(ALL_TASKS),
				() -> assertEquals("editedT5", p.getCurrentLog().getTask(4).getTaskTitle()),
				() -> assertEquals("task5 is edited", p.getCurrentLog().getTask(4).getTaskDetails()),
				() -> assertEquals(20, p.getCurrentLog().getTask(4).getTaskDuration()),
				() -> assertEquals(cat1Name, p.getCurrentLog().getTask(4).getCategoryName())
				);
		
		// now editing a task in AllTasks and checking if the corresponding task was affected: 
		assertAll(
				() -> assertThrows(IndexOutOfBoundsException.class, () -> p.editTask(-1, "edited", 20, "task is edited")),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> p.editTask(5, "edited", 20, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "", 20, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, null, 20, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", 0, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", -1, "task is edited")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", 20, "")),
				() -> assertThrows(IllegalArgumentException.class, () -> p.editTask(0, "edited", 20, null)),
				() -> p.editTask(0, "editedT1 again", 25, "task1 is edited again"),
				() -> p.editTask(4, "editedT5 again", 30, "task5 is edited again"),
				() -> p.setCurrentTaskLog(cat3Name),
				() -> assertEquals("editedT1 again", p.getCurrentLog().getTask(0).getTaskTitle()),
				() -> assertEquals("task1 is edited again", p.getCurrentLog().getTask(0).getTaskDetails()),
				() -> assertEquals(25, p.getCurrentLog().getTask(0).getTaskDuration()),
				() -> assertEquals(cat3Name, p.getCurrentLog().getTask(0).getCategoryName()),
				// checking that the task was also changed in cat3Name tasks:
				() -> p.setCurrentTaskLog(cat1Name),
				() -> assertEquals("editedT5 again", p.getCurrentLog().getTask(0).getTaskTitle()),
				() -> assertEquals("task5 is edited again", p.getCurrentLog().getTask(0).getTaskDetails()),
				() -> assertEquals(30, p.getCurrentLog().getTask(0).getTaskDuration()),
				() -> assertEquals(cat1Name, p.getCurrentLog().getTask(0).getCategoryName())
				);
		
		
		// doing a final overall check on the tasks to ensure the reference semantics are working as expected:
		p.setCurrentTaskLog(cat1Name);
		AbstractTaskLog cat1Log = p.getCurrentLog();
		p.setCurrentTaskLog(cat2Name);
		AbstractTaskLog cat2Log = p.getCurrentLog();
		p.setCurrentTaskLog(cat3Name);
		AbstractTaskLog cat3Log = p.getCurrentLog();
		p.setCurrentTaskLog(ALL_TASKS);
		AbstractTaskLog allTasks = p.getCurrentLog();

		assertAll(
				() -> assertEquals(3, cat3Log.getTaskCount()),
				() -> assertEquals(1, cat2Log.getTaskCount()),
				() -> assertEquals(1, cat1Log.getTaskCount()),
				() -> assertEquals(5, allTasks.getTaskCount()),
				() -> assertEquals(cat3Log.getTask(0), allTasks.getTask(0)),
				() -> assertEquals(cat3Log.getTask(1), allTasks.getTask(1)),
				() -> assertEquals(cat3Log.getTask(2), allTasks.getTask(2)),
				() -> assertEquals(cat2Log.getTask(0), allTasks.getTask(3)),
				() -> assertEquals(cat1Log.getTask(0), allTasks.getTask(4))

				);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#removeTask(int)}.
	 */
	@Test
	void testRemoveTask() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		// adding 
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t1);
		p.addTask(t2);
		p.addTask(t3);	
		p.setCurrentTaskLog(cat2Name);
		p.addTask(t4);
		p.setCurrentTaskLog(cat1Name);
		p.addTask(t5);
		
		p.setCurrentTaskLog(ALL_TASKS);
		// testing that removing from All Tasks removes from the category. 
		p.setCurrentTaskLog(cat1Name);
		AbstractTaskLog cat1Log = p.getCurrentLog();
		p.setCurrentTaskLog(cat2Name);
		AbstractTaskLog cat2Log = p.getCurrentLog();
		p.setCurrentTaskLog(cat3Name);
		AbstractTaskLog cat3Log = p.getCurrentLog();
		p.setCurrentTaskLog(ALL_TASKS);
		AbstractTaskLog allTasks = p.getCurrentLog();
		p.removeTask(0);

		assertAll(
				() -> assertEquals(2, cat3Log.getTaskCount()),
				() -> assertEquals(1, cat2Log.getTaskCount()),
				() -> assertEquals(1, cat1Log.getTaskCount()),
				() -> assertEquals(4, allTasks.getTaskCount()),
				() -> assertEquals(cat3Log.getTask(0), allTasks.getTask(0)),
				() -> assertEquals(cat3Log.getTask(1), allTasks.getTask(1)),
				() -> assertEquals(cat2Log.getTask(0), allTasks.getTask(2)),
				() -> assertEquals(cat1Log.getTask(0), allTasks.getTask(3))

				);
		
		
		// remove from end
		p.removeTask(3);

		assertAll(
				() -> assertEquals(2, cat3Log.getTaskCount()),
				() -> assertEquals(1, cat2Log.getTaskCount()),
				() -> assertEquals(0, cat1Log.getTaskCount()),
				() -> assertEquals(3, allTasks.getTaskCount()),
				() -> assertEquals(cat3Log.getTask(0), allTasks.getTask(0)),
				() -> assertEquals(cat3Log.getTask(1), allTasks.getTask(1)),
				() -> assertEquals(cat2Log.getTask(0), allTasks.getTask(2))

				);
		
		// remove from middle
		p.removeTask(1);

		assertAll(
				() -> assertEquals(1, cat3Log.getTaskCount()),
				() -> assertEquals(1, cat2Log.getTaskCount()),
				() -> assertEquals(0, cat1Log.getTaskCount()),
				() -> assertEquals(2, allTasks.getTaskCount()),
				() -> assertEquals(cat3Log.getTask(0), allTasks.getTask(0)),
				() -> assertEquals(cat2Log.getTask(0), allTasks.getTask(1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> p.removeTask(-1)),
				() -> assertThrows(IndexOutOfBoundsException.class, () -> p.removeTask(2))
				);
		
		// removing the rest of the tasks:
		p.removeTask(0);

		assertAll(
				() -> assertEquals(0, cat3Log.getTaskCount()),
				() -> assertEquals(1, cat2Log.getTaskCount()),
				() -> assertEquals(0, cat1Log.getTaskCount()),
				() -> assertEquals(1, allTasks.getTaskCount()),
				() -> assertEquals(cat2Log.getTask(0), allTasks.getTask(0))
				);
		
		p.removeTask(0);

		assertAll(
				() -> assertEquals(0, cat3Log.getTaskCount()),
				() -> assertEquals(0, cat2Log.getTaskCount()),
				() -> assertEquals(0, cat1Log.getTaskCount()),
				() -> assertEquals(0, allTasks.getTaskCount())
				);
		
		// re-populating the tasks
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t1Dupe);
		p.addTask(t2Dupe);
		p.addTask(t3Dupe);
		p.setCurrentTaskLog(cat2Name);
		p.addTask(t4Dupe);
		p.setCurrentTaskLog(cat1Name);
		p.addTask(t5Dupe);
		// TODO add the tests for removing from category removes from all. 
		
		
		
		
		
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#getMostRecentTasks()}.
	 */
	@Test
	void testGetMostRecentTasks() {
		Project p = new Project(VALID_NAME);
		p.addCategoryLog(cat1Name);
		p.addCategoryLog(cat2Name);
		p.addCategoryLog(cat3Name);
		
		// adding 
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t1);
//		p.addTask(t2);
//		p.addTask(t3);	
		p.setCurrentTaskLog(cat2Name);
		p.addTask(t4);
		p.setCurrentTaskLog(cat1Name);
//		p.addTask(t5);
		
		
		// getting the most recent tasks for each:
		String[][] expected1 = { {"None", "", cat1Name},
								{"Task4", "20", cat2Name},
								{"Task1", "5", cat3Name} };
		
		String[][] actual1 = p.getMostRecentTasks();
		assertAll(
				// cat1 - currently empty
				() -> assertEquals(expected1[0][0], actual1[0][0]),
				() -> assertEquals(expected1[0][1], actual1[0][1]),
				() -> assertEquals(expected1[0][2], actual1[0][2]),
				// cat2 - one task
				() -> assertEquals(expected1[1][0], actual1[1][0]),
				() -> assertEquals(expected1[1][1], actual1[1][1]),
				() -> assertEquals(expected1[1][2], actual1[1][2]),
				// cat3 - one task
				() -> assertEquals(expected1[2][0], actual1[2][0]),
				() -> assertEquals(expected1[2][1], actual1[2][1]),
				() -> assertEquals(expected1[2][2], actual1[2][2])

				);
		
		p.addTask(t5); // adding task5 to cat1
		p.setCurrentTaskLog(cat3Name);
		p.addTask(t2);
		p.addTask(t3);
		
		String[][] expected2 = { {"Task5", "25", cat1Name},
								 {"Task4", "20", cat2Name},
								 {"Task3", "15", cat3Name} };

		String[][] actual2 = p.getMostRecentTasks();
		
		assertAll(
				// cat1 - currently empty
				() -> assertEquals(expected2[0][0], actual2[0][0]),
				() -> assertEquals(expected2[0][1], actual2[0][1]),
				() -> assertEquals(expected2[0][2], actual2[0][2]),
				// cat2 - one task
				() -> assertEquals(expected2[1][0], actual2[1][0]),
				() -> assertEquals(expected2[1][1], actual2[1][1]),
				() -> assertEquals(expected2[1][2], actual2[1][2]),
				// cat3 - one task
				() -> assertEquals(expected2[2][0], actual2[2][0]),
				() -> assertEquals(expected2[2][1], actual2[2][1]),
				() -> assertEquals(expected2[2][2], actual2[2][2])

				);
		
		p.setCurrentTaskLog(cat2Name);
		// removing some tasks and rechecking
		p.removeTask(0); // removing task 4
		
		p.setCurrentTaskLog(cat3Name);
		p.removeTask(1); // removing task 2 // cat3 most recent should be unchanged. 
		
		String[][] expected3 = { {"Task5", "25", cat1Name},
								 {"None", "", cat2Name},
								 {"Task3", "15", cat3Name} };
		
		String[][] actual3 = p.getMostRecentTasks();
		
		assertAll(
				// cat1 - currently empty
				() -> assertEquals(expected3[0][0], actual3[0][0]),
				() -> assertEquals(expected3[0][1], actual3[0][1]),
				() -> assertEquals(expected3[0][2], actual3[0][2]),
				// cat2 - one task
				() -> assertEquals(expected3[1][0], actual3[1][0]),
				() -> assertEquals(expected3[1][1], actual3[1][1]),
				() -> assertEquals(expected3[1][2], actual3[1][2]),
				// cat3 - one task
				() -> assertEquals(expected3[2][0], actual3[2][0]),
				() -> assertEquals(expected3[2][1], actual3[2][1]),
				() -> assertEquals(expected3[2][2], actual3[2][2])
		
				);
		
	
	}
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#setChanged(boolean)}.
	 */
	@Test
	void testSetChanged() {
		Project p = new Project(VALID_NAME);
		assertTrue(p.isChanged());
		p.setChanged(false);
		assertFalse(p.isChanged());
		p.setChanged(true);
		assertTrue(p.isChanged());
		
		// testing 
		File projectFile = new File(fileName);
		p.saveProject(projectFile);
		assertFalse(p.isChanged());
		
		// now testing that saving the stats does not set is changed to false:
		p.setChanged(true);
		File statsFile = new File(fileNameStats);
		p.saveStats(statsFile);
		assertTrue(p.isChanged());
	}

	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.project.Project#isChanged()}.
	 */
	@Test
	void testIsChanged() {
		// Save between changes: 
		// list of things that modify isChanged:
		// adding a categoryLog = true addCategoryLog()
		// -- invalid cat log should not change to true
		// editing categoryLog = true editCategoryLogName()
		// -- invalid logname should not change to true
		// removing category log = true removeCategoryLogName()
		// -- calling on AllTasks should not change to true
		// removing task = true 
		// -- removing a task that doesnt exist should not change to true?
		// modifying task = true
		// -- modifying a task improperly should not change to true
		// adding task = true
		// -- adding a task improperly should not set to true
		//\\//\\
		// things that shouldn't modify is changed:
		// getCategoryNames()
		// setCurrentTaskLog()
		// saveStats()
		// getMostRecentTasks()
		Project p = new Project(VALID_NAME);
		assertTrue(p.isChanged());
		
		// testing adding and setting 
		p.setChanged(false);
		p.addCategoryLog(cat1Name);
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		p.addCategoryLog(cat2Name);
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		p.addCategoryLog(cat3Name);
		assertTrue(p.isChanged());
		
		// adding 
		p.setChanged(false);
		p.setCurrentTaskLog(cat3Name);
		assertFalse(p.isChanged());
		
		p.addTask(t1);
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		p.addTask(t2);
		assertTrue(p.isChanged());
		
		
		p.setChanged(false);
		p.addTask(t3);
		assertTrue(p.isChanged());
		
		
		p.setChanged(false);
		p.setCurrentTaskLog(cat2Name);
		assertFalse(p.isChanged());
		
		p.addTask(t4);
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		p.setCurrentTaskLog(cat1Name);
		assertFalse(p.isChanged());
		
		p.addTask(t5);
		assertTrue(p.isChanged());
		
		
		// testing editing
		p.setChanged(false);
		p.editCategoryLogName("new design");
		assertTrue(p.isChanged());
		p.editCategoryLogName(cat1Name);
		
		p.setChanged(false);
		p.setCurrentTaskLog(ALL_TASKS);
		assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(ALL_TASKS));
		assertFalse(p.isChanged());
		
		p.setCurrentTaskLog(cat1Name);
		assertEquals(cat1Name, p.getCurrentLog().getName());
		assertThrows(IllegalArgumentException.class, () -> p.editCategoryLogName(ALL_TASKS));
		assertEquals(cat1Name, p.getCurrentLog().getName());
		assertFalse(p.isChanged());
		
		p.editTask(0, "Task5 edit", 30, "Task5 edited description");
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		assertThrows(IllegalArgumentException.class, () -> p.editTask(0, null, 0, ""));
		assertFalse(p.isChanged());
		
		
		// testing removing
		p.removeTask(0);
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		assertEquals(cat1Name, p.getCurrentLog().getName());
		assertThrows(IndexOutOfBoundsException.class, () -> p.removeTask(0));
//		p.removeTask(0);
		assertFalse(p.isChanged());
		
		p.removeCategoryLog();
		assertTrue(p.isChanged());
		
		p.setChanged(false);
		assertEquals(ALL_TASKS, p.getCurrentLog().getName());
		assertThrows(IllegalArgumentException.class, () -> p.removeCategoryLog());
		assertFalse(p.isChanged());
		
		// testing that the methods that should not modify do not modify. 
		assertAll(
				() -> p.getCategoryNames(),
				() -> assertFalse(p.isChanged()),
				() -> p.getCurrentLog(),
				() -> assertFalse(p.isChanged()),
				() -> p.getMostRecentTasks(),
				() -> assertFalse(p.isChanged())
				);
	}






}
