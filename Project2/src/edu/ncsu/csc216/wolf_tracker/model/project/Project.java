package edu.ncsu.csc216.wolf_tracker.model.project;

import java.io.File;

import edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog;
import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
import edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;
import edu.ncsu.csc216.wolf_tracker.model.util.ISortedList;

/**
 * Creates and manages Project objects. Holds information for the name of the
 * project, the categories of tasks in the project, the task log of tasks for
 * the current category, the task log of tasks for all tasks logged, and whether
 * or not the project has been modified. Provides functionality for saving the
 * Project and stats information, adding and retrieving categories, setting the
 * current category, editing a category's name, removing a category, adding and
 * editing a Task in a log, and retrieving the most recently logged tasks for
 * each category.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class Project {

	///////////////////////
	// Instance fields: //
	/////////////////////

	/** the name of the project */
	private String projectName;

	/**
	 * the sorted list of the project's task categories in alphabetical order based
	 * on their name
	 */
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
	 * @param projectName (String)
	 * 
	 * @throws IllegalArgumentException with message ("[TODO unsure of message].")
	 *                                  if the projectName is null, an empty string,
	 *                                  or is equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks"). [TODO thrown from
	 *                                  setProjectName()]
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
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving. [TODO thrown from
	 *                                  ProjectWriter.writeProjectFile()]
	 */
	public void saveProject(File projectFile) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param statsFile (File)
	 * 
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving. [TODO thrown from
	 *                                  ProjectWriter.writeStatsFile()]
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
	 * 
	 * @param categoryName (String)
	 * 
	 * @throws IllegalArgumentException with message ("Invalid name.") if the
	 *                                  categoryName parameter is null, an an empty
	 *                                  String, equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks"), or equal to the
	 *                                  categoryName instance field of another
	 *                                  category in the categories list instance
	 *                                  field. The comparisons are case insensitive.
	 */
	public void addCategoryLog(String categoryName) {

	}

	/**
	 * TODO: javadoc
	 * 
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
	 * 
	 * @throws IllegalArgumentException with message ("Invalid name.") if the
	 *                                  categoryName parameter is null, an an empty
	 *                                  String, equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks"), or equal to the
	 *                                  categoryName instance field of another
	 *                                  category in the categories list instance
	 *                                  field. The comparisons are case insensitive.
	 * @throws IllegalArgumentException with message ("The All Tasks log my not be
	 *                                  edited.") if the currentLog instance field
	 *                                  is the allTasksLog.
	 */
	public void editCategoryLogName(String categoryName) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @throws IllegalArgumentException with message ("The All Tasks log may not be
	 *                                  deleted.") if the currentLog instance field
	 *                                  is the allTasksLog.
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
	 * 
	 * @throws NullPointerException with message (TODO) if the t parameter is null
	 *                              [TODO: thrown from CategoryLog which throws from
	 *                              ILogList]
	 */
	public void addTask(Task t) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param index        (int)
	 * @param taskName     (String)
	 * @param taskDuration (int)
	 * @param taskDetails  (String)
	 * 
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO: thrown from
	 *                                   ILogList]
	 * @throws IllegalArgumentException  with message ("Incomplete task
	 *                                   information.") if the taskName parameter is
	 *                                   null or an empty String. [TODO or "All
	 *                                   Tasks"?] [TODO Thrown from
	 *                                   Task.setTaskTitle()]
	 * @throws IllegalArgumentException  with message ("Incomplete task
	 *                                   information.") if the taskDuration
	 *                                   parameter is negative or 0. [TODO thrown
	 *                                   from Task.setTaskDuration()]
	 * @throws IllegalArgumentException  with message ("Incomplete task
	 *                                   information.") if the taskDetails parameter
	 *                                   is null or an empty String. [TODO thrown
	 *                                   from Task.setTaskDetails()]
	 * 
	 */
	public void editTask(int index, String taskName, int taskDuration, String taskDetails) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 * 
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the categories list [TODO: thrown
	 *                                   from ISortedList]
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
	 * 
	 * @throws IllegalArgumentException with message ("[TODO unsure of message].")
	 *                                  if the projectName is null, an empty string,
	 *                                  or is equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks").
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
