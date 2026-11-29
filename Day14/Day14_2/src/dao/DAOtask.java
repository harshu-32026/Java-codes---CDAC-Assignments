package dao;

import java.util.HashSet;
//Add Task  
// Remove Task  
// Mark Task as Completed  
// Search Task  
// Display Pending Tasks  
// Display All Tasks  
// Prevent duplicate tasks  

import model.Task;

public interface DAOtask {
		boolean setTask(Task t);
		boolean deleteTaskById(int id);
		Task findByTaskId(int id);
       HashSet<Task> getAllTask();
}
