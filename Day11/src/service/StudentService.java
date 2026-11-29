package service;
//1. In Student Merit List System, Generate the following reports: 
//i. Sort by Roll Number (Ascending)  
//ii. Sort by Name (Ascending)  
//iii. Generate a Merit List by Marks (Descending).  
//iv. Sort by Department (Ascending) and then Name (Ascending)  
//v. Sort by Department (Ascending) and then Marks (Descending)  
//vi. Sort by Marks (Descending) and then Roll Number (Ascending)  
//vii. Sort by Department (Ascending), Marks (Descending), and then Name 
//(Ascending) 

import java.util.List;
import model.Student;

public interface StudentService {
	List <Student> sortByRollNo();
	
	List <Student> sortByName();	
	
	List <Student> meritListByMarks();
	
	List <Student> sortByDepartmentThenName();
	
	List <Student> sortByDepartmentThenMarks();
	
//	List <Student> sortByMarksThenRollNo();
	
	List <Student> sortByDepartmentThenMarksThenName();
	List<Student> displayAllStudent();
	
	
}
