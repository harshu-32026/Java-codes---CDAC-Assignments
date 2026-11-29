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

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import Dao.StudentDao;
import Dao.StudentDaoImpl;
import model.Student;

public class StudentServiceImpl implements StudentService {
	private StudentDao dao ;  //reference object of StudentDao interference
	public StudentServiceImpl() {
		this.dao = new StudentDaoImpl();
	}

//	Sort by Roll Number (Ascending)
	@Override
	public List<Student> sortByRollNo() {
		return dao.sortRollNo();
	}

	//ii. Sort by Name (Ascending)
	@Override
	public List<Student> sortByName() {
		return dao.sortName();
	}

	//iii. Generate a Merit List by Marks (Descending). 
	@Override
	public List<Student> meritListByMarks() {
		return dao.meritMark();
	}

	//iv. Sort by Department (Ascending) and then Name (Ascending)  
	@Override
	public List<Student> sortByDepartmentThenName() {
		return dao.sortByDeptAndName();
	}

	//v. Sort by Department (Ascending) and then Marks (Descending)  
	@Override
	public List<Student> sortByDepartmentThenMarks() {
		return dao.sortByDeptAndMArk();
		
	}

	//vi. Sort by Marks (Descending) and then Roll Number (Ascending)  
//	@Override
//	public List<Student> sortByMarksThenRollNo() {
//		return dao.
//	}

	//vii. Sort by Department (Ascending), Marks (Descending), and then Name 
	@Override
	public List<Student> sortByDepartmentThenMarksThenName() {
		return dao.sortByDeptAndMarksThenName();
	
	}

	@Override
	public List<Student> displayAllStudent() {
		return dao.getAllStudent();
	}
}
