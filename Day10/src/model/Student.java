package model;
import java.io.Serializable;
public class Student implements Serializable  {
	
//	Q3. Create a Student class with: id, name, degree, email, marks 
//	Use 
//	ArrayList<Student> studentList; 
//	Student ID should be automatically generated. 
//	Create the following menu: 
//	1. Add Student 
//	2. Display All Students 
//	3. Search Student by ID 
//	4. Search Student by Name 
//	5. Modify Student 
//	6. Delete Student 
//	7. Display Students by Degree 
//	8. Save Students to File 
//	9. Read Students from File 
//	10. Exit 
//	Handle exceptions appropriately: 
//	 Invalid input while entering 
	   
	static int idcounter = 1;
	int id;
	 private String name;
	 private String  degree;
	 private String email;
	 private double marks;
	 
	 
	 public Student( String name, String degree, String email, double marks) {
				this.id = idcounter;
			this.name = name;
			this.degree = degree;
			this.email = email;
			this.marks = marks;
			
			idcounter++;
		}
	 
	
	
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public int getId() {
		return id;
	}
	 public void setId(int id) {
		 this.id = id;
	 }
	
	 public String getDegree() {
		 return degree;
	 }
	 public void setDegree(String degree) {
		 this.degree = degree;
	 }
	
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public double getMarks() {
		 return marks;
	 }
	 public void setMarks(double marks) {
		 this.marks = marks;
	 }



	 @Override
	 public String toString() {
		return "Student [id=" + id + ", name=" + name + ", degree=" + degree + ", email=" + email + ", marks=" + marks
				+ "]";
	 }
	 
	 

	
	
	

}
