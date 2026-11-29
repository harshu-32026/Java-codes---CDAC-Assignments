//5.  Static Nested Class – Company and Employee 
//Create a class Company containing company name and location. 
//Create a static nested class named location containing employee ID and 
//employee name. 
//Write a Java program to: 
// Create an object of the static nested Employee class without creating an object 
//of Company. 
// Display employee details along with company information. 
// Demonstrate the difference between accessing static and non-static members 
//of the outer class.

public class Company {

	 static String company_name = "Amazon";
	  String location;
	  
	  public Company() {
		  
		  location = "Mumbai";
	  }
	  
	    public Company(String company_name, String location) {
	
		this.company_name = company_name;
		this.location = location;
	   }






		 public static class location{
		     int empId;
		     String empName;
		     
		    public location (){
		    	 empId = 101;
		    	 empName = "Harshada";
		     }
			 public location(int empId, String empName) {
				super();
				this.empId = empId;
				this.empName = empName;
			 }

			
			 public void display() {
				 System.out.println(" Company Name of static variable = "+company_name);
//				 System.out.println(" "+location);
				System.out.println("location empId = " + empId + ", empName = " + empName ); 
			 }
		     
		     
	            
	     }
	  
	 
}
