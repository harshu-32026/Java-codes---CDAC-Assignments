package service;

import java.util.HashSet;

import model.Task;

public interface ServiceTask {
	// Add Task  
	// Remove Task  
	// Mark Task as Completed  
	// Search Task  
	// Display Pending Tasks  
	// Display All Tasks  
	// Prevent duplicate tasks
	
	boolean addTask();
	boolean removeTask(int id);
//	HashSet <Task> markAsCompletedTask();
	Task searchTask(int id);
//	HashSet <Task> displayPendingTask();
	HashSet <Task> displayAllTask();
//	HashSet <Task> displayDuplicateTask();
	
	
}
