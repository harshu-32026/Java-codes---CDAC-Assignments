package service;

import java.util.ArrayList;

import model.Student;

public interface Serviceinterface {
	void addStud(Student student);    
	ArrayList<Student> displayAllStud();  
	void getStudentbyId (int Id) ;
	ArrayList<Student>   getStudentbyName (String name) ;	
	ArrayList<Student> displayStudByDeg(String degreee);  
	void  updateStud(int id, String name, String degree,
            String email, double marks);
	void deleteStud(int id);
	void saveFile();
	void readFile();
	
}
