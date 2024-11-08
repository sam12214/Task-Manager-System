package edu.ncsu.csc216.wolf_tracker.model.io;

import java.io.File;

import edu.ncsu.csc216.wolf_tracker.model.project.Project;

/**
 * Reads a Project from a text file and processes the Project by creating task
 * categories and adding associated tasks to the task categories based on file
 * input. Any invalid categories or tasks are ignored. Tasks can only be added
 * if an associated category exists. A project file can have zero to many
 * categories with zero to many tasks.
 * 
 * @author Daniel Lightfoot
 * @author Same Brown
 */
public class ProjectReader {

	//////////////////////////////
	// File processing method: //
	////////////////////////////

	/**
	 * Reads in a specified text file and creates a Project object based on file
	 * contents. Creates CategoryLog objects based on file and fills them with the
	 * corresponding Tasks in the file. Categories are added in sorted order
	 * alphabetically. The text file many have 0 to many categories and 0 to many
	 * tasks. If there are any errors loading the file an IllegalArgumentException
	 * will be thrown. Any invalid categories or tasks are ignored.
	 * 
	 * @param projectFile the specified text file to read from
	 * @return Project object based on the contents specified in text file
	 * @throws IllegalArgumentExeption with message ("Unable to load file.") if the
	 *                                 file cannot be loaded because it doesn't
	 *                                 exist, or the first character in the first
	 *                                 line is not '!'.
	 */
	public static Project readProjectFile(File projectFile) {
		// TODO Implement method - this skeleton is here to remove pmd notifications
		Project returnProject = new Project("FirstStringInFile");
		processTask(returnProject, "nextStringInFile");
		return null;
	}

	/////////////////////
	// Helper method: //
	///////////////////

	/**
	 * Processes input file lines and creates Task objects based on specification in
	 * file. Tasks are then added to the Project in the appropriate categories. If
	 * any fields for Tasks are invalid an IllegalArgumentException is thrown.
	 * 
	 * @param project Project the Tasks are going to be added to
	 * @param line    String representing a line of file input that represents a
	 *                Task to be added
	 * @throws IllegalArgumentException if any fields for Task are invalid
	 */
	private static void processTask(Project project, String line) {
		// TODO Implement method
	}

}
