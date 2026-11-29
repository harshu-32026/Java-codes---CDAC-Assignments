package studentDao;

import java.util.ArrayList;

import exception.ClassNotFounException;
import exception.InvalidInputException;
import model.Student;

//Q3. Create a Student class with: id, name, degree, email, marks 
//Use 
//ArrayList<Student> studentList; 
//Student ID should be automatically generated. 
//Create the following menu: 
//1. Add Student 
//2. Display All Students 
//3. Search Student by ID 
//4. Search Student by Name 
//5. Modify Student 
//6. Delete Student 
//7. Display Students by Degree 
//8. Save Students to File 
//9. Read Students from File 
//10. Exit 
//Handle exceptions appropriately: 
// Invalid input while entering 

public interface StudentDao {
	ArrayList<Student> addStudent(Student student) throws InvalidInputException;    
	ArrayList<Student> displayAllStudent();  
	Student  searchStudentbyId (int Id) throws  ClassNotFounException ;
	ArrayList<Student>   searchStudentbyName (String name) ;	
	ArrayList<Student> displayStudentByDegree(String degreee);  
	void updateStudent(int id, String name, String degree,
            String email, double marks);
	void deleteStudent(int id);
	void savetoFile();
	void readFromFile();
	
	
	
	
}
