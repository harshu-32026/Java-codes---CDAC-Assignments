package test;

import java.util.Scanner;

import dao.DAOtask;
import dao.DAOtaskImpl;
import model.Task;
import service.ServiceTask;
import service.ServiceTaskImpl;

public class Test {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		ServiceTask service  = new ServiceTaskImpl();
		
		int choice = 0;
		do {
			System.out.println("1. add new Task");
			System.out.println("2. remove a task by Id");
			System.out.println("3. Search a Task by Id");
			System.out.println("4. display all task");
			System.out.println("5. Exit");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1 :
				 service.addTask();
				break;
				
			case 2 :
				System.out.println("Enter the Task Id you want to remove");
				int id = sc.nextInt();
				boolean status = service.removeTask(id);
				if(status) {
					System.out.println("Deleted Successfully");
				}else {
					System.out.println("Not Found");
				}
				break;
				
			case 3 :
				System.out.println("Enter the Task Id you want to remove");
				int id1 = sc.nextInt();
				Task t = service.searchTask(id1);
				if(t!= null) {
					System.out.println(t);
				}else {
					System.out.println("Not Found");
				}
				break;
				
			case 4 :
				service.displayAllTask().forEach(System.out::println);;
				break;
				
			case 5 :
				sc.close();
				System.out.println("Thank you for visiting");
				break;
			}
		}while(choice!=5);
		     
		   

	}

}
