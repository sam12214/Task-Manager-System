/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.io;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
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

	/** project0.txt file path */
	private final String project0File = "test-files/project0.txt";
	/** project1.txt file path */
	private final String project1File = "test-files/project1.txt";
	/** project2.txt file path */
	private final String project2File = "test-files/project2.txt";
	/** project3.txt file path */
	private final String project3File = "test-files/project3.txt";
	/** project4.txt file path */
	private final String project4File = "test-files/project4.txt";
	/** project5.txt file path */
	private final String project5File = "test-files/project5.txt";
	/** project6.txt file path */
	private final String project6File = "test-files/project6.txt";
	/** project7.txt file path */
	private final String project7File = "test-files/project7.txt";
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}.
	 */
	@Test
	void testReadProjectFile() {
		Project p;
		File projectFile = new File(project1File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		p = ProjectReader.readProjectFile(projectFile);
		assertEquals("CSC 216 Task Log", p.getProjectName());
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
		
		
		///////////////////////////////////////////
		// testing the tasks for each category: //
		/////////////////////////////////////////
		
		
		String[][] allTasksExp = {
								{"Read Project 2 requirements", "45", "Design"}, 
								{"Created CRC Cards", "27", "Design"},
								{"Transfered CRC Cards to UMLetino", "35", "Design"},
								{"Downloaded design proposal and rational template", "5", "Design"},
								{"Wrote design proposal and rationale", "75", "Design"},
								{"Identify 5 system tests", "20", "System Test"},
								{"Created P2P2 skeleton", "48", "Implementation"},
								{"Added Javadoc", "65", "Documentation"},
								{"Implemented & Tested POJO", "30", "Implementation"},
								{"Implemented file reader class", "35", "Implementation"},
								{"Tested reader class", "32", "Unit Test"},
								{"Debugging Reader Bug", "15", "Debugging"},
								{"Ran System Tests", "20", "System Test"},
								{"Generated Javadoc", "15", "Documentation"}
							  };
		p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
		String[][] allTasksAct = p.getCurrentLog().getTasksAsArray();
		
		assertAll(
				// task1:
				() -> assertEquals(allTasksExp[0][0], allTasksAct[0][0]),
				() -> assertEquals(allTasksExp[0][1], allTasksAct[0][1]),
				() -> assertEquals(allTasksExp[0][2], allTasksAct[0][2]),
				// task2:
				() -> assertEquals(allTasksExp[1][0], allTasksAct[1][0]),
				() -> assertEquals(allTasksExp[1][1], allTasksAct[1][1]),
				() -> assertEquals(allTasksExp[1][2], allTasksAct[1][2]),
				// task3:
				() -> assertEquals(allTasksExp[2][0], allTasksAct[2][0]),
				() -> assertEquals(allTasksExp[2][1], allTasksAct[2][1]),
				() -> assertEquals(allTasksExp[2][2], allTasksAct[2][2]),
				// task4:		
				() -> assertEquals(allTasksExp[3][0], allTasksAct[3][0]),
				() -> assertEquals(allTasksExp[3][1], allTasksAct[3][1]),
				() -> assertEquals(allTasksExp[3][2], allTasksAct[3][2]),
				// task5:		
				() -> assertEquals(allTasksExp[4][0], allTasksAct[4][0]),
				() -> assertEquals(allTasksExp[4][1], allTasksAct[4][1]),
				() -> assertEquals(allTasksExp[4][2], allTasksAct[4][2]),
				// task6:		
				() -> assertEquals(allTasksExp[5][0], allTasksAct[5][0]),
				() -> assertEquals(allTasksExp[5][1], allTasksAct[5][1]),
				() -> assertEquals(allTasksExp[5][2], allTasksAct[5][2]),
				// task7:		
				() -> assertEquals(allTasksExp[6][0], allTasksAct[6][0]),
				() -> assertEquals(allTasksExp[6][1], allTasksAct[6][1]),
				() -> assertEquals(allTasksExp[6][2], allTasksAct[6][2]),
				// task8:		
				() -> assertEquals(allTasksExp[7][0], allTasksAct[7][0]),
				() -> assertEquals(allTasksExp[7][1], allTasksAct[7][1]),
				() -> assertEquals(allTasksExp[7][2], allTasksAct[7][2]),
				// task9:		
				() -> assertEquals(allTasksExp[8][0], allTasksAct[8][0]),
				() -> assertEquals(allTasksExp[8][1], allTasksAct[8][1]),
				() -> assertEquals(allTasksExp[8][2], allTasksAct[8][2]),
				// task10:		
				() -> assertEquals(allTasksExp[9][0], allTasksAct[9][0]),
				() -> assertEquals(allTasksExp[9][1], allTasksAct[9][1]),
				() -> assertEquals(allTasksExp[9][2], allTasksAct[9][2]),
				// task11:		
				() -> assertEquals(allTasksExp[10][0], allTasksAct[10][0]),
				() -> assertEquals(allTasksExp[10][1], allTasksAct[10][1]),
				() -> assertEquals(allTasksExp[10][2], allTasksAct[10][2]),
				// task12:	
				() -> assertEquals(allTasksExp[11][0], allTasksAct[11][0]),
				() -> assertEquals(allTasksExp[11][1], allTasksAct[11][1]),
				() -> assertEquals(allTasksExp[11][2], allTasksAct[11][2]),
				// task13:	
				() -> assertEquals(allTasksExp[12][0], allTasksAct[12][0]),
				() -> assertEquals(allTasksExp[12][1], allTasksAct[12][1]),
				() -> assertEquals(allTasksExp[12][2], allTasksAct[12][2]),
				// task14:		
				() -> assertEquals(allTasksExp[13][0], allTasksAct[13][0]),
				() -> assertEquals(allTasksExp[13][1], allTasksAct[13][1]),
				() -> assertEquals(allTasksExp[13][2], allTasksAct[13][2])

				);
		
		
		
		
		// testing for debugging
		String[][] debuggingExp = {
				{"Debugging Reader Bug", "15", "Debugging"}
			  };
		
		p.setCurrentTaskLog("Debugging");
		String[][] debuggingAct = p.getCurrentLog().getTasksAsArray();
		
		assertAll(
				// task1:
				() -> assertEquals(debuggingExp[0][0], debuggingAct[0][0]),
				() -> assertEquals(debuggingExp[0][1], debuggingAct[0][1]),
				() -> assertEquals(debuggingExp[0][2], debuggingAct[0][2])
				);
		
		
		
		
		// testing for deployment
		p.setCurrentTaskLog("Deployment");
		String[][] deploymentAct = p.getCurrentLog().getTasksAsArray();
		
		assertAll(
				// task1:
				() -> assertEquals(0, deploymentAct.length)
				);
		
		
		
		
		// testing for design
		String[][] designExp = {
				{"Read Project 2 requirements", "45", "Design"}, 
				{"Created CRC Cards", "27", "Design"},
				{"Transfered CRC Cards to UMLetino", "35", "Design"},
				{"Downloaded design proposal and rational template", "5", "Design"},
				{"Wrote design proposal and rationale", "75", "Design"}
			  };
		
		p.setCurrentTaskLog("Design");
		String[][] designAct = p.getCurrentLog().getTasksAsArray();
		
		assertAll(
				// task1:
				() -> assertEquals(designExp[0][0], designAct[0][0]),
				() -> assertEquals(designExp[0][1], designAct[0][1]),
				() -> assertEquals(designExp[0][2], designAct[0][2]),
				// task2:
				() -> assertEquals(designExp[1][0], designAct[1][0]),
				() -> assertEquals(designExp[1][1], designAct[1][1]),
				() -> assertEquals(designExp[1][2], designAct[1][2]),
				// task3:
				() -> assertEquals(designExp[2][0], designAct[2][0]),
				() -> assertEquals(designExp[2][1], designAct[2][1]),
				() -> assertEquals(designExp[2][2], designAct[2][2]),
				// task4:		
				() -> assertEquals(designExp[3][0], designAct[3][0]),
				() -> assertEquals(designExp[3][1], designAct[3][1]),
				() -> assertEquals(designExp[3][2], designAct[3][2]),
				// task5:		
				() -> assertEquals(designExp[4][0], designAct[4][0]),
				() -> assertEquals(designExp[4][1], designAct[4][1]),
				() -> assertEquals(designExp[4][2], designAct[4][2])
				);
		
		
		
		
		// testing for Documentation
		String[][] documentationExp = {
				{"Added Javadoc", "65", "Documentation"},
				{"Generated Javadoc", "15", "Documentation"}
			  };
		
		p.setCurrentTaskLog("Documentation");
		String[][] documentationAct = p.getCurrentLog().getTasksAsArray();
		assertAll(
				// task1:
				() -> assertEquals(documentationExp[0][0], documentationAct[0][0]),
				() -> assertEquals(documentationExp[0][1], documentationAct[0][1]),
				() -> assertEquals(documentationExp[0][2], documentationAct[0][2]),
				// task2:
				() -> assertEquals(documentationExp[1][0], documentationAct[1][0]),
				() -> assertEquals(documentationExp[1][1], documentationAct[1][1]),
				() -> assertEquals(documentationExp[1][2], documentationAct[1][2])
				);
		
		
		
		
		// testing for implementation
		String[][] implementationExp = {
				{"Created P2P2 skeleton", "48", "Implementation"},
				{"Implemented & Tested POJO", "30", "Implementation"},
				{"Implemented file reader class", "35", "Implementation"}
			  };
		
		p.setCurrentTaskLog("Implementation");
		String[][] implementationAct = p.getCurrentLog().getTasksAsArray();
		assertAll(
				// task1:
				() -> assertEquals(implementationExp[0][0], implementationAct[0][0]),
				() -> assertEquals(implementationExp[0][1], implementationAct[0][1]),
				() -> assertEquals(implementationExp[0][2], implementationAct[0][2]),
				// task2:
				() -> assertEquals(implementationExp[1][0], implementationAct[1][0]),
				() -> assertEquals(implementationExp[1][1], implementationAct[1][1]),
				() -> assertEquals(implementationExp[1][2], implementationAct[1][2]),
				// task3:
				() -> assertEquals(implementationExp[2][0], implementationAct[2][0]),
				() -> assertEquals(implementationExp[2][1], implementationAct[2][1]),
				() -> assertEquals(implementationExp[2][2], implementationAct[2][2])
				);
		
		
		
		
		// testing for system test
		String[][] systemTestExp = {
				{"Identify 5 system tests", "20", "System Test"},
				{"Ran System Tests", "20", "System Test"}
			  };
		
		p.setCurrentTaskLog("System Test");
		String[][] systemTestAct = p.getCurrentLog().getTasksAsArray();
		assertAll(
				// task1:
				() -> assertEquals(systemTestExp[0][0], systemTestAct[0][0]),
				() -> assertEquals(systemTestExp[0][1], systemTestAct[0][1]),
				() -> assertEquals(systemTestExp[0][2], systemTestAct[0][2]),
				// task2:
				() -> assertEquals(systemTestExp[1][0], systemTestAct[1][0]),
				() -> assertEquals(systemTestExp[1][1], systemTestAct[1][1]),
				() -> assertEquals(systemTestExp[1][2], systemTestAct[1][2])
				);
		
		
		
		
		// testing for unit test
		String[][] unitTestExp = {
				{"Tested reader class", "32", "Unit Test"}
			  };
		
		p.setCurrentTaskLog("Unit Test");
		String[][] unitTestAct = p.getCurrentLog().getTasksAsArray();
		assertAll(
				// task1:
				() -> assertEquals(unitTestExp[0][0], unitTestAct[0][0]),
				() -> assertEquals(unitTestExp[0][1], unitTestAct[0][1]),
				() -> assertEquals(unitTestExp[0][2], unitTestAct[0][2])
				);
	}
	
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP0() {
		File projectFile = new File(project0File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		Project p = ProjectReader.readProjectFile(projectFile);
		assertEquals("CSC 216 Project 2", p.getProjectName());
		assertEquals(1, p.getCategoryNames().length);
		assertEquals(AllTasksLog.ALL_TASKS_NAME, p.getCategoryNames()[0]);
		p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
		assertEquals(0, p.getCurrentLog().getTaskCount());
	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP2() {
		File projectFile = new File(project2File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		Project p = ProjectReader.readProjectFile(projectFile);
		assertAll(
				() -> assertEquals("CSC 216 Task Log", p.getProjectName()),
				() -> assertEquals(4, p.getCategoryNames().length),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, p.getCategoryNames()[0]),
				() -> assertEquals("Debugging", p.getCategoryNames()[1]),
				() -> assertEquals("Design", p.getCategoryNames()[2]),
				() -> assertEquals("Requirements", p.getCategoryNames()[3]),
				() -> p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME),
				() -> assertEquals(0, p.getCurrentLog().getTaskCount())
				);

	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP3() {
		File projectFile = new File(project3File);
		Exception e = assertThrows(IllegalArgumentException.class, () -> ProjectReader.readProjectFile(projectFile));
		assertEquals("Unable to load file.", e.getMessage());
	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP4() {
		File projectFile = new File(project4File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		Project p = ProjectReader.readProjectFile(projectFile);
		assertAll(
				() -> assertEquals("CSC 216 Task Log", p.getProjectName()),
				() -> assertEquals(2, p.getCategoryNames().length),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, p.getCategoryNames()[0]),
				() -> assertEquals("Design", p.getCategoryNames()[1]),
				() -> p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME),
				() -> assertEquals(0, p.getCurrentLog().getTaskCount())
				);
		

	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP5() {
		File projectFile = new File(project5File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		Project p = ProjectReader.readProjectFile(projectFile);
		assertAll(
				() -> assertEquals("CSC 216 Task Log", p.getProjectName()),
				() -> assertEquals(2, p.getCategoryNames().length),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, p.getCategoryNames()[0]),
				() -> assertEquals("Design", p.getCategoryNames()[1]),
				() -> p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME),
				() -> assertEquals(0, p.getCurrentLog().getTaskCount())
				);

	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP6() {
		File projectFile = new File(project6File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		Project p = ProjectReader.readProjectFile(projectFile);
		assertAll(
				() -> assertEquals("CSC 216 Task Log", p.getProjectName()),
				() -> assertEquals(2, p.getCategoryNames().length),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, p.getCategoryNames()[0]),
				() -> assertEquals("Design", p.getCategoryNames()[1]),
				() -> p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME),
				() -> assertEquals(0, p.getCurrentLog().getTaskCount())
				);

	}
	
	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectReader#readProjectFile(java.io.File)}. 
	 */
	@Test
	void testReadProjectFileP7() {
		File projectFile = new File(project7File);
		assertDoesNotThrow(() -> ProjectReader.readProjectFile(projectFile));
		Project p = ProjectReader.readProjectFile(projectFile);
		assertAll(
				() -> assertEquals("CSC 216 Task Log", p.getProjectName()),
				() -> assertEquals(2, p.getCategoryNames().length),
				() -> assertEquals(AllTasksLog.ALL_TASKS_NAME, p.getCategoryNames()[0]),
				() -> assertEquals("Requirements", p.getCategoryNames()[1]),
				() -> p.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME),
				() -> assertEquals(0, p.getCurrentLog().getTaskCount())
				);

	}
	
	/**
	 * Testing file not found:
	 */
	@Test
	void testFileNotFound() {
//		assertDoesNotThrow(() -> new ProjectReader()); // TODO remove junk test
		File projectFile = new File("test-files/hotdog.txt");
		assertThrows(IllegalArgumentException.class, () -> ProjectReader.readProjectFile(projectFile));
	}
	

	

	

}
