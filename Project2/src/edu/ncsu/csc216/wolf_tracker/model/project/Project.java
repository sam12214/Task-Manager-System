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
	 * 
	 * @param name
	 */
	public Project(String name) {
		
	}
	
	public void saveProject(File projectFile) {
		
	}
	
	public void saveStats(File statsFile) {
		
	}
	
	public void addCategoryLog(String categoryName) {
		
	}
	
	public String[] getCategoryNames() {
		return null;
	}
	
	public void setCurrentTaskLog(String logName) {
		
	}
	
	public void editCategoryLogName(String categoryName) {
		
	}
	
	public void removeCategoryLog() {
		
	}
	
	public void addTask(Task t) {
		
	}
	
	public void editTask(int index, String taskName, int duration, String description) {
		
	}
	
	public void removeTask(int index) {
		
	}
	
	public String[][] getMostRecentTasks() {
		return null;
	}

	public boolean isChanged() {
		// TODO Auto-generated method stub
		return false;
	}

	public String getProjectName() {
		// TODO Auto-generated method stub
		return null;
	}

	public AbstractTaskLog getCurrentLog() {
		// TODO Auto-generated method stub
		return null;
	}

}
