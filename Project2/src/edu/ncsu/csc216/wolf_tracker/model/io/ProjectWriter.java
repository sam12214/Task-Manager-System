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
	 * TODO: javadoc
	 * 
	 * @param projectFile (File)
	 * @param project     (Project)
	 * 
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving.
	 */
	public void writeProjectFile(File projectFile, Project project) {

	}

	////////////////////////////////
	// Statistics output writer: //
	//////////////////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @param statsFile (File)
	 * @param project   (Project)
	 * 
	 *                  [TODO: should this throw IAE like writeProjectFile() -
	 *                  saveStats() method description mentions throwing an IAE ?]
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving.
	 */
	public void writeStatsFile(File statsFile, Project project) {

	}
}
