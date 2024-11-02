package edu.ncsu.csc216.wolf_tracker.model.log;

import edu.ncsu.csc216.wolf_tracker.model.task.Task;

public abstract class AbstractTaskLog {
	
	public AbstractTaskLog(String taskListName) {
		
	}
	
	public String getName() {
		return null;
	}
	
	public void setTaskLogName(String taskLogName) {
		
	}
	
	public void addTask(Task t) {
		
	}
	
	public void setTask(int index, Task t) {
		
	}
	
	public Task removeTask(int index) {
		return null;
	}
	
	public Task getTask(int index) {
		return null;
	}
	
	public String[][] getTasksAsArray() {
		return null;
	}
	
	public int getTaskCount() {
		return 0;
	}
	
	public int getMinDuration() {
		return 0;
	}
	
	public int getMaxDuration() {
		return 0;
	}
	
	public int getAvgDuration() {
		return 0;
	}
	
	public String toString() {
		return null;
	}
}
