package edu.ncsu.csc216.wolf_tracker.model.log;

/**
 * Creates an AllTasksLog object which serves as a task log for all tasks
 * logged. Extends AbstractTaskLog to inherit common behavior for generic task
 * logs. Overrides functionality from AbstractTaskLog for setting the task log
 * name. Represent the "All Tasks" category.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class AllTasksLog extends AbstractTaskLog {

	//////////////////////
	// Class constant: //
	////////////////////

	/** the name that the AllTasksLog will be constructed with and have */
	public static final String ALL_TASKS_NAME = "All Tasks";

	///////////////////
	// Constructor: //
	/////////////////

	/**
	 * Constructor for the AllTasksLog class, calls the AbstractTaskLog constructor with the 
	 * ALL_TASKS_LOG (currently "All Tasks") as the parameter. 
	 */
	public AllTasksLog() {
		super(ALL_TASKS_NAME);
	}

	
	//////////////////////////
	// Overridden Methods: //
	////////////////////////

	/**
	 * Overrides the setTaskLogName() method of AbstractTaskLog to restrict the name to
	 * just "All Tasks". If the taskLogName parameter is a null or empty String, or not
	 * equal to ALL_TASKS_NAME (currently "All Tasks") and IllegalArgumentException is 
	 * thrown.
	 * 
	 * @param taskLogName (String) the name to set this task Log to. Must be "All Tasks".
	 * 
	 * @throws IllegalArgumentException with message ("The All Tasks list may not be
	 *                                  edited.") if the taskLogName parameter does
	 *                                  not match the ALL_TASKS_NAME (currently:
	 *                                  "All Tasks")
	 */
	@Override
	public void setTaskLogName(String taskLogName) {
		if (taskLogName == null || !taskLogName.equals(ALL_TASKS_NAME)) {
			throw new IllegalArgumentException("The All Tasks list may not be edited.");
		}
		
		super.setTaskLogName(taskLogName);
	}

}
