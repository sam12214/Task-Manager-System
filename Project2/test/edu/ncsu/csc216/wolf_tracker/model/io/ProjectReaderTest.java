/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.io;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.File;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
import edu.ncsu.csc216.wolf_tracker.model.project.Project;

/**
 * Test class for the ProjectWriter class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class ProjectReaderTest {

	/** project1.txt file path */
	private final String project1File = "test-files/project1.txt";
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}.
	 */
	@Test
	void testReadProjectFile() {
		Project p;
		File projectFile = new File(project1File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		p = ProjectReader.readProjectFile(projectFile);
		String[] categoryNames = {AllTasksLog.ALL_TASKS_NAME,
								  "Debugging",
								  "Deployment",
								  "Design",
								  "Documentation",
								  "Implementation",
								  "System Test",
								  "Unit Test" };
		assertAll(
				() -> assertEquals(categoryNames[0], p.getCategoryNames()[0]),
				() -> assertEquals(categoryNames[1], p.getCategoryNames()[1]),
				() -> assertEquals(categoryNames[2], p.getCategoryNames()[2]),
				() -> assertEquals(categoryNames[3], p.getCategoryNames()[3]),
				() -> assertEquals(categoryNames[4], p.getCategoryNames()[4]),
				() -> assertEquals(categoryNames[5], p.getCategoryNames()[5]),
				() -> assertEquals(categoryNames[6], p.getCategoryNames()[6]),
				() -> assertEquals(categoryNames[7], p.getCategoryNames()[7])
				);
	}

}
