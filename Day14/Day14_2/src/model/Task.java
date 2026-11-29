package model;
//Implement a Task Management System using HashSet. 
//Object Oriented Programming with Java_SELF_LEARNING_ASSIGNMENT 
//⚫ Use a HashSet to maintain a unique collection of tasks. 
//⚫ Support: 
// Add Task  
// Remove Task  
// Mark Task as Completed  
// Search Task  
// Display Pending Tasks  
// Display All Tasks  
// Prevent duplicate tasks  
//Note: For HashMap, Roll Number/Task ID naturally works as a unique key. For HashSet, you should 
//demonstrate uniqueness using equals() and hashCode(). 

public class Task {
	 private  int TaskId;
	 private  String TaskName;
	   
	   
	   public Task(int taskId, String taskName) {
		super();
		TaskId = taskId;
		TaskName = taskName;
	   }


	   public int getTaskId() {
		   return TaskId;
	   }


	   public String getTaskName() {
		   return TaskName;
	   }


	   public void setTaskId(int taskId) {
		   TaskId = taskId;
	   }


	   public void setTaskName(String taskName) {
		   TaskName = taskName;
	   }


	   @Override
	   public String toString() {
		return "Task [TaskId=" + TaskId + ", TaskName=" + TaskName + "]";
	   }
	   
	   
}
