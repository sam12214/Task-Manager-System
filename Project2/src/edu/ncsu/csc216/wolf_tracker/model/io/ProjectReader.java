package edu.ncsu.csc216.wolf_tracker.model.io;

import java.io.File;

import edu.ncsu.csc216.wolf_tracker.model.project.Project;
/**
 * TODO: javadoc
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
	 * @throws IllegalArgumentExeption with message ("Unable to load file.") if the projectFile parameter cannot
	 * 								   be loaded because it doesn't exist, or the first character in the first line is
	 * 								   not '!'.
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
	 * @param line (String)
	 */
	private static void processTask(Project project, String line) {
		
	}
	
	
}
