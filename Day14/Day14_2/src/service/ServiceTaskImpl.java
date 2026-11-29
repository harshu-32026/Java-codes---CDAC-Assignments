package service;

import java.util.HashSet;
import java.util.Scanner;

import dao.DAOtask;
import dao.DAOtaskImpl;
import model.Task;

public class ServiceTaskImpl  implements ServiceTask {

	private DAOtask dao;
	
	public ServiceTaskImpl() {
		   this.dao =new DAOtaskImpl();
	}
	
	@Override
	public boolean addTask() {
		 
		 Scanner sc= new Scanner(System.in);
		 System.out.println("Enter the Task Id : ");
		 int taskId = sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter the task: ");
		 String taskName =sc.nextLine();
		 
		 Task t = null;
		 
		 t = new Task(taskId, taskName);
		 
		 
		return dao.setTask(t);
	}

	@Override
	public boolean removeTask(int id) {
		return dao.deleteTaskById(id);
	}

	@Override
	public Task searchTask(int id) {
		return dao.findByTaskId(id);
	}

	@Override
	public HashSet<Task> displayAllTask() {
		return dao.getAllTask();
	}
}

	