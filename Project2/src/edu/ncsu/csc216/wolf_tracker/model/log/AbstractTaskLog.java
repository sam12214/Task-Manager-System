package edu.ncsu.csc216.wolf_tracker.model.log;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;
import edu.ncsu.csc216.wolf_tracker.model.util.ILogList;

/**
 * Creates and holds information for a basic task log. Information for the task
 * log's name and a list of Tasks belonging to the the task log. Provides
 * functionality for setting and getting the name of the task log, adding tasks,
 * editing tasks (set), removing tasks, retrieving tasks including as a String
 * representation, and calculating statistical information about the task log.
 * The task log can be represented by a String. This class is abstract to
 * provide a common implementation to more specific task logs.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public abstract class AbstractTaskLog {

	///////////////////////
	// Instance fields: //
	/////////////////////

	/** the name of this task log */
	private String taskLogName;
	
	/** the list of tasks within this category/task log */
	private ILogList<Task> tasks;

	///////////////////
	// Constructor: //
	/////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @param taskListName (String)
	 * 
	 * @throws IllegalArgumentException with message ("Invalid name.") if the
	 *                                  taskListName is a null or empty String.
	 *                                  [TODO or "All Tasks" - no since that would
	 *                                  affect the call to super() int AllTasksLog?]
	 *                                  TODO throws from setName()
	 */
	public AbstractTaskLog(String taskListName) {

	}

	///////////////////////////
	// Setters and Getters: //
	/////////////////////////

	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 */
	public String getName() {
		return null;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param taskLogName (String)
	 * 
	 * @throws IllegalArgumentException with message ("Invalid name.") is a null or
	 *                                  empty String.
	 */
	public void setTaskLogName(String taskLogName) { // TODO: this method is only listed in the UML class diagram

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param t (Task)
	 * 
	 * @throws NullPointerException with message (TODO) if the t parameter is null
	 *                              [TODO: thrown from ILogList]
	 */
	public void addTask(Task t) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 * @param t     (Task)
	 * 
	 * @throws NullPointerException      with message (TODO) if the t parameter is
	 *                                   null [TODO: thrown from ILogList]
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO: thrown from
	 *                                   ILogList]
	 */
	public void setTask(int index, Task t) {

	}

	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 * 
	 * @return (Task)
	 *
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO: thrown from
	 *                                   ILogList]
	 */
	public Task removeTask(int index) {
		return null;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 * 
	 * @return (Task)
	 * 
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO: thrown from
	 *                                   ILogList]
	 */
	public Task getTask(int index) {
		return null;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (ILogList)
	 */
	public ILogList<Task> getTasks() { // TODO: this method is only listed in the UML class diagram
		return null;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (String)
	 */
	public String[][] getTasksAsArray() {
		return null;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (int)
	 */
	public int getTaskCount() {
		return 0;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (int)
	 */
	public int getMinDuration() {
		return 0;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (int)
	 */
	public int getMaxDuration() {
		return 0;
	}

	/**
	 * TODO: javadoc
	 * 
	 * @return (double)
	 */
	public double getAvgDuration() {
		return 0;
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
