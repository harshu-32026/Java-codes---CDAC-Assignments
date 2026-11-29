package service;

import java.util.ArrayList;
import java.util.Scanner;

import exception.ClassNotFounException;
import exception.InvalidInputException;
import model.Student;
import studentDao.StudentDao;
import studentDao.StudentDaoImpl;

public class ServiceStudent implements Serviceinterface {
	StudentDao doa;
	
	public ServiceStudent () {
		
		doa = new StudentDaoImpl();
	}
	
	
	
	@Override
	public void addStud(Student student) {
		ArrayList<Student> list;
		try {
			list = doa.addStudent(student);
			for(Student s : list) {
	        	 System.out.println(s);
	         }
		} catch (InvalidInputException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
         
	
	}

	@Override
	public ArrayList<Student> displayAllStud() {
		ArrayList<Student>  list = doa.displayAllStudent();
		
         for(Student s : list) {
        	 System.out.println(s); 
         }
         
		return list;
	}

	@Override
	public void getStudentbyId(int id) {
		
		Student s;
		try {
			s = doa.searchStudentbyId(id);
			System.out.println(s);
		} catch (ClassNotFounException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public ArrayList<Student> getStudentbyName(String name) {
		ArrayList<Student> list = doa.searchStudentbyName(name);
		for(Student s : list) {
			System.out.println(s);
		}
		return list;
	}

	@Override
	public ArrayList<Student> displayStudByDeg(String degreee) {
		ArrayList<Student>  list =doa.displayStudentByDegree(degreee);
		for(Student s : list) {
			System.out.println(s);
		}
		return list;
	}

	@Override
	public void  updateStud(int id, String name, String degree,
            String email, double marks) {
		doa.updateStudent(id,name,degree,email,marks);
	}
	

	@Override
	public void deleteStud(int id) {
		// TODO Auto-generated method stub
	doa.deleteStudent(id); 
	System.out.println("Deleted data sccuessfully!!!");
	}

	@Override
	public void saveFile() {
		doa.savetoFile();

	}

	@Override
	public void readFile() {
		doa.readFromFile();

	}



}

