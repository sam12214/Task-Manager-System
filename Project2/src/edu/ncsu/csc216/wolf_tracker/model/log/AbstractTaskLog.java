package edu.ncsu.csc216.wolf_tracker.model.log;


import edu.ncsu.csc216.wolf_tracker.model.task.Task;
import edu.ncsu.csc216.wolf_tracker.model.util.ILogList;
import edu.ncsu.csc216.wolf_tracker.model.util.LogList;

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
	 * Constructor for the AbstractTaskLog objects. Provides common implementation
	 * for use between AllTasksLog and Category child classes. Throws an
	 * IllegalArgumentException if the taskListName parameter is null or an empty
	 * String.
	 * 
	 * @param taskListName (String) the value to set the taskLogName to, cannot be
	 *                     null or empty.
	 * 
	 * @throws IllegalArgumentException with message ("Invalid name.") if the
	 *                                  taskListName is a null or empty String.
	 *                                  [TODO or "All Tasks" - no since that would
	 *                                  affect the call to super() int AllTasksLog?]
	 *                                  TODO throws from setName()
	 */
	public AbstractTaskLog(String taskListName) {
		setTaskLogName(taskListName);
		tasks = new LogList<Task>();
	}

	///////////////////////////
	// Setters and Getters: //
	/////////////////////////

	/**
	 * Getter for the taskLogName instance field. Represents the name of this
	 * collection of tasks.
	 * 
	 * @return (String) the name of this log of tasks.
	 */
	public String getName() {
		return taskLogName;
	}

	/**
	 * Setter for the taskLogName instance field of this TaskLog, represents the
	 * name of this task log. The taskLogName parameter cannot be null or an empty
	 * string. If it is, an IllegalArgumentException is thrown.
	 * 
	 * @param taskLogName (String) the name to set this TaskLog's name to. Cannot be
	 *                    null or an empty String.
	 * 
	 * @throws IllegalArgumentException with message ("Invalid name.") is a null or
	 *                                  empty String.
	 */
	public void setTaskLogName(String taskLogName) {
		if (taskLogName == null || "".equals(taskLogName)) {
			throw new IllegalArgumentException("Invalid name.");
		}
		this.taskLogName = taskLogName;
	}

	///////////////////////////////////////
	// LogList of Task related methods: //
	/////////////////////////////////////

	/**
	 * Adds the parameter task to the end of the tasks instance field's ILogList. If
	 * the parameter is null, a NullPointerException is thrown from the ILogList's
	 * add() method. Delegates to LogList.
	 * 
	 * @param t (Task) the task to be added to the end of the collection of tasks
	 *          that TaskLog contains.
	 * 
	 * @throws NullPointerException with message (TODO) if the t parameter is null
	 *                              [TODO thrown from ILogList]
	 */
	public void addTask(Task t) {
		tasks.addLog(t);
	}

	/**
	 * Sets the task at the specified index of the collection of tasks the TaskLog
	 * contains (ILogList) to the parameter Task t. If the index is less than 0 or
	 * greater than/equal to the size of the collection of Tasks, an
	 * IndexOutOfBounds exception is thrown from the ILogList.set() method. If the
	 * Task t parameter is null a NullPointerException is thrown from the
	 * ILogList.set() method. Delegates to LogList.
	 * 
	 * @param index (int) the index of the task that should be set to the parameter
	 *              Task t
	 * @param t     (Task) the Task t that the element at index of LogList should be
	 *              set to.
	 * 
	 * @throws NullPointerException      with message (TODO) if the t parameter is
	 *                                   null [TODO thrown from ILogList]
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO thrown from
	 *                                   ILogList]
	 */
	public void setTask(int index, Task t) {
		tasks.setLog(index, t);
	}

	/**
	 * Removes the task at the specified index of the ILogList in the tasks instance
	 * field of this LogList. Lower indexes represent tasks that were created
	 * earlier than those in higher indexes. The index parameter must be between 0
	 * and size of ILogList - 1 (inclusive), otherwise an IndexOutOfBoundsException
	 * is thrown. The removed task is then returned, and the other tasks in the
	 * ILogList are shifted left to fill the "gap". Delegates to LogList.
	 * 
	 * @param index (int) the index to remove the task from, cannot be negative or
	 *              greater than/equal to the size of the ITaskLog (number of tasks
	 *              in this TaskLog)
	 * 
	 * @return (Task) the task that was removed from the specified index.
	 *
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO thrown from
	 *                                   ILogList]
	 */
	public Task removeTask(int index) {
		return tasks.removeLog(index); // TODO do we need to set the category instance field of the removed task to null?
	}

	/**
	 * Gets the task at the specified index of the ILogList in the tasks instance
	 * field of this LogList. Lower indexes represent tasks that were created
	 * earlier than those in higher indexes. The index parameter must be between 0
	 * and size of ILogList - 1 (inclusive), otherwise an IndexOutOfBoundsException
	 * is thrown. The gotten task is returned. Delegates to LogList.
	 * 
	 * @param index (int) the index to get the task from, cannot be negative, or
	 *              less than the size of the ILogList that stores the tasks within
	 *              this TaskLog (number of tasks in this TaskLog)
	 * 
	 * @return (Task) the task that was stored at the parameter index of the
	 *         ILogList of Tasks.
	 * 
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO thrown from
	 *                                   ILogList]
	 */
	public Task getTask(int index) {
		return tasks.getLog(index);
	}

	/**
	 * Gets the list of tasks in this task log. Returns as a ILogList that acts as a
	 * pseudo-Queue, restricting the add method to only adding to the end of the
	 * list, in order to maintain order of creation (oldest first).
	 * 
	 * @return (ILogList) the tasks stored in this task log.
	 */
	public ILogList<Task> getTasks() { // TODO this method is only listed in the UML class diagram
		return tasks;
	}

	/**
	 * Gets a two dimensional string array representing the tasks stored within this
	 * task log. The Two dimensional array is intended for use by the GUI to display
	 * the tasks stored within this log. The 2D array is of the form:
	 * [indexOfTask][0] = taskTitle, [indexOfTask][1] = taskDuration,
	 * [indexOfTask][2] = taskCategory. { **Task at index 0:** { task0Title,
	 * task0Duration, task0Category}, **Task at index 1:** { task1Title,
	 * task1Duration, task1Category}, ... **Task at index N:** { taskNTitle,
	 * taskNDuration, taskNCategory} }
	 * 
	 * 
	 * @return (String[][]) a 2D string array of the tasks stored in this log.
	 */
	public String[][] getTasksAsArray() {
		String[][] tasksArray = new String[tasks.size()][3];

		for (int i = 0; i < tasks.size(); i++) {

			tasksArray[i][0] = tasks.getLog(i).getTaskTitle();
			tasksArray[i][1] = "" + tasks.getLog(i).getTaskDuration();
			tasksArray[i][2] = tasks.getLog(i).getCategoryName();
		}

		return tasksArray;
	}

	///////////////////////////
	// Statistical Methods: //
	/////////////////////////

	/**
	 * Getter for the number of tasks contained in this TaskLog (specifically in the
	 * LogList). Delegates to the LogList.size() method.
	 * 
	 * @return (int) the number of Tasks stored within the tasks instance field's
	 *         LogList.
	 */
	public int getTaskCount() {
		return tasks.size();
	}

	/**
	 * Returns the smallest value stored in the Task's taskDuration instance field
	 * of all the tasks in the LogList.
	 * 
	 * @return (int) the shortest taskDuration of all the tasks in this TaskLog
	 */
	public int getMinDuration() {
		if (getTaskCount() == 0) {
			return 0;
		}

		int minDuration = tasks.getLog(0).getTaskDuration();

		for (int i = 1; i < tasks.size(); i++) {
			Task t = tasks.getLog(i);

			if (t.getTaskDuration() < minDuration) {
				minDuration = t.getTaskDuration();
			}
		}

		return minDuration;
	}

	/**
	 * Returns the largest value stored in the Task's taskDuration instance field of
	 * all the tasks in the LogList.
	 * 
	 * @return (int) the longest taskDuration of all the tasks in this TaskLog
	 */
	public int getMaxDuration() {
		if (getTaskCount() == 0) {
			return 0;
		}

		int maxDuration = tasks.getLog(0).getTaskDuration();

		for (int i = 1; i < tasks.size(); i++) {
			Task t = tasks.getLog(i);

			if (t.getTaskDuration() > maxDuration) {
				maxDuration = t.getTaskDuration();
			}
		}

		return maxDuration;
	}

	/**
	 * Calculates and returns the average value stored in Task's taskDuration
	 * instance field of all of the tasks stored in LogList within this TaskLog,
	 * rounded to the nearest tenth.
	 * 
	 * @return (double) the average taskDuration of all tasks in this TaskLog,
	 *         rounded to the nearest 10th.
	 */
	public double getAvgDuration() {
		if (getTaskCount() == 0) {
			return 0;
		}
		
		double sum = 0;
		double count = getTaskCount();
		for(int i = 0; i < tasks.size(); i++) {
			sum += tasks.getLog(i).getTaskDuration();
		}
		
		double avg = sum / count;
		
		return Math.round(avg * 10.0) / 10.0;
	}

	/////////////////////
	// Output String: //
	///////////////////

	/**
	 * Returns a string representation of the summary statistics of the Tasks
	 * contained in this TaskLog, in a csv of the form:
	 * "Category,Count,Min,Max,Average" "%s,%d,%d,%d,%.1f" formatted with:
	 * taskLogName, getTaskCount(), getMinDuration(), getMaxDuration(),
	 * getAverageDuration()"
	 * 
	 * @return (String) a comma separated string of this TaskLogs summary statistics
	 *         regarding the Tasks it contains in the order:
	 *         Category,Count,Min,Max,Average.
	 */
	public String toString() {
		String format = "%s,%d,%d,%d,%.1f";
		if(getTaskCount() == 0) {
			return getName() + "," + getTaskCount() + ",,,";
		}

		format = String.format(format, getName(), getTaskCount(), getMinDuration(), getMaxDuration(), getAvgDuration());
		return format;
	}
}
