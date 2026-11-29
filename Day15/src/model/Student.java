package model;

public class Student {
       int id;
       String name;
       float marks;
       
      Student() {}

	  public Student(int id, String name, float marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	  }

	  @Override
	  public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	  }
      
 
}
