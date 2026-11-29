import java.util.Scanner;

public class Employee {
	 int ID;
	 String name;
	
	 enum department { HR, IT, FINANCE, SALES,MARKETING };
	   department Department;
	 
	 public Employee()
	 {}	 
	 
	 public Employee(int ID, String name ,department  Department) {
			super();
			this.ID = ID;
			this.name = name;
			this.Department= Department;
		}	 

	 public void acceptdata() {
		  Scanner sc = new Scanner(System.in);
		  
		  System.out.println("Enter name = ");
		  name = sc.nextLine();
		  
		  System.out.println("Enter Id = ");
		  ID = sc.nextInt();
		  
		  System.out.println("Enter department = 1 HR, 2 IT, 3  FINANCE, 4 SALES, 5 MARKETING  ");
		  int choice= sc.nextInt();
		  
		  switch(choice) {
		  case 1:
			  Department = Department.HR;
	             break;
	             
		  case 2:
			  Department = Department.IT;
	             break;
		  case 3:
			  Department = Department.FINANCE;
	             break;
	             
	             
		  case 4:
			  Department = Department.SALES;
	             break;
		  case 5:
			  Department = Department.MARKETING;
	             break;
		  
		  }
		 
	  }
	 
      public void display() {
    	  System.out.println(toString());
    	 switch(Department) {
    	 
         case HR:
             System.out.println("Message: Handles employee-related activities.");
             break;

         case IT:
             System.out.println("Message: Handles technology and software.");
             break;

         case FINANCE:
             System.out.println("Message: Handles financial activities.");
             break;

         case SALES:
             System.out.println("Message: Handles sales.");
             break;

         case MARKETING:
             System.out.println("Message: Handles marketing and promotion.");
             break;
         }
      }

	 @Override
	public String toString() {
		return "Employee [ID=" + ID + ", name=" + name + ", Department=" + Department + "]";
	};
	
}
