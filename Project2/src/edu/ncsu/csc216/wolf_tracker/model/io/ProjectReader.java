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
	 * TODO: javadoc
	 * 
	 * @param projectFile (File)
	 * @return (Project)
	 * 
	 * @throws IllegalArgumentExeption with message ("Unable to load file.") if the
	 *                                 projectFile parameter cannot be loaded
	 *                                 because it doesn't exist, or the first
	 *                                 character in the first line is not '!'.
	 */
	public static Project readProjectFile(File projectFile) {
		return null;
	}

	/////////////////////
	// Helper method: //
	///////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @param project (Project)
	 * @param line    (String)
	 */
	private static void processTask(Project project, String line) {

	}

}
