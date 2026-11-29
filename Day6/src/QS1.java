
public class QS1 {
	
//	1.  Enumeration – Employee Department 
//	Create an enum named Department with the values HR, IT, FINANCE, SALES, 
//	and MARKETING. 
//	Create an Employee class containing employee ID, name, and department. 
//	Write a Java program to: 
//	 Create employee objects. 
//	 Display their details. 
//	 Use the enum to display the department. 
//	 Use switch to display a suitable message for each department.

	public static void main(String[] args) {
		Employee[] e = new Employee[3];
		
		  for (int i = 0; i < e.length; i++) {
	            System.out.println("\nEnter Details of Student " + (i + 1));
	            e[i] = new Employee();
	            e[i].acceptdata();
	        }
			
		  System.out.println("\nStudent Details:");
	        for (Employee emp : e) {
           emp.display();
	            
	        }
		
		
	}

}
