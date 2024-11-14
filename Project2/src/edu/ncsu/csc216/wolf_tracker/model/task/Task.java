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
	 * Constructs a Task object with values for the title, duration, and details.
	 * The category of the Task is by default set to null. Uses setter methods to
	 * set the private fields. If any fields are invalid an IllegalArgumentException
	 * is thrown.
	 * 
	 * @param taskTitle    the title of the task
	 * @param taskDuration duration the task took to complete in minutes
	 * @param taskDetails  details about the completion of the task
	 * 
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskTitle parameter is
	 *                                  null or an empty String. Thrown from
	 *                                  setTaskTitle()
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskDuration parameter
	 *                                  is less than 1. Thrown from
	 *                                  setTaskDuration()
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information."). Thrown from setTaskDetails()
	 */
	public Task(String taskTitle, int taskDuration, String taskDetails) {
		setTaskTitle(taskTitle);
		setTaskDuration(taskDuration);
		setTaskDetails(taskDetails);
		this.category = null;
	}

	///////////////////////////
	// Setters and Getters: //
	/////////////////////////

	/**
	 * Returns Tasks's title
	 * 
	 * @return String representing the title of the Task
	 */
	public String getTaskTitle() {
		return taskTitle;
	}

	/**
	 * Sets the Task's title. If the specified title is null or empty an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param taskTitle title to set for the Task
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskTitle parameter is
	 *                                  null or an empty String.
	 */
	public void setTaskTitle(String taskTitle) {
		if (taskTitle == null || "".equals(taskTitle)) {
			throw new IllegalArgumentException("Incomplete task information.");
		}
		this.taskTitle = taskTitle;
	}

	/**
	 * Returns the Task's duration
	 * 
	 * @return integer duration the Task took to complete in minutes
	 */
	public int getTaskDuration() {
		return taskDuration;
	}

	/**
	 * Sets the Task's duration. If the specified duration is less than 1 an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param taskDuration duration to set for the Task
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskDuration parameter
	 *                                  is less than 1.
	 */
	public void setTaskDuration(int taskDuration) {
		if (taskDuration < 1) {
			throw new IllegalArgumentException("Incomplete task information.");
		}
		this.taskDuration = taskDuration;
	}

	/**
	 * Returns the Tasks' details.
	 * 
	 * @return String representing the details about completing the Task
	 */
	public String getTaskDetails() {
		return taskDetails;
	}

	/**
	 * Sets the details for the Task. If specified details are null or empty an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param taskDetails the details to set for the Task
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the taskDetails parameter
	 *                                  is null or an empty String.
	 */
	public void setTaskDetails(String taskDetails) {
		if (taskDetails == null || "".equals(taskDetails)) {
			throw new IllegalArgumentException("Incomplete task information.");
		}
		this.taskDetails = taskDetails;
	}

	/**
	 * Sets the category for the Task. If the specified category is null or there is
	 * already an assigned category for the Task an IllegalArgumentException is
	 * thrown.
	 * 
	 * @param category the category to set for the Task
	 * @throws IllegalArgumentException with message ("Incomplete task
	 *                                  information.") if the category parameter is
	 *                                  null or this task already has a category.
	 */
	public void addCategory(CategoryLog category) {
		if (category == null || this.category != null) {
			throw new IllegalArgumentException("Incomplete task information.");
		}

		this.category = category;
	}

	/**
	 * Returns the Task's category. If there is no category assigned, an empty
	 * String is returned.
	 * 
	 * @return String representing the Task's category or "" if there is no category
	 *         assigned.
	 */
	public String getCategoryName() {
		if (category == null) {
			return ""; // returns empty string if category is null
		}

		return category.getName(); 
	}

	/**
	 * Returns a String representation of the Task in the correct format
	 * (title,duration,category/n details). Used for printing to files.
	 * 
	 * @return String representation of a Task
	 */
	public String toString() {
		return "* " + getTaskTitle() + "," + getTaskDuration() + "," + getCategoryName() + "\n" + getTaskDetails();
	}

}
