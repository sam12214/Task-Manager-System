package edu.ncsu.csc216.wolf_tracker.model.log;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;

/**
 * Creates a CategoryLog object which serves as a task log for a
 * specific category. Extends AbstractTaskLog to inherit common behavior for
 * generic task logs. Implements Comparable to be able to be sorted. Overrides
 * functionality from AbstractTaskLog for adding and setting tasks in order to
 * add itself to the Task.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class CategoryLog extends AbstractTaskLog implements Comparable<CategoryLog> {

	///////////////////
	// Constructor: //
	/////////////////

	/**
	 * Constructor for CategoryLogClass. Delegates to the AbstractTaskLog class's constructor,
	 * as such it will throw an IllegalArgumentException if the taskListName parameter is null or
	 * an empty String. 
	 * 
	 * @param taskListName (String) the name to set this CategoryLogs name to on construction, cannot
	 * 					   be null or an empty string. 
	 */
	public CategoryLog(String taskListName) {
		super(taskListName);
	}

	
	
	//////////////////////////
	// Implemented Method: //
	////////////////////////

	
	/**
	 * Implements the compareTo() method from the Comparable interface. If this CategoryLogs 
	 * taskLogName instance field (inherited from AbstractTaskLog) comes before the CategoryLog s
	 * parameter alpha-numerically (case insensitive) -1 is returned to indicate that this 
	 * CatagoryLog should come before the parameter CategoryLog s in an alpha-numerically sorted list.
	 * 1 is returned if this CategoryLog comes after the parameter CategoryLog s (alpha-numerically, based
	 * on the taskLogName instance fields) a 1 is returned. If 0 is returned it indicates that the taskLogName
	 * instance field of this and the parameter CategoryLog s are equal (indicating duplicate categories). 
	 * 
	 * @param s (CategoryLog) the CategoryLog to compare this CategoryLog's taskLogName instance field to,
	 *                        alpha-numerically. 
	 * @return (int) returns a -1 if this CategoryLog should come before the parameter CategoryLog alpha-numerically,
	 *               a positive 1 if this CategoryLog comes after the parameter CategoryLog alpha-numerically, and
	 *               a 0 if this CategoryLog and the parameter CategoryLog have equal taskNameInstance fields. 
	 */
	public int compareTo(CategoryLog s) {
		/* CITATION: Math.signum() method comes from the Java api webpage for the Comparable interface:
		 * In the method detail for compare to: 
		 * "In the foregoing description, the notation sgn(expression) designates the mathematical signum function, 
		 *  which is defined to return one of -1, 0, or 1 according to whether the value of expression is negative,
		 *  zero or positive."
		 *  https://docs.oracle.com/javase/8/docs/api/java/lang/Comparable.html
		 */
		return (int) Math.signum(getName().compareToIgnoreCase(s.getName())); 
	}


	
	
	//////////////////////////
	// Overridden methods: // 
	////////////////////////        


	/**
	 * Delegates to the super - AbstractLogList method addTask() which:
	 * Adds the parameter task to the end of the tasks instance field's ILogList. If the 
	 * parameter is null, a NullPointerException is thrown from the ILogList's add() method.
	 * Delegates to LogList.
	 * Then delegates to the parameter Task t setCategory() method to set the category instance
	 * field of the Task to be this CategoryLog. 
	 * 
	 * @param t (Task) the task to be added to the end this CategoryLog's collection of Tasks.
	 * 
	 * @throws NullPointerException with message ("Cannot add null element.") if the t parameter is null
	 *                              thrown from LogList
	 */
	@Override
	public void addTask(Task t) {
		super.addTask(t);
		t.addCategory(this); // order doesn't matter since objects are passed to methods by reference
	}

	
	/**
	 * Delegates to the super - AbstractLogList method setTask() which:
	 * Sets the task at the specified index of the collection of tasks the TaskLog contains (ILogList)
	 * to the parameter Task t. If the index is less than 0 or greater than/equal to the size of the 
	 * collection of Tasks, an IndexOutOfBounds exception is thrown from the ILogList.set() method. 
	 * If the Task t parameter is null a NullPointerException is thrown from the ILogList.set() method. 
	 * Delegates to LogList.
	 * Then delegates to the parameter Task t setCategory() method to set the category instance field
	 * of the Task to be this CategoryLog. 
	 * 
	 * @param index (int) the index of the task that should be set to the parameter Task t
	 * @param t     (Task) the Task t that the element at index of LogList should be set to, and have this
	 * 					   CategoryLog added to its category instance field.  
	 * 
	 * @throws NullPointerException      with message ("Cannot add null element.") if the t parameter is
	 *                                   null thrown from LogList
	 * @throws IndexOutOfBoundsException with message ("Invalid index.") if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list thrown from
	 *                                   LogList
	 */
	@Override
	public void setTask(int index, Task t) {
		super.setTask(index, t);
		t.addCategory(this); // order doesn't matter since objects are passed to methods by reference
	}

}
