package model;
//1. In Student Merit List System, Generate the following reports: 
//i. Sort by Roll Number (Ascending)  
//ii. Sort by Name (Ascending)  
//iii. Generate a Merit List by Marks (Descending).  
//iv. Sort by Department (Ascending) and then Name (Ascending)  
//v. Sort by Department (Ascending) and then Marks (Descending)  
//vi. Sort by Marks (Descending) and then Roll Number (Ascending)  
//vii. Sort by Department (Ascending), Marks (Descending), and then Name 
//(Ascending) 
//============================
public class Student {
	private int rollNo;
	private String name;
	private String department;
	private double marks;
	
	
	public Student(int rollNo, String name, String department, double marks) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.department = department;
		this.marks = marks;
	}
	public int getRollNo() {
		return rollNo;
	}
	public String getName() {
		return name;
	}
	public String getDepartment() {
		return department;
	}
	public double getMarks() {
		return marks;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", department=" + department + ", marks=" + marks + "]";
	}
	
}
