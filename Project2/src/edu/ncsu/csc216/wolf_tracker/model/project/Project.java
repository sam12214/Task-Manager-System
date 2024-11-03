package edu.ncsu.csc216.wolf_tracker.model.project;

import java.io.File;

import edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog;
import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
import edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;
import edu.ncsu.csc216.wolf_tracker.model.util.ISortedList;
/**
 * TODO: javadoc
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class Project {
	
	
	///////////////////////
	// Instance fields: //
	/////////////////////
	
	
	/** the name of this project */
	private String projectName;
	/** the sorted list of categories in alphabetical order based on their name */
	private ISortedList<CategoryLog> categories;
	/** the current log being examined/modified (also for use by the GUI) */
	private AbstractTaskLog currentLog;
	/** the list of all tasks within this project, across all categories */
	private AllTasksLog allTasksLog;
	/** keeps track of whether or not this project has been modified */
	private boolean isChanged;
	
	
	///////////////////
	// Constructor: //
	/////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param name (String)
	 * 
	 * @throws IllegalArgumentException with message ("[TODO unsure of message].") if the projectName is null, an
	 *                                  empty string, or is equal to AllTasksLog.ALL_TASKS_NAME (currently "All Tasks"). 
	 */
	public Project(String projectName) {
		
	}
	
	
	///////////////////////////
	// File saving methods: //
	/////////////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param projectFile (File)
	 * 
	 * @throws IllegalArgumentException with message ("Unable to save file.") if there are any errors or exceptions
	 * 									encountered while saving. [TODO thrown from ProjectWriter.writeProjectFile()]
	 */
	public void saveProject(File projectFile) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param statsFile (File)
	 * 
	 * @throws IllegalArgumentException with message ("Unable to save file.") if there are any errors or exceptions
	 * 									encountered while saving. [TODO thrown from ProjectWriter.writeStatsFile()]
	 */
	public void saveStats(File statsFile) {
		
	}
	
	

	/////////////////////////////
	/// Setters and getters: ///
	///////////////////////////
	
	
	////////////////////////
	// category related: //
	//////////////////////
	
	
	/**
	 * TODO: javadoc
	 * @param categoryName (String)
	 */
	public void addCategoryLog(String categoryName) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * @return (String[])
	 */
	public String[] getCategoryNames() {
		return null;
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param logName (String)
	 */
	public void setCurrentTaskLog(String logName) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param categoryName (String)
	 */
	public void editCategoryLogName(String categoryName) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 */
	public void removeCategoryLog() {
		
	}
	
	
	////////////////////
	// Task related: //
	//////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param t (Task)
	 */
	public void addTask(Task t) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 * @param taskName (String)
	 * @param duration (int)
	 * @param description (String)
	 */
	public void editTask(int index, String taskName, int duration, String description) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 */
	public void removeTask(int index) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @return (String[][])
	 */
	public String[][] getMostRecentTasks() {
		return null;
	}

	
	///////////////////////
	// instance fields: //
	/////////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @return (boolean)
	 */
	public boolean isChanged() {
		// TODO Auto-generated method stub
		return false;
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param isChanged (boolean)
	 */
	public void setChanged(boolean isChanged) {
		
	}

	
	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 */
	public String getProjectName() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param projectName (String)
	 */
	private void setProjectName(String projectName) {
		
	}

	
	/**
	 * TODO: javadoc
	 * 
	 * @return (AbstractTaskLog)
	 */
	public AbstractTaskLog getCurrentLog() {
		// TODO Auto-generated method stub
		return null;
	}

}
