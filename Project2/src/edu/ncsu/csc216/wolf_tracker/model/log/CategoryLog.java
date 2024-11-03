package edu.ncsu.csc216.wolf_tracker.model.log;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;
/**
 * TODO: javadoc
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown 
 */
public class CategoryLog extends AbstractTaskLog implements Comparable<CategoryLog> {
	
	
	///////////////////
	// Constructor: //
	/////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param taskListName (String)
	 */
	public CategoryLog(String taskListName) {
		super(taskListName);
	}
	
	
	//////////////////////////
	// Implemented Method: //
	////////////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @return (int) 
	 */
	public int compareTo(CategoryLog s) {
		return 0;
	}
	
	
	//////////////////////////
	// Overridden methods: // TODO: for both of these overridden methods the throws come from calls to the supers version of the methods
	////////////////////////
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param t (Task)
	 * 
	 * @throws NullPointerException with message (TODO) if the t parameter is null [TODO: thrown from ILogList]
	 */
	@Override
	public void addTask(Task t) {
		
	}
	
	
	/**
	 * TODO: javadoc
	 * 
	 * @param index (int)
	 * @param t (Task)
	 * 
	 * @throws NullPointerException with message (TODO) if the t parameter is null [TODO: thrown from ILogList]
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter is negative or greater than/ equal to the size of the list
	 * 								     [TODO: thrown from ILogList]
	 */
	@Override
	public void setTask(int index, Task t) {
		
	}

	
}
