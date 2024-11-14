package edu.ncsu.csc216.wolf_tracker.model.project;

import java.io.File;

import edu.ncsu.csc216.wolf_tracker.model.io.ProjectWriter;
import edu.ncsu.csc216.wolf_tracker.model.log.AbstractTaskLog;
import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
import edu.ncsu.csc216.wolf_tracker.model.log.CategoryLog;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;
import edu.ncsu.csc216.wolf_tracker.model.util.ISortedList;
import edu.ncsu.csc216.wolf_tracker.model.util.SortedList;

/**
 * Creates and manages Project objects. Holds information for the name of the
 * project, the categories of tasks in the project, the task log of tasks for
 * the current category, the task log of tasks for all tasks logged, and whether
 * or not the project has been modified. Provides functionality for saving the
 * Project and stats information, adding and retrieving categories, setting the
 * current category, editing a category's name, removing a category, adding and
 * editing a Task in a log, and retrieving the most recently logged tasks for
 * each category.
 * 
 * @author Daniel Lightfoot
 * @author Sam Brown
 */
public class Project {

	///////////////////////
	// Instance fields: //
	/////////////////////

	/** the name of the project */
	private String projectName;

	/**
	 * the sorted list of the project's task categories in alphabetical order based
	 * on their name
	 */
	private ISortedList<CategoryLog> categories;

	/** the current log being examined/modified (also for use by the GUI) */
	private AbstractTaskLog currentLog;

	/** the list of all tasks within this project, across all categories */
	private AllTasksLog allTasksLog;

	/** keeps track of whether or not this project has been modified */
	private boolean isChanged;

	///////////////////
	// Constructor: //
	/////////////////

	/**
	 * Constructs a Project object with a value for the name of the Project.
	 * Categories field is constructed as a SortedList and allTasksLog is
	 * constructed. The currentLog field is set to allTasksLog. isChanged is set to
	 * true. If the project name is null, empty, or matches "All Tasks" an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param projectName (String) the name of the Project to set
	 * @throws IllegalArgumentException if the projectName is null, an empty string,
	 *                                  or is equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks").
	 */
	public Project(String projectName) {
		setProjectName(projectName);
		// instantiate the lists
		allTasksLog = new AllTasksLog();
		categories = new SortedList<CategoryLog>();
		// when loading in set current log to AllTasksLog
		setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
//		currentLog = allTasksLog; 
		setChanged(true);
	}

	///////////////////////////
	// File saving methods: //
	/////////////////////////

	/**
	 * Saves the current Project to a specified File. Updates isChanged to false.
	 * Uses the ProjectWriter functionality to handle the actual writing. If there
	 * are any errors writing to the file or any other exceptions an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param projectFile (File) the specified file to write the Project to
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving. [TODO thrown from
	 *                                  ProjectWriter.writeProjectFile()]
	 */
	public void saveProject(File projectFile) {
		ProjectWriter.writeProjectFile(projectFile, this);
		setChanged(false);
	}

	/**
	 * Saves the stats for the current Project to a specified File. Uses
	 * ProjectWriter functionality to handle the actual writing. If there are any
	 * errors writing to the file or any other exceptions an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param statsFile (File) the specified file to write the Project stats to
	 * @throws IllegalArgumentException with message ("Unable to save file.") if
	 *                                  there are any errors or exceptions
	 *                                  encountered while saving. [TODO thrown from
	 *                                  ProjectWriter.writeStatsFile()]
	 */
	public void saveStats(File statsFile) {
		ProjectWriter.writeStatsFile(statsFile, this);

	}

	/////////////////////////////
	/// Setters and getters: ///
	///////////////////////////

	////////////////////////
	// category related: //
	//////////////////////

	/**
	 * Creates a CategoryLog with a specified name using the CategoryLog
	 * constructor. Adds the constructed CategoryLog to categories in sorted order.
	 * The currentLog is updated to the new CategoryLog and the Project is marked as
	 * changed. If the specified category name is null, empty, or "All Tasks" an
	 * IllegalArgumentException is thrown. If the specified name is a duplicate of
	 * an existing name in categories an IllegalArgumentException is thrown.
	 * 
	 * @param categoryName (String) the specified name of to set the category's name
	 *                     to
	 * @throws IllegalArgumentException with message ("Invalid name.") if the
	 *                                  categoryName parameter is null, an an empty
	 *                                  String, equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks"), or equal to the
	 *                                  categoryName instance field of another
	 *                                  category in the categories list instance
	 *                                  field. The comparisons are case insensitive.
	 */
	public void addCategoryLog(String categoryName) {
		try {
			String categoryNameTrimmed = trimmer(categoryName);
			if (categoryNameTrimmed.equalsIgnoreCase(AllTasksLog.ALL_TASKS_NAME)) {
				throw new IllegalArgumentException();
			}

			CategoryLog newCategoryLog = new CategoryLog(categoryNameTrimmed);
			categories.add(newCategoryLog);
			setCurrentTaskLog(newCategoryLog.getName());
			setChanged(true);
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid name.");
		}

	}

	/**
	 * Returns a String representation of the categories for the Project. "All
	 * Tasks" log is always listed first.
	 * 
	 * @return (String[]) a String array that contains the names of all the
	 *         categories in Project
	 */
	public String[] getCategoryNames() {
		String[] names = new String[categories.size() + 1];

		names[0] = allTasksLog.getName();

		for (int i = 0; i < categories.size(); i++) {
			CategoryLog l = categories.get(i);

			names[i + 1] = l.getName();
		}

		return names;
	}

	/**
	 * Sets the currentLog to the AbstractTaskLog specified by a name. If a
	 * CategoryLog is not found with the specified name the currentLog is set to
	 * allTasksLog.
	 * 
	 * @param logName (String) the name of the AbstractTaskLog to set to currentLog
	 */
	public void setCurrentTaskLog(String logName) {

		if (AllTasksLog.ALL_TASKS_NAME.equals(logName)) {
			currentLog = allTasksLog;
		} else {
			boolean nameFound = false;
			for (int i = 0; i < categories.size(); i++) {
				CategoryLog l = categories.get(i);

				if (l.getName().equals(logName)) {
					currentLog = l;
					nameFound = true;
				}
			}
			if (!nameFound) {
				currentLog = allTasksLog;
			}
		}
//		// this is temporary implementation for if logName equals "All Tasks", since it sets to allTasksLog
//		// if the logName is not found in the categories.
//		if (AllTasksLog.ALL_TASKS_NAME.equalsIgnoreCase(logName)) {
//			currentLog = allTasksLog;
//		}
//		// TODO Implement method TODO do we need throws for empty/null? - doesnt say we do in requirements.
//		if (!categories.contains(new CategoryLog(logName))) {
//			// ?? - I dont like tis version either since it throws IAE if the logName is "All Tasks", null or empty.
//			currentLog = allTasksLog;
//		} // else {
////			
////		}
	}

	/**
	 * TODO need to fix weird replacement bug issue
	 * Edits the name of a CategoryLog to a specified name. The CategoryLog is
	 * removed from categories, updated, and then added back to categories in sorted
	 * order. If the specified name is null, empty, matches "All Tasks, or is a
	 * duplicate of the name of another CategoryLog an IllegalArgumentException is
	 * thrown. If the currentLog is allTasksLog an IllegalArgumentException is
	 * thrown because that name cannot be changed. The Project is marked as changed.
	 * 
	 * @param categoryName (String) the name to change to CategoryLog name to
	 * @throws IllegalArgumentException with message ("Invalid name.") if the
	 *                                  categoryName parameter is null, an an empty
	 *                                  String, equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks"), or equal to the
	 *                                  categoryName instance field of another
	 *                                  category in the categories list instance
	 *                                  field. The comparisons are case insensitive.
	 * @throws IllegalArgumentException with message ("The All Tasks log may not be
	 *                                  edited.") if the currentLog instance field
	 *                                  is the allTasksLog.
	 */
	public void editCategoryLogName(String categoryName) {
//		if (currentLog instanceof AllTasksLog) {
//			throw new IllegalArgumentException("The All Tasks log may not be edited.");
//		}
//		if (categoryName.equalsIgnoreCase(AllTasksLog.ALL_TASKS_NAME)) {
//			throw new IllegalArgumentException("Invalid name.");
//		}
//
//		
//		CategoryLog original = null;
//		String categoryNameTrimmed = trimmer(categoryName); // using the custom trimmer
//		try {
//			
//			if (currentLog.getName().equalsIgnoreCase(categoryNameTrimmed)) {
//				throw new IllegalArgumentException();
//			}
//
//			for (int i = 0; i < categories.size(); i++) {
//				CategoryLog l = categories.get(i);
//
//				if (l.getName().equalsIgnoreCase(currentLog.getName())) {
//					original = categories.remove(i);
//					
//					CategoryLog editedCategory = categories.remove(i);
//					editedCategory.setTaskLogName(categoryNameTrimmed);
//					categories.add(editedCategory);
//					break;
//				}
//			}
//
//			setChanged(true);
//		} catch (Exception e) {
//			categories.add(original);
//			throw new IllegalArgumentException("Invalid name.");
//		}
		
		// TODO I have an implementation below if you want to use it that passes all of the unit tests:
		// Not sure it is the most efficient though!
		if (currentLog instanceof AllTasksLog) {
			throw new IllegalArgumentException("The All Tasks log may not be edited.");
		}
		
		try {
			String categoryNameTrimmed = trimmer(categoryName); // using the custom trimmer

			new CategoryLog(categoryNameTrimmed); // constructing this ensures that the log can be created. 
			if (categoryNameTrimmed.equalsIgnoreCase(AllTasksLog.ALL_TASKS_NAME)) {
				throw new IllegalArgumentException("Invalid name.");
			}
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid name.");
		}
		
		String categoryNameTrimmed = trimmer(categoryName); // using the custom trimmer
		for (int i = 0; i < categories.size(); i++) {
			if (categories.get(i).getName().compareToIgnoreCase(categoryNameTrimmed) == 0) {
				throw new IllegalArgumentException("Invalid name.");
			} else if (categories.get(i).getName().compareToIgnoreCase(categoryNameTrimmed) > 0) {
				break; // can stop looping since it is sorted
			}
		} // checking for throws first with this loop. // now with slight optimization using the compareTo() - if new catname is less than current, then we only need to loop to current
		
		for (int i = 0; i < categories.size(); i++) {
			if (categories.get(i) == currentLog) {
//				categories.add(categories.remove(i).setTaskLogName(categoryNameTrimmed));
				CategoryLog edited = categories.remove(i);
				edited.setTaskLogName(categoryNameTrimmed);
				categories.add(edited);
				setChanged(true);
				setCurrentTaskLog(categoryNameTrimmed); // not sure this line is needed
			}
		}
	}

	/**
	 * Removes the CategoryLog currently assigned to currentLog. Once removed the
	 * currentLog is set to allTasksLog. Any Tasks in allTasksLog that belonged to
	 * the removed CategoryLog are also removed. If the currentLog is allTaskLog an
	 * IllegalArgumentException is thrown. The Project is marked as changed.
	 * 
	 * @throws IllegalArgumentException with message ("The All Tasks log may not be
	 *                                  deleted.") if the currentLog instance field
	 *                                  is the allTasksLog.
	 */
	public void removeCategoryLog() {
		if (currentLog instanceof AllTasksLog) {
			throw new IllegalArgumentException("The All Tasks log may not be deleted.");
		}

		// TODO remove from alltaskslog
		
		String categoryToBeRemoved = currentLog.getName();

//		for (int i = 0; i < categories.size(); i++) {
//			CategoryLog l = categories.get(i);
//
//			if (l.getName().equalsIgnoreCase(categoryToBeRemoved)) {
//				categories.remove(i);
//				setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
//
//				break;
//			}
//		}
		int j = 0;
		while (!categories.get(j).getName().equalsIgnoreCase(categoryToBeRemoved)) {
			j++;
		}

		categories.remove(j);
		setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
		
		for(int i = 0; i < currentLog.getTaskCount(); i++) {
			Task t = currentLog.getTask(i);
			
			if(t.getCategoryName().trim().equals(categoryToBeRemoved)) {
				currentLog.removeTask(i);
				i--;
			}
		}
		

		setChanged(true);
	}

	////////////////////
	// Task related: //
	//////////////////

	/**
	 * Adds a specified Task to the end of a CategoryLog. If the currentLog is not a
	 * CategoryLog nothing is done with the Task. The Task is also added to the end
	 * of the allTasksLog. The Project is marked as changed. If the specified Task
	 * is null a NullPointerException is thrown.
	 * 
	 * @param t (Task) the Task to add
	 * @throws NullPointerException with message (TODO) if the t parameter is null
	 *                              [TODO thrown from CategoryLog which throws from
	 *                              ILogList]
	 */
	public void addTask(Task t) {
		if (currentLog instanceof CategoryLog) {
			currentLog.addTask(t);
			allTasksLog.addTask(t);
			setChanged(true);
		}
	}

	/**
	 * Edits a Task at a specified index using the set functionality of LogList that
	 * the AbstractTaskLog uses to hold its Tasks and the Task constructor. If any
	 * fields are invalid an IllegalArgumentException is thrown. If the index is out
	 * of bounds for the LogList an IndexOutOfBoundsException is thrown. The Project
	 * is marked as changed. The edits are updated through both the allTasksLog and
	 * CategoryLog for the Task.
	 * 
	 * @param index        (int) the index of the Task to edit
	 * @param taskName     (String) the new name of the Task
	 * @param taskDuration (int) the new duration of the Task
	 * @param taskDetails  (String) the new details of the Task
	 * 
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the list [TODO thrown from
	 *                                   ILogList]
	 * @throws IllegalArgumentException  with message ("Incomplete task
	 *                                   information.") if the taskName parameter is
	 *                                   null or an empty String. [TODO or "All
	 *                                   Tasks"?] [TODO Thrown from
	 *                                   Task.setTaskTitle()]
	 * @throws IllegalArgumentException  with message ("Incomplete task
	 *                                   information.") if the taskDuration
	 *                                   parameter is negative or 0. [TODO thrown
	 *                                   from Task.setTaskDuration()]
	 * @throws IllegalArgumentException  with message ("Incomplete task
	 *                                   information.") if the taskDetails parameter
	 *                                   is null or an empty String. [TODO thrown
	 *                                   from Task.setTaskDetails()]
	 * 
	 */
	public void editTask(int index, String taskName, int taskDuration, String taskDetails) {
		new Task(taskName, taskDuration, taskDetails);
		// allTasksLog.setTask(index, newTask);
		// TODO add check for if the parameters are valid.
		currentLog.getTask(index).setTaskTitle(taskName);
		currentLog.getTask(index).setTaskDuration(taskDuration);
		currentLog.getTask(index).setTaskDetails(taskDetails);
		setChanged(true);
	}

	/**
	 * Removes a Task from both the associated CategoryLog and from allTasksLog
	 * using a specified index. If the index is out of bounds for the LogList an
	 * IndexOutOfBoundsException is thrown. The Project is marked as changed.
	 * 
	 * @param index (int) the index of the Task to remove
	 * @throws IndexOutOfBoundsException with message (TODO) if the index parameter
	 *                                   is negative or greater than/ equal to the
	 *                                   size of the categories list [TODO thrown
	 *                                   from ISortedList]
	 */
	public void removeTask(int index) {
		Task taskToBeRemoved = currentLog.removeTask(index);

		if (currentLog instanceof AllTasksLog) {
			String catLog = taskToBeRemoved.getCategoryName();
			setCurrentTaskLog(catLog);
			
			for(int i = 0; i < currentLog.getTaskCount(); i++) {
				Task t = currentLog.getTask(i);
				if(t == taskToBeRemoved) {
					currentLog.removeTask(i);
					setChanged(true); // only setting true if something was removed
				}
			}
			
			setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
		} else {
			String catLog = taskToBeRemoved.getCategoryName();
			setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
			
			for(int i = 0; i < currentLog.getTaskCount(); i++) {
				Task t = currentLog.getTask(i);
				if(t == taskToBeRemoved) {
					currentLog.removeTask(i);
					setChanged(true); // only setting true is something was removed
				}
			}
	
			setCurrentTaskLog(catLog);
		}
		// setChanged(true);		
	}

	/**
	 * Returns a 2D String array that represents the most recently logged tasks for
	 * the Project. Each row is the most recently logged Task for a different
	 * category. The columns represent the Task's title, duration, and category
	 * name. If a CategoryLog has no logged Tasks the title is "None" and the
	 * duration is empty.
	 * 
	 * @return (String[][]) a 2D String array that represents the most recently
	 *         logged tasks for the Project.
	 */
	public String[][] getMostRecentTasks() {
		String[][] mostRecentTasks = new String[categories.size()][3];
		
		for(int i = 0; i < categories.size(); i++) {
			CategoryLog l = categories.get(i);
			if(l.getTaskCount() == 0) {
				mostRecentTasks[i][0] = "None";
				mostRecentTasks[i][1] = "";
				mostRecentTasks[i][2] = l.getName();
				
			} else {
				Task t = l.getTask(l.getTaskCount() - 1);
				
				mostRecentTasks[i][0] = t.getTaskTitle();
				mostRecentTasks[i][1] = t.getTaskDuration() + "";
				mostRecentTasks[i][2] = t.getCategoryName();
			}
		}
		
		return mostRecentTasks;
	}

	///////////////////////
	// instance fields: //
	/////////////////////

	/**
	 * Determines whether or not the Project has been changed. Returns true if it
	 * has, otherwise false.
	 * 
	 * @return (boolean) true is the Project has been changed, otherwise false.
	 */
	public boolean isChanged() {
		return isChanged;
	}

	/**
	 * Sets whether or not the Project has been changed.
	 * 
	 * @param isChanged (boolean) whether or not the Project has been changed
	 */
	public void setChanged(boolean isChanged) {
		this.isChanged = isChanged;
	}

	/**
	 * Returns the name of the Project.
	 * 
	 * @return (String) the name of the Project.
	 */
	public String getProjectName() {
		return projectName;
	}

	/**
	 * Sets the name of the Project. If the specified name is null, empty, or
	 * matches "All Tasks" an IllegalArgumentException is thrown.
	 * 
	 * @param projectName (String) the name of the Project to set
	 * @throws IllegalArgumentException with message ("[TODO unsure of message].")
	 *                                  if the projectName is null, an empty string,
	 *                                  or is equal to AllTasksLog.ALL_TASKS_NAME
	 *                                  (currently "All Tasks").
	 */
	private void setProjectName(String projectName) {
		if (projectName == null || "".equals(projectName) || projectName.equalsIgnoreCase(AllTasksLog.ALL_TASKS_NAME)) {
			throw new IllegalArgumentException("Invalid name.");
		}
		this.projectName = projectName;
	}

	/**
	 * Returns the current category selected for the Project.
	 * 
	 * @return (AbstractTaskLog) the current category selected for the Project.
	 */
	public AbstractTaskLog getCurrentLog() {
		return currentLog;
	}
	
	
	/**
	 * Trimmer function for removing whitespace before and after a string. 
	 * @param toBeTrimmedParam (String) the string to have its leading and trailing whitespace removed.
	 * @return (String) a copy of the string with its leading and trailing whitespace removed. 
	 */
	private String trimmer(String toBeTrimmedParam) {
		// trim from front
		String toBeTrimmed = toBeTrimmedParam;
		while(toBeTrimmed.length() > 0 && toBeTrimmed.charAt(0) == ' ' ) {
			toBeTrimmed = toBeTrimmed.substring(1, toBeTrimmed.length());
		}
		// trim from back
		while(toBeTrimmed.length() > 0 && toBeTrimmed.charAt(toBeTrimmed.length() - 1) == ' ') {
			toBeTrimmed = toBeTrimmed.substring(0, toBeTrimmed.length() - 1);
		}
		return toBeTrimmed;
	}

}
