package edu.ncsu.csc216.wolf_tracker.model.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

import edu.ncsu.csc216.wolf_tracker.model.log.AllTasksLog;
import edu.ncsu.csc216.wolf_tracker.model.project.Project;
import edu.ncsu.csc216.wolf_tracker.model.task.Task;

/**
 * Reads a Project from a text file and processes the Project by creating task
 * categories and adding associated tasks to the task categories based on file
 * input. Any invalid categories or tasks are ignored. Tasks can only be added
 * if an associated category exists. A project file can have zero to many
 * categories with zero to many tasks.
 * 
 * @author Daniel Lightfoot
 * @author Same Brown
 */
public class ProjectReader {

	//////////////////////////////
	// File processing method: //
	////////////////////////////

	/**
	 * Reads in a specified text file and creates a Project object based on file
	 * contents. Creates CategoryLog objects based on file and fills them with the
	 * corresponding Tasks in the file. Categories are added in sorted order
	 * alphabetically. The text file many have 0 to many categories and 0 to many
	 * tasks. If there are any errors loading the file an IllegalArgumentException
	 * will be thrown. Any invalid categories or tasks are ignored.
	 * 
	 * @param projectFile the specified text file to read from
	 * @return Project object based on the contents specified in text file
	 * @throws IllegalArgumentExeption with message ("Unable to load file.") if the
	 *                                 file cannot be loaded because it doesn't
	 *                                 exist, or the first character in the first
	 *                                 line is not '!'.
	 */
	public static Project readProjectFile(File projectFile) {
		try {
			Scanner fileReader = new Scanner(new FileInputStream(projectFile));
			String file = "";

			while (fileReader.hasNextLine()) {
				file += fileReader.nextLine() + "\n";
			}

			if (file.charAt(0) != '!') {
				fileReader.close();
				throw new IllegalArgumentException("Unable to load file.");
			}

			Scanner projectReader = new Scanner(file);
			String projectName = projectReader.nextLine().substring(1).trim();
			Project project = new Project(projectName);

			while (projectReader.hasNextLine()) {
				String line = projectReader.nextLine();
				if (line.charAt(0) == '#') {
					project.addCategoryLog(line.substring(1).trim());
				}
			}

			Scanner taskReader = new Scanner(file);
			taskReader.useDelimiter("\\r?\\n?[*]");

			// skip project name and categories
			taskReader.next();

			while (taskReader.hasNext()) {
				processTask(project, taskReader.next());
			}
			
			project.setCurrentTaskLog(AllTasksLog.ALL_TASKS_NAME);
			
			taskReader.close();
			fileReader.close();
			projectReader.close();
			return project;
		} catch (FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to load file.");
		}
	}

	/////////////////////
	// Helper method: //
	///////////////////

	 // * @throws IllegalArgumentException if any fields for Task are invalid // removed this due to the try catch
	/**
	 * Processes input file lines and creates Task objects based on specification in
	 * file. Tasks are then added to the Project in the appropriate categories. If
	 * any fields for Tasks are invalid an IllegalArgumentException is thrown.
	 * 
	 * @param project Project the Tasks are going to be added to
	 * @param task    String representing a lines of file input that represents a
	 *                Task to be added
	 */
	private static void processTask(Project project, String task) {
		try {
			String taskInfo = "";
			String taskDescription = "";

			Scanner taskReader = new Scanner(task);
			int line = 1;

			while (taskReader.hasNextLine()) {
				if (line == 1) {
					taskInfo += taskReader.nextLine();
					++line;
				} else {
					taskDescription += taskReader.nextLine();
					if (taskReader.hasNextLine()) {
						taskDescription += "\n";
					}
				}
			}

			Scanner infoReader = new Scanner(taskInfo);
			infoReader.useDelimiter(",");

			String taskTitle = infoReader.next().trim();
			int taskDuration = Integer.parseInt(infoReader.next());
			String categoryName = infoReader.next().trim();

			Task t = new Task(taskTitle, taskDuration, taskDescription);

			project.setCurrentTaskLog(categoryName);
			project.addTask(t);

			taskReader.close();
			infoReader.close();
		} catch (Exception e) {
			//throw new IllegalArgumentException();
		}

	}

}
