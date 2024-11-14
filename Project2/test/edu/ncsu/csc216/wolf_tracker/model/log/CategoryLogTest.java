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

/**
 * Test class for the CategoryLog class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class CategoryLogTest {

	/** valid task log name */
	private static final String VALID_NAME = "Design";
	/** valid task log name starting with a */
	private static final String VALID_NAME_A = "Assign";
	/** valid task log name starting with b */
	private static final String VALID_NAME_B = "Benign";
	/** valid task log name starting with c */
	private static final String VALID_NAME_C = "Cosign";
	/** valid task log name, same as VALID_NAME but longer */
	private static final String VALID_NAME_SIMILAR = "Designing";
	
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
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog#CategoryLog(java.lang.String)}.
	 */
	@Test
	void testCategoryLog() {
		assertDoesNotThrow(() -> new CategoryLog(VALID_NAME));
		assertThrows(IllegalArgumentException.class, () -> new CategoryLog(""));
		assertThrows(IllegalArgumentException.class, () -> new CategoryLog(null));
		CategoryLog cat = new CategoryLog(VALID_NAME);
		assertEquals(VALID_NAME, cat.getName());
	}
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog#addTask(edu.ncsu.csc216.wolf_tracker.model.task.Task)}.
	 */
	@Test
	void testAddTask() {
		CategoryLog cat = new CategoryLog(VALID_NAME);
		assertAll(
				// task1
				() -> assertEquals("", t1.getCategoryName()),
				() -> cat.addTask(t1),
				() -> assertEquals(VALID_NAME, t1.getCategoryName()),
				// task2
				() -> assertEquals("", t2.getCategoryName()),
				() -> cat.addTask(t2),
				() -> assertEquals(VALID_NAME, t2.getCategoryName()),
				// task3
				() -> assertEquals("", t3.getCategoryName()),
				() -> cat.addTask(t3),
				() -> assertEquals(VALID_NAME, t3.getCategoryName()),
				// task4
				() -> assertEquals("", t4.getCategoryName()),
				() -> cat.addTask(t4),
				() -> assertEquals(VALID_NAME, t4.getCategoryName()),
				// task5
				() -> assertEquals("", t5.getCategoryName()),
				() -> cat.addTask(t5),
				() -> assertEquals(VALID_NAME, t5.getCategoryName())
		);
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog#setTask(int, edu.ncsu.csc216.wolf_tracker.model.task.Task)}.
	 */
	@Test
	void testSetTask() {
		CategoryLog cat = new CategoryLog(VALID_NAME);
		
		cat.addTask(t1);
		cat.addTask(t2);
		cat.addTask(t3);
		cat.addTask(t4);
		cat.addTask(t5);
		
		assertAll(
				// task1
				() -> assertEquals("", t1Dupe.getCategoryName()),
				() -> cat.setTask(0, t1Dupe),
				() -> assertEquals(VALID_NAME, t1Dupe.getCategoryName()),
				// task2
				() -> assertEquals("", t2Dupe.getCategoryName()),
				() -> cat.setTask(1, t2Dupe),
				() -> assertEquals(VALID_NAME, t2Dupe.getCategoryName()),
				// task3
				() -> assertEquals("", t3Dupe.getCategoryName()),
				() -> cat.setTask(2, t3Dupe),
				() -> assertEquals(VALID_NAME, t3Dupe.getCategoryName()),
				// task4
				() -> assertEquals("", t4Dupe.getCategoryName()),
				() -> cat.setTask(3, t4Dupe),
				() -> assertEquals(VALID_NAME, t4Dupe.getCategoryName()),
				// task5
				() -> assertEquals("", t5Dupe.getCategoryName()),
				() -> cat.setTask(4, t5Dupe),
				() -> assertEquals(VALID_NAME, t5Dupe.getCategoryName())
				);
	}


	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog#compareTo(edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog)}.
	 */
	@Test
	void testCompareTo() {
		CategoryLog catA = new CategoryLog(VALID_NAME_A);
		CategoryLog cata = new CategoryLog(VALID_NAME_A.toLowerCase());
		CategoryLog catB = new CategoryLog(VALID_NAME_B);
		CategoryLog catb = new CategoryLog(VALID_NAME_B.toLowerCase());
		CategoryLog catC = new CategoryLog(VALID_NAME_C);
		CategoryLog catc = new CategoryLog(VALID_NAME_C.toLowerCase());
		CategoryLog catD = new CategoryLog(VALID_NAME);
		CategoryLog catd = new CategoryLog(VALID_NAME.toLowerCase());
		CategoryLog catDSimilar = new CategoryLog(VALID_NAME_SIMILAR);
		CategoryLog catdSimilar = new CategoryLog(VALID_NAME_SIMILAR.toLowerCase());
		
		assertAll(
				// catA to each:
				() -> assertEquals(0, catA.compareTo(catA)),
				() -> assertEquals(0, catA.compareTo(cata)),
				() -> assertEquals(-1, catA.compareTo(catB)),
				() -> assertEquals(-1, catA.compareTo(catb)),
				() -> assertEquals(-1, catA.compareTo(catC)),
				() -> assertEquals(-1, catA.compareTo(catc)),
				() -> assertEquals(-1, catA.compareTo(catD)),
				() -> assertEquals(-1, catA.compareTo(catd)),
				() -> assertEquals(-1, catA.compareTo(catDSimilar)),
				() -> assertEquals(-1, catA.compareTo(catdSimilar)),
				
				
				// catB to each:
				() -> assertEquals(1, catB.compareTo(catA)),
				() -> assertEquals(1, catB.compareTo(cata)),
				() -> assertEquals(0, catB.compareTo(catB)),
				() -> assertEquals(0, catB.compareTo(catb)),
				() -> assertEquals(-1, catB.compareTo(catC)),
				() -> assertEquals(-1, catB.compareTo(catc)),
				() -> assertEquals(-1, catB.compareTo(catD)),
				() -> assertEquals(-1, catB.compareTo(catd)),
				() -> assertEquals(-1, catB.compareTo(catDSimilar)),
				() -> assertEquals(-1, catB.compareTo(catdSimilar)),
				
				// catC to each:
				() -> assertEquals(1, catC.compareTo(catA)),
				() -> assertEquals(1, catC.compareTo(cata)),
				() -> assertEquals(1, catC.compareTo(catB)),
				() -> assertEquals(1, catC.compareTo(catb)),
				() -> assertEquals(0, catC.compareTo(catC)),
				() -> assertEquals(0, catC.compareTo(catc)),
				() -> assertEquals(-1, catC.compareTo(catD)),
				() -> assertEquals(-1, catC.compareTo(catd)),
				() -> assertEquals(-1, catC.compareTo(catDSimilar)),
				() -> assertEquals(-1, catC.compareTo(catdSimilar)),
				
				// catD to each:
				() -> assertEquals(1, catD.compareTo(catA)),
				() -> assertEquals(1, catD.compareTo(cata)),
				() -> assertEquals(1, catD.compareTo(catB)),
				() -> assertEquals(1, catD.compareTo(catb)),
				() -> assertEquals(1, catD.compareTo(catC)),
				() -> assertEquals(1, catD.compareTo(catc)),
				() -> assertEquals(0, catD.compareTo(catD)),
				() -> assertEquals(0, catD.compareTo(catd)),
				() -> assertEquals(-1, catD.compareTo(catDSimilar)),
				() -> assertEquals(-1, catD.compareTo(catdSimilar))
				);
		
		/* CITATION: The idea for the below tests comes from the Java api webpage for the Comparable interface:
		 *
		 * "-The implementor must ensure sgn(x.compareTo(y)) == -sgn(y.compareTo(x)) for all x and y. (This implies that x.compareTo(y)
		 *   must throw an exception iff y.compareTo(x) throws an exception.)
		 *  -The implementor must also ensure that the relation is transitive: (x.compareTo(y)>0 && y.compareTo(z)>0) implies x.compareTo(z)>0.
		 *  -Finally, the implementor must ensure that x.compareTo(y)==0 implies that sgn(x.compareTo(z)) == sgn(y.compareTo(z)), for all z."
		 */
		
	}

}
