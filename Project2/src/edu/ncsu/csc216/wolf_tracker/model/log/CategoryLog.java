package edu.ncsu.csc216.wolf_tracker.model.log;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;

public class CategoryLog extends AbstractTaskLog implements Comparable<CategoryLog>{
	
	public CategoryLog(String taskListName) {
		super(taskListName);
	}
	
	public int compareTo(CategoryLog s) {
		return 0;
	}
	
	@Override
	public void addTask(Task t) {
		
	}
	
	@Override
	public void setTask(int index, Task task) {
		
	}

	
}
