
import java.util.Scanner;
public class Student implements Comparable<Student>      {

	 int id;
	 String name;
	 int m1,m2 , m3;
	 String deptName;
	    
	  
	
	 public Student() {}
	 

	 public Student(int id, String name, int m1, int m2, int m3, String deptName) {
		super();
		this.id = id;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.deptName = deptName;
	}


	 public double avg() {
		    return (m1 + m2 + m3) / 3.0;
		}
   
 
  public void acceptdata() {
	  Scanner sc = new Scanner(System.in);
	  
	  System.out.println("Enter name = ");
	  name = sc.nextLine();
	  
	  System.out.println("Enter Id = ");
	  id = sc.nextInt();
	  

	  System.out.println("Enter the  marks of 3 subject = ");
	   m1 = sc.nextInt();
	   m2 = sc.nextInt();
	   m3 = sc.nextInt();
	   
	   
	   System.out.println("Enter Department = ");
	   deptName = sc.next();
  }

     


	   @Override
	   public String toString() {
		return "Student [id=" + id + ", name=" + name + ", m1=" + m1 + ", m2=" + m2 + ", m3=" + m3 + ", deptName="
				+ deptName + "]";
	   }   


	   public int compareTo(Student  s ) {
	    	  
	    	   return this.id - s.id; 
	    	    
	       }
	   
	   
//	   public int compareTo1(Student s) {
//		    return this.name.compareTo(s.name);
//		}
	   
}
	   



