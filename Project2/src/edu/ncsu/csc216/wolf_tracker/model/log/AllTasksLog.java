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
	 * TODO: javadoc
	 */
	public AllTasksLog() {
		super(ALL_TASKS_NAME);
		// TODO Auto-generated constructor stub
	}

	//////////////////////////
	// Overridden Methods: //
	////////////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @param taskLogName (String)
	 * 
	 * @throws IllegalArgumentException with message ("The All Tasks list may not be
	 *                                  edited.") if the taskLogName parameter does
	 *                                  not match the ALL_TASKS_NAME (currently:
	 *                                  "All Tasks")
	 */
	@Override
	public void setTaskLogName(String taskLogName) {

	}

}
