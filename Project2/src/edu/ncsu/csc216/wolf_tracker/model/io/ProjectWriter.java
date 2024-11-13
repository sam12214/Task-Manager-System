package edu.ncsu.csc216.wolf_tracker.model.io;

import java.io.File;
import java.io.PrintStream;

import edu.ncsu.csc216.wolf_tracker.model.project.Project;

/**
 * Writes a Project to a specified text file for output using necessary toString
 * methods. Also writes statistic information for each category in a Project to
 * a specified text file for output.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class ProjectWriter {
	
	/** the special character for the project name line of the save file */
	private static final String NAME_PREFIX = "! ";
	/** the special character for the projects category lines of the save file */
	private static final String CATEGORY_PREFIX = "# ";
//	/** the special character for the projects task lines of the save file */
//	private static final String TASK_PREFIX = "* ";
	/** the header for a stats output file */
	private static final String STATS_HEADER = "Category,Count,Min,Max,Average";
	
	
	///////////////////////////
	// Project save writer: //
	/////////////////////////

	/**
	 * Writes a specified Project to a file output. The file for output is specified
	 * by user. Utilizes the necessary toString methods to translate Projects and
	 * their associated Tasks to strings. If there are any errors writing to the
	 * file or any other exceptions an IllegalArgumentException is thrown.
	 * 
	 * @param projectFile the specified file to write the Project to
	 * @param project     the specified Project to write
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving.
	 */
	public static void writeProjectFile(File projectFile, Project project) {
		try {
			PrintStream fileWriter = new PrintStream(projectFile);
			// print the title on line one:
			fileWriter.println(NAME_PREFIX + project.getProjectName()); // println to prevent need for \n
			
			// print each of the category names:
			for (int i = 1; i < project.getCategoryNames().length; i++) { //start at i = 1 to skip AllTasksLog
				// print the category name, println to prevent need for \n:
				fileWriter.println(CATEGORY_PREFIX + project.getCategoryNames()[i]); 
			}
			
			// print each task in AllTasks
			// set currentLog to AllTasksLog at index 0 of category names
			project.setCurrentTaskLog(project.getCategoryNames()[0]); 
			// loop through the tasks in AllTasks
			for (int i = 0; i < project.getCurrentLog().getTaskCount(); i++) {
				// get the task at index i of the currentLog (AllTasksLog) and print the tasks toString() method
//				fileWriter.print(TASK_PREFIX + project.getCurrentLog().getTask(i).toString()); // "* " currently added in Task.toString()
				fileWriter.println(project.getCurrentLog().getTask(i).toString()); 
			} // print since Task.toString() includes a \n TODO this may change.
			
			fileWriter.close(); // close file writer
		} catch (Exception e) {
			throw new IllegalArgumentException("Unable to save file.");
		}
	}

	////////////////////////////////
	// Statistics output writer: //
	//////////////////////////////

	/**
	 * Writes statistic information for a Project's Tasks by category. The file for
	 * output is specified by user. Utilizes the necessary toString methods to print
	 * each category line. If there are any errors writing to the file or any other
	 * exceptions an IllegalArgumentException is thrown.
	 * 
	 * @param statsFile the specified file to write the stats information to
	 * @param project   the specified Project for which stats information should be
	 *                  written
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving.
	 */
	public static void writeStatsFile(File statsFile, Project project) {
		try {
			PrintStream fileWriter = new PrintStream(statsFile);
			fileWriter.println(STATS_HEADER); // print the stats header
			for (int i = 1; i < project.getCategoryNames().length; i++) { //start at i = 1 to skip AllTasksLog
				project.setCurrentTaskLog(project.getCategoryNames()[i]); // set the currentLog to each of the category names
				fileWriter.println(project.getCurrentLog().toString()); // print the to string of that AbstractTaskLog
			}
			project.setCurrentTaskLog(project.getCategoryNames()[0]); // set currentLog to AllTasksLog at index 0 of category names
			fileWriter.println(project.getCurrentLog().toString()); // get the current logs toString and print
			fileWriter.close(); // close file writer
		} catch (Exception e) {
			throw new IllegalArgumentException("Unable to save file.");
		}
	}
}
