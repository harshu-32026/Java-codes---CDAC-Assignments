package Dao;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.Student;

public class StudentDaoImpl implements StudentDao {

	 static List<Student> students = new ArrayList<>();
		
	static {	
		Student stud;
			students.add(new Student(105, "Rahul", "Computer", 82.5));
	        students.add(new Student(101, "Amit", "IT", 91.0));
	        students.add(new Student(103, "Sneha", "Computer", 95.5));
	        students.add(new Student(102, "Priya", "Mechanical", 88.0));
	        students.add(new Student(104, "Neha", "IT", 91.0));
	        students.add(new Student(106, "Vikas", "Mechanical", 79.5));
	        students.add(new Student(107, "Anita", "Computer", 88.5));
	        
	}     
	

	@Override
	public List<Student> sortRollNo() {
		students.sort(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				return o1.getRollNo()- o2.getRollNo();
			}
			
			
		});
		return students;
	}

	@Override
	public List<Student> sortName() {
		
		students.sort(new Comparator<Student>(){

			@Override
			public int compare(Student o1, Student o2) {
				return o1.getName().compareTo(o2.getName());
			}
			
		});
		return students;
	}

	@Override
	public List<Student> meritMark() {		
		students.sort(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				return Double.compare(o2.getMarks(),o1.getMarks());	
			}
			
		});
		return students;
	}
	
	//iv. Sort by Department (Ascending) and then Name (Ascending)  
	@Override
	public List<Student> sortByDeptAndName() {
		
		students.sort(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				int result = o2.getDepartment().compareTo(o1.getDepartment());
				
				if(result == 0) {
					result = o1.getName().compareTo(o2.getName());
				}
				
				return result;
			}
			
		});
		return students;
	}
	

	@Override
	public List<Student> sortByDeptAndMArk() {
		students.sort(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				int result = o2.getDepartment().compareTo(o1.getDepartment());
				
				if(result == 0) {
					result = Double.compare(o2.getMarks(),o1.getMarks());
				}
				
				return result;
			}
			
		});
		return students;
	}

	@Override
	public List<Student> getAllStudent() {
		return students;
	}

	@Override
	public List<Student> sortByDeptAndMarksThenName() {
		students.sort(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				int result = o2.getDepartment().compareTo(o1.getDepartment());
				
				if(result == 0) {
					result = Double.compare(o2.getMarks(),o1.getMarks());
					if (result == 0) {
						result =  o1.getName().compareTo(o2.getName());
					}
				}
				return result;
			}
			
		});
		return students;
	
	}

}
