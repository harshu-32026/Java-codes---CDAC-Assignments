//	3.  Method-Local Inner Class – Student Grade 
//	Create a class Student containing student name, roll number, and marks. 
//	Define a method calculateGrade() inside the Student class. Within this method, 
//	create a method-local inner class named Grade that determines the student's 
//	grade based on the marks: 
//	 90–100 → A 
//	 75–89 → B 
//	 60–74 → C 
//	 40–59 → D 
//	 Below 40 → F 
//	Display the student's details and grade.
public class Student {
	
	String student_name;
	int roll_number;
	int  marks1, marks2,marks3;
	 
	public Student(String student_name, int roll_number, int marks1, int marks2, int marks3) {
		
		this.student_name = student_name;
		this.roll_number = roll_number;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
	}
	
	public void calculateGrade() {
		
	int	sum = marks1+marks2+marks3;
	
	   class  Grade{

		    void display() {
		    	 if(sum>=90 && sum<=100 ) {
			    	   System.out.println("Grade A ");
			       }else  if(sum>=79 && sum<=89 ) {
			    	   System.out.println("Grade B ");
			       }else if(sum>=60 && sum<=74 ) {
			    	   System.out.println("Grade C ");
			       }else if(sum>=40 && sum<=59 ) {
			    	   System.out.println("Grade D ");
			       }else if(sum>=0 && sum<=40 ){
			    	   System.out.println("Grade   Below 40 → F   ");
			       }else {
			    	   System.out.println("NOT Valid marks !!!!!!!!!");
			       }
		    	 
		    }  
	     }
	   
	   System.out.println(" Student Name   " + student_name);
	   System.out.println(" Student roll Number   " + roll_number);
	   System.out.println(" Student Name   " + student_name);
	   System.out.println(" Student marks1   " + marks1);
	   System.out.println(" Student marks2  " + marks2);
	   System.out.println(" Student marks3   " + marks3);
	   
	   Grade  g = new Grade();
	   g.display();
	   
	   
	   }  // func end


}
