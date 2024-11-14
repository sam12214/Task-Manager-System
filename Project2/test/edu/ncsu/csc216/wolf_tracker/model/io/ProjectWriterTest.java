/**
 * 
 */
package edu.ncsu.csc216.wolf_tracker.model.io;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tracker.model.project.Project;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;

/**
 * Test class for the ProjectWriter class.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
class ProjectWriterTest {
	
	/** project1.txt file path */
	private final String project1File = "test-files/project1.txt";
	
	/** actual project output file using the input file project1.txt */
	private final String actualFile = "test-files/actualFileOut.txt";
	
	/** expected project output file using the input file project1.txt */
	private final String expectedFile = "test-files/expectedFileOut.txt";
	
	/** actual project output file using the input file project1.txt */
	private final String actualOut = "test-files/actual_out.txt";
	
	/** expected project output file using the input file project1.txt */
	private final String expectedOut = "test-files/expected_out.txt";
	
	/** actual project stats output file */
	private final String actualStatsFile = "test-files/actual_stats.txt";
	
	/** expected project stats output file */
	private final String expectedStatsFile = "test-files/expected_stats.txt";

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectWriter#writeProjectFile(java.io.File, edu.ncsu.csc216.wolf_tracker.model.project.Project)}.
	 */
	@Test
	void testWriteProjectFile() {
		// starting with a basic out:
//		! Project
//		# ACategory
//		# Category1
//		# Category2
//		* Task1,45,Category1
//		Task1Details
//		* Task2,15,Category1
//		Task2Details
//		* Task3,25,Category2
//		Task3Description
		Project p = new Project("Project");
		p.addCategoryLog("ACategory");
		p.addCategoryLog("Category1");
		p.addCategoryLog("Category2");
		p.setCurrentTaskLog("Category1");
		Task task1 = new Task("Task1", 45, "Task1Details");
		Task task2 = new Task("Task2", 15, "Task2Details");
		Task task3 = new Task("Task3", 25, "Task3Description");
		
		p.addTask(task1);
		p.addTask(task2);
		
		p.setCurrentTaskLog("Category2");
		p.addTask(task3);
		
		File fileOut = new File(actualOut);
		
		assertDoesNotThrow(() -> ProjectWriter.writeProjectFile(fileOut, p));
		
		checkFiles(expectedOut, actualOut);
		
		// now repeating with a project that is read in from provided project1.txt file:
		File projectFile = new File(project1File);
		File projectOut = new File(actualFile);
		Project project = ProjectReader.readProjectFile(projectFile);
		
		assertDoesNotThrow(() -> ProjectWriter.writeProjectFile(projectOut, project));
		
		checkFiles(expectedFile, actualFile); // TEST FAILURE RELATING TO TRIMMING SPACE OFF WHEN READING IN
		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.wolf_tracker.model.io.ProjectWriter#writeStatsFile(java.io.File, edu.ncsu.csc216.wolf_tracker.model.project.Project)}.
	 */
	@Test
	void testWriteStatsFile() {
		// reading in the project from the file project1.txt
		File projectFile = new File(project1File);
		File projectStatsOut = new File(actualStatsFile);
		Project project = ProjectReader.readProjectFile(projectFile);
		
		assertDoesNotThrow(() -> ProjectWriter.writeStatsFile(projectStatsOut, project));
		
		checkFiles(expectedStatsFile, actualStatsFile);
	}
	
	
	/**
	 * Test method for some of the error throws of ProjectWriter
	 */
	@Test
	void testThrowConditions() {
//		File dneFile = new File("test-files/doesnt_exist.txt"); // TODO use for print reader throws
//		assertDoesNotThrow(() -> new ProjectWriter()); // TODO remove this junk test
		File nullProject = new File("test-files/null_project.txt");
		assertThrows(IllegalArgumentException.class, () -> ProjectWriter.writeProjectFile(nullProject, null)); // project file
		assertThrows(IllegalArgumentException.class, () -> ProjectWriter.writeStatsFile(nullProject, null)); // stats file
		
	}
	
	/* CITATION: this helper method comes from the GuidedProjects test file for CourseRecordIO,
	 * specifically CourseRecordIOTest, it is written by Dr. Sarah Heckman
	 */
	/**
	 * Helper method to compare two files for the same contents
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try (Scanner expScanner = new Scanner(new File(expFile));
			 Scanner actScanner = new Scanner(new File(actFile));) {
			
			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}
			
			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
		
		
	}

}
