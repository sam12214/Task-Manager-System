package edu.ncsu.csc216.wolf_tracker.model.io;

import java.io.File;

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
		// TODO Implement method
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
		// TODO Implement method
	}
}
