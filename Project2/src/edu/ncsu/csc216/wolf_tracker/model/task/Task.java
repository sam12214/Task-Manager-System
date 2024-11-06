package edu.ncsu.csc216.wolf_tracker.model.task;

import edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog;

/**
 * Creates and manages Task objects for usage in logging. Holds information for
 * the title, duration, details, and category of the Task. Provides
 * functionality for setting and retrieving specified information as well as
 * representing a Task as a String.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class Task {

	///////////////////////
	// Instance fields: //
	/////////////////////

	/** the title of this task */
	private String taskTitle;
	
	/** the duration this task took to complete in minutes */
	private int taskDuration;
	
	/** details about the completion of this task */
	private String taskDetails;
	
	/** the category that this task belongs to */
	private CategoryLog category;

	////////////////////////
	// Task Constructor: //
	//////////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @param taskTitle    (String)
	 * @param taskDuration (int)
	 * @param taskDetails  (String)
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskTitle parameter is
	 *                                  null or an empty String. TODO thrown from
	 *                                  setTaskTitle()
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskDuration parameter
	 *                                  is negative or 0. TODO thrown from
	 *                                  setTaskDuration()
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") TODO thrown from
	 *                                  setTaskDetails()
	 */
	public Task(String taskTitle, int taskDuration, String taskDetails) {

	}

	///////////////////////////
	// Setters and Getters: //
	/////////////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskTitle parameter is
	 *                                  null or an empty String. [TODO or
	 *                                  "AllTasks"?]
	 */
	public String getTaskTitle() {
		return taskTitle;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param taskTitle (String)
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskTitle parameter is
	 *                                  null or an empty String. [TODO or "All
	 *                                  Tasks"?]
	 */
	public void setTaskTitle(String taskTitle) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (int)
	 */
	public int getTaskDuration() {
		return taskDuration;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param duration (int)
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskDuration parameter
	 *                                  is negative or 0.
	 */
	public void setTaskDuration(int duration) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 */
	public String getTaskDetails() {
		return taskDetails;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param taskDetails (String)
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskDetails parameter
	 *                                  is null or an empty String.
	 */
	public void setTaskDetails(String taskDetails) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param category (CategoryLog)
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the category parameter is
	 *                                  null or this task already has a category.
	 */
	public void addCategory(CategoryLog category) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 */
	public String getCategoryName() {
		return null; // returns empty string if category is null
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 */
	public String toString() {
		return null;
	}

}
