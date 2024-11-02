package edu.ncsu.csc216.wolf_tracker.model.project;

import java.io.File;

import edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;

public class Project {
	
	public Project(String name) {
		
	}
	
	public void saveProject(File projectFile) {
		
	}
	
	public void saveStats(File statsFile) {
		
	}
	
	public void addCategoryLog(String categoryName) {
		
	}
	
	public String[] getCategoryNames() {
		return null;
	}
	
	public void setCurrentTaskLog(String logName) {
		
	}
	
	public void editCategoryLogName(String categoryName) {
		
	}
	
	public void removeCategoryLog() {
		
	}
	
	public void addTask(Task t) {
		
	}
	
	public void editTask(int index, String taskName, int duration, String description) {
		
	}
	
	public void removeTask(int index) {
		
	}
	
	public String[][] getMostRecentTasks() {
		return null;
	}

	public boolean isChanged() {
		// TODO Auto-generated method stub
		return false;
	}

	public String getProjectName() {
		// TODO Auto-generated method stub
		return null;
	}

	public AbstractTaskLog getCurrentLog() {
		// TODO Auto-generated method stub
		return null;
	}

}
